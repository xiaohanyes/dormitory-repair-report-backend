package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.GeneralUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 统一用户表 Mapper 接口
 */
@Mapper
public interface GeneralUserMapper extends BaseMapper<GeneralUser> {

}
