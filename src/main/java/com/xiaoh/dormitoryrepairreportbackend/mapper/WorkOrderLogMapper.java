package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.WorkOrderLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 工单日志表 Mapper 接口
 */
@Mapper
public interface WorkOrderLogMapper extends BaseMapper<WorkOrderLog> {

}
