package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.RepairCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 维修类别表 Mapper 接口
 */
@Mapper
public interface RepairCategoryMapper extends BaseMapper<RepairCategory> {

}
