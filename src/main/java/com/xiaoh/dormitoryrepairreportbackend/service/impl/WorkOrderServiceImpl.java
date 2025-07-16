package com.xiaoh.dormitoryrepairreportbackend.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaoh.dormitoryrepairreportbackend.common.ErrorCode;
import com.xiaoh.dormitoryrepairreportbackend.constant.WorkOrderConstant;
import com.xiaoh.dormitoryrepairreportbackend.exception.BusinessException;
import com.xiaoh.dormitoryrepairreportbackend.mapper.WorkOrderMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.dto.ai.AiAssignmentResult;
import com.xiaoh.dormitoryrepairreportbackend.model.dto.workorder.WorkOrderQueryRequest;
import com.xiaoh.dormitoryrepairreportbackend.model.dto.workorder.WorkOrderResponse;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.GeneralUser;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.RepairCategory;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.WorkOrder;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.WorkOrderLog;
import com.xiaoh.dormitoryrepairreportbackend.service.*;
import com.xiaoh.dormitoryrepairreportbackend.utils.QueryUtils;
import com.xiaoh.dormitoryrepairreportbackend.utils.WorkOrderConverter;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 工单表 服务实现类
 */
@Service
@Slf4j
public class WorkOrderServiceImpl extends ServiceImpl<WorkOrderMapper, WorkOrder>
        implements WorkOrderService {

    @Resource
    private WorkOrderLogService workOrderLogService;

    @Resource
    private GeneralUserService generalUserService;

    @Resource
    private RepairCategoryService repairCategoryService;

    @Resource
    private AiWorkOrderAssignmentService aiWorkOrderAssignmentService;

    @Resource
    private NotificationService notificationService;

    @Override
    public String generateWorkOrderId() {
        // 生成格式：WO + 年月日 + 6位随机数
        String dateStr = DateUtil.format(DateUtil.date(), "yyyyMMdd");
        String randomStr = IdUtil.fastSimpleUUID().substring(0, 6).toUpperCase();
        return "WO" + dateStr + randomStr;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createWorkOrder(WorkOrder workOrder) {
        // 生成工单编号
        workOrder.setWorkOrderId(generateWorkOrderId());
        workOrder.setStatus(WorkOrderConstant.Status.PENDING);

        boolean result = this.save(workOrder);
        if (!result) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "创建工单失败");
        }

        // 记录日志
        createWorkOrderLog(workOrder.getId(), workOrder.getReporterId(), "CREATE", "创建工单");

        return workOrder.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createWorkOrderWithAiAssignment(WorkOrder workOrder) {
        // 1. 创建工单
        Long workOrderId = createWorkOrder(workOrder);

        // 2. 尝试AI自动分配
        try {
            AiAssignmentResult aiResult = aiWorkOrderAssignmentService.assignWorkOrder(workOrder);

            if (aiResult.isSuccess() && aiResult.getRecommendedMaintenanceId() != null) {
                // AI分配成功，自动分配工单
                boolean assignSuccess = assignWorkOrder(workOrderId, aiResult.getRecommendedMaintenanceId());

                if (assignSuccess) {
                    // 发送通知给学生和维修工
                    sendAssignmentNotifications(workOrder, aiResult.getRecommendedMaintenanceId(),
                            "AI自动分配: " + aiResult.getReason());

                    log.info("工单 {} AI自动分配成功，分配给维修工 {}, 原因: {}",
                            workOrderId, aiResult.getRecommendedMaintenanceId(), aiResult.getReason());
                } else {
                    log.warn("工单 {} AI推荐成功但分配失败，需要管理员手动分配", workOrderId);
                    sendAdminNotification(workOrder, "AI推荐成功但自动分配失败，请手动分配");
                }
            } else {
                // AI分配失败，通知管理员手动分配
                log.warn("工单 {} AI分配失败: {}", workOrderId, aiResult.getErrorMessage());
                sendAdminNotification(workOrder, "AI无法自动分配工单，原因: " + aiResult.getErrorMessage());
            }
        } catch (Exception e) {
            log.error("工单 {} AI分配过程异常", workOrderId, e);
            sendAdminNotification(workOrder, "AI分配服务异常，请手动分配工单");
        }

        return workOrderId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean assignWorkOrder(Long workOrderId, Long handlerId) {
        WorkOrder workOrder = this.getById(workOrderId);
        if (workOrder == null) {
            throw new BusinessException(ErrorCode.WORK_ORDER_NOT_EXIST);
        }

        var status = workOrder.getStatus();
        if (status == null || !status.equals(WorkOrderConstant.Status.PENDING)) {
            throw new BusinessException(ErrorCode.WORK_ORDER_STATUS_ERROR, "工单状态不允许分配");
        }

        workOrder.setHandlerId(handlerId);
        workOrder.setStatus(WorkOrderConstant.Status.IN_PROGRESS);

        boolean result = this.updateById(workOrder);
        if (result) {
            createWorkOrderLog(workOrderId, handlerId, "ASSIGN", "分配工单");
        }

        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateWorkOrderStatus(Long workOrderId, Integer status, Long operatorId) {
        WorkOrder workOrder = this.getById(workOrderId);
        if (workOrder == null) {
            throw new BusinessException(ErrorCode.WORK_ORDER_NOT_EXIST);
        }

        workOrder.setStatus(status);
        workOrder.setUpdatedAt(LocalDateTime.now());

        boolean result = this.updateById(workOrder);
        if (result) {
            // 记录日志
            WorkOrderLog log = new WorkOrderLog();
            log.setWorkOrderId(workOrderId);
            log.setOperatorId(operatorId);
            log.setOperationType("STATUS_UPDATE");
            log.setContent("更新工单状态为：" + status);
            log.setCreatedAt(LocalDateTime.now());
            workOrderLogService.save(log);
        }

        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean reviewWorkOrder(Long workOrderId, Integer rating, String reviewComment, Long operatorId) {
        WorkOrder workOrder = this.getById(workOrderId);
        if (workOrder == null) {
            throw new BusinessException(ErrorCode.WORK_ORDER_NOT_EXIST);
        }

        var status = workOrder.getStatus();
        if (status == null || !status.equals(WorkOrderConstant.Status.COMPLETED)) {
            throw new BusinessException(ErrorCode.WORK_ORDER_STATUS_ERROR, "工单状态不允许评价");
        }

        workOrder.setRating(rating);
        workOrder.setReviewComment(reviewComment);
        workOrder.setStatus(WorkOrderConstant.Status.COMPLETED);

        boolean result = this.updateById(workOrder);
        if (result) {
            createWorkOrderLog(workOrderId, operatorId, "REVIEW", "评价工单，评分：" + rating + "星");
        }

        return result;
    }

    /**
     * 发送分配通知给学生和维修工
     */
    private void sendAssignmentNotifications(WorkOrder workOrder, Long maintenanceId, String reason) {
        try {
            // 通知学生
            notificationService.createNotification(
                    workOrder.getReporterId(),
                    "工单已分配",
                    String.format("您的工单 %s 已分配给维修工处理。%s", workOrder.getTitle(), reason),
                    "WORK_ORDER",
                    workOrder.getId()
            );

            // 通知维修工
            notificationService.createNotification(
                    maintenanceId,
                    "新工单分配",
                    String.format("您有新的工单需要处理：%s，地址：%s", workOrder.getTitle(), workOrder.getLocation()),
                    "WORK_ORDER",
                    workOrder.getId()
            );
        } catch (Exception e) {
            log.error("发送分配通知失败", e);
        }
    }

    /**
     * 发送通知给管理员
     */
    private void sendAdminNotification(WorkOrder workOrder, String message) {
        try {
            // 这里简化处理，实际应该查询所有管理员
            // 假设管理员ID为1（可以从配置或数据库查询）
            notificationService.createNotification(
                    1L, // 管理员ID
                    "工单需要手动分配",
                    String.format("工单 %s 需要手动分配。%s", workOrder.getTitle(), message),
                    "WORK_ORDER",
                    workOrder.getId()
            );
        } catch (Exception e) {
            log.error("发送管理员通知失败", e);
        }
    }

    /**
     * 创建工单日志的通用方法
     */
    private void createWorkOrderLog(Long workOrderId, Long operatorId, String operationType, String content) {
        WorkOrderLog log = new WorkOrderLog();
        log.setWorkOrderId(workOrderId);
        log.setOperatorId(operatorId);
        log.setOperationType(operationType);
        log.setContent(content);
        log.setCreatedAt(LocalDateTime.now());
        workOrderLogService.save(log);
    }

    @Override
    public List<WorkOrderResponse> listWorkOrderPageWithConditions(WorkOrderQueryRequest queryRequest) {
        QueryWrapper<WorkOrder> queryWrapper = new QueryWrapper<>();

        // 1. 根据报修人账号查询报修人ID
        if (StrUtil.isNotBlank(queryRequest.getReporterAccount())) {
            QueryWrapper<GeneralUser> reporterQuery = new QueryWrapper<>();
            reporterQuery.like("account_name", queryRequest.getReporterAccount());
            List<GeneralUser> reporters = generalUserService.list(reporterQuery);
            if (reporters.isEmpty()) {
                return new ArrayList<>(); // 没有找到匹配的报修人，返回空列表
            }
            List<Long> reporterIds = reporters.stream().map(GeneralUser::getId).collect(Collectors.toList());
            queryWrapper.in("reporter_id", reporterIds);
        }

        // 2. 根据处理人账号查询处理人ID
        if (StrUtil.isNotBlank(queryRequest.getHandlerAccount())) {
            QueryWrapper<GeneralUser> handlerQuery = new QueryWrapper<>();
            handlerQuery.like("account_name", queryRequest.getHandlerAccount());
            List<GeneralUser> handlers = generalUserService.list(handlerQuery);
            if (handlers.isEmpty()) {
                return new ArrayList<>(); // 没有找到匹配的处理人，返回空列表
            }
            List<Long> handlerIds = handlers.stream().map(GeneralUser::getId).collect(Collectors.toList());
            queryWrapper.in("handler_id", handlerIds);
        }

        // 3. 根据报修类别名称查询类别ID
        if (StrUtil.isNotBlank(queryRequest.getCategoryName())) {
            QueryWrapper<RepairCategory> categoryQuery = new QueryWrapper<>();
            categoryQuery.like("category_name", queryRequest.getCategoryName());
            List<RepairCategory> categories = repairCategoryService.list(categoryQuery);
            if (categories.isEmpty()) {
                return new ArrayList<>(); // 没有找到匹配的类别，返回空列表
            }
            List<Integer> categoryIds = categories.stream().map(RepairCategory::getId).collect(Collectors.toList());
            queryWrapper.in("category_id", categoryIds);
        }

        // 4. 添加其他查询条件
        QueryUtils.addLikeCondition(queryWrapper, "title", queryRequest.getTitle());
        QueryUtils.addLikeCondition(queryWrapper, "location", queryRequest.getLocation());
        QueryUtils.addEqCondition(queryWrapper, "status", queryRequest.getStatus());
        QueryUtils.addTimeRangeCondition(queryWrapper, "created_at",
                queryRequest.getCreatedAtStart(), queryRequest.getCreatedAtEnd());

        // 5. 添加游标分页
        QueryUtils.addCursorPagination(queryWrapper, queryRequest.getLastId(), queryRequest.getPageSize());

        // 6. 查询工单列表
        List<WorkOrder> workOrders = this.list(queryWrapper);
        if (workOrders.isEmpty()) {
            return new ArrayList<>();
        }

        // 7. 批量查询用户信息
        List<Long> userIds = WorkOrderConverter.extractUserIds(workOrders);
        Map<Long, GeneralUser> userMap = Map.of();
        if (!userIds.isEmpty()) {
            List<GeneralUser> users = generalUserService.listByIds(userIds);
            userMap = users.stream().collect(Collectors.toMap(GeneralUser::getId, Function.identity()));
        }

        // 8. 批量查询类别信息
        List<Integer> categoryIds = WorkOrderConverter.extractCategoryIds(workOrders);
        Map<Integer, RepairCategory> categoryMap = Map.of();
        if (!categoryIds.isEmpty()) {
            List<RepairCategory> categories = repairCategoryService.listByIds(categoryIds);
            categoryMap = categories.stream().collect(Collectors.toMap(RepairCategory::getId, Function.identity()));
        }

        // 9. 转换为响应DTO
        return WorkOrderConverter.toWorkOrderResponseList(workOrders, userMap, categoryMap);
    }
}
