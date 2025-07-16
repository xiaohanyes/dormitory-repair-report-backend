package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.UserMaintenance;
import org.apache.ibatis.annotations.Mapper;

/**
 * 维修工信息表 Mapper 接口
 */
@Mapper
public interface UserMaintenanceMapper extends BaseMapper<UserMaintenance> {

}
