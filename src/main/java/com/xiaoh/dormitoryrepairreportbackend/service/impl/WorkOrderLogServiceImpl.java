package com.xiaoh.dormitoryrepairreportbackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaoh.dormitoryrepairreportbackend.mapper.WorkOrderLogMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.WorkOrderLog;
import com.xiaoh.dormitoryrepairreportbackend.service.WorkOrderLogService;
import org.springframework.stereotype.Service;

/**
 * 工单日志表 服务实现类
 */
@Service
public class WorkOrderLogServiceImpl extends ServiceImpl<WorkOrderLogMapper, WorkOrderLog>
        implements WorkOrderLogService {

}
