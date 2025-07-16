package com.xiaoh.dormitoryrepairreportbackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaoh.dormitoryrepairreportbackend.mapper.RepairCategoryMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.RepairCategory;
import com.xiaoh.dormitoryrepairreportbackend.service.RepairCategoryService;
import org.springframework.stereotype.Service;

/**
 * 维修类别表 服务实现类
 */
@Service
public class RepairCategoryServiceImpl extends ServiceImpl<RepairCategoryMapper, RepairCategory>
        implements RepairCategoryService {

}
