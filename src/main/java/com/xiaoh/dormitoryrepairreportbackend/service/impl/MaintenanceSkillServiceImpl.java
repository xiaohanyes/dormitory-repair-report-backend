package com.xiaoh.dormitoryrepairreportbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaoh.dormitoryrepairreportbackend.mapper.MaintenanceSkillMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.MaintenanceSkill;
import com.xiaoh.dormitoryrepairreportbackend.service.MaintenanceSkillService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 维修工技能表 服务实现类
 */
@Service
public class MaintenanceSkillServiceImpl extends ServiceImpl<MaintenanceSkillMapper, MaintenanceSkill>
        implements MaintenanceSkillService {

    @Override
    public List<Long> getMaintenanceIdsByCategoryId(Integer categoryId) {
        QueryWrapper<MaintenanceSkill> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("category_id", categoryId);
        
        List<MaintenanceSkill> skills = this.list(queryWrapper);
        return skills.stream()
                .map(MaintenanceSkill::getUserId)
                .distinct()
                .collect(Collectors.toList());
    }

    @Override
    public List<Integer> getCategoryIdsByUserId(Long userId) {
        QueryWrapper<MaintenanceSkill> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        
        List<MaintenanceSkill> skills = this.list(queryWrapper);
        return skills.stream()
                .map(MaintenanceSkill::getCategoryId)
                .collect(Collectors.toList());
    }

    @Override
    public boolean addMaintenanceSkill(Long userId, Integer categoryId) {
        // 检查是否已存在
        QueryWrapper<MaintenanceSkill> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.eq("category_id", categoryId);
        
        if (this.count(queryWrapper) > 0) {
            return true; // 已存在，返回成功
        }
        
        MaintenanceSkill skill = new MaintenanceSkill();
        skill.setUserId(userId);
        skill.setCategoryId(categoryId);
        
        return this.save(skill);
    }

    @Override
    public boolean removeMaintenanceSkill(Long userId, Integer categoryId) {
        QueryWrapper<MaintenanceSkill> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.eq("category_id", categoryId);
        
        return this.remove(queryWrapper);
    }
}
