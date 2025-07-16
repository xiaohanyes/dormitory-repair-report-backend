package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.UserAdmin;
import org.apache.ibatis.annotations.Mapper;

/**
 * 管理员信息表 Mapper 接口
 */
@Mapper
public interface UserAdminMapper extends BaseMapper<UserAdmin> {

}
