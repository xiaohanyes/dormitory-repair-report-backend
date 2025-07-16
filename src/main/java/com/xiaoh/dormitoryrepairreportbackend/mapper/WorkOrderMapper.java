package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.WorkOrder;
import org.apache.ibatis.annotations.Mapper;

/**
 * 工单表 Mapper 接口
 */
@Mapper
public interface WorkOrderMapper extends BaseMapper<WorkOrder> {
}
