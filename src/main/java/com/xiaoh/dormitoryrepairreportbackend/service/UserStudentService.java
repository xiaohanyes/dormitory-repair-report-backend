package com.xiaoh.dormitoryrepairreportbackend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.UserStudent;

/**
 * 学生信息表 服务类
 */
public interface UserStudentService extends IService<UserStudent> {

    /**
     * 更新学生宿舍信息
     *
     * @param userId 用户ID
     * @param dormitoryName 宿舍地址
     * @return 是否成功
     */
    boolean updateDormitoryName(Long userId, String dormitoryName);
}
