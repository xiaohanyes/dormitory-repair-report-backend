package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.UserStudent;
import org.apache.ibatis.annotations.Mapper;

/**
 * 学生信息表 Mapper 接口
 */
@Mapper
public interface UserStudentMapper extends BaseMapper<UserStudent> {

}
