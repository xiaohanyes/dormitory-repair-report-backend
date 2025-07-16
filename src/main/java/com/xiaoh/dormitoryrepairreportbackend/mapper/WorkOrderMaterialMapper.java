package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.WorkOrderMaterial;
import org.apache.ibatis.annotations.Mapper;

/**
 * 工单物料表 Mapper 接口
 */
@Mapper
public interface WorkOrderMaterialMapper extends BaseMapper<WorkOrderMaterial> {

}
