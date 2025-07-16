package com.xiaoh.dormitoryrepairreportbackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaoh.dormitoryrepairreportbackend.mapper.UserAdminMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.UserAdmin;
import com.xiaoh.dormitoryrepairreportbackend.service.UserAdminService;
import org.springframework.stereotype.Service;

/**
 * 管理员信息表 服务实现类
 */
@Service
public class UserAdminServiceImpl extends ServiceImpl<UserAdminMapper, UserAdmin>
        implements UserAdminService {

}
