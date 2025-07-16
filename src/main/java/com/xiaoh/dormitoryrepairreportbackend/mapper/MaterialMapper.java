package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.Material;
import org.apache.ibatis.annotations.Mapper;

/**
 * 物料表 Mapper 接口
 */
@Mapper
public interface MaterialMapper extends BaseMapper<Material> {

}
