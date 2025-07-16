package com.xiaoh.dormitoryrepairreportbackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaoh.dormitoryrepairreportbackend.mapper.UserMaintenanceMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.UserMaintenance;
import com.xiaoh.dormitoryrepairreportbackend.service.UserMaintenanceService;
import org.springframework.stereotype.Service;

/**
 * 维修工信息表 服务实现类
 */
@Service
public class UserMaintenanceServiceImpl extends ServiceImpl<UserMaintenanceMapper, UserMaintenance>
        implements UserMaintenanceService {

}
