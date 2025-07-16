package com.xiaoh.dormitoryrepairreportbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.Notification;
import org.apache.ibatis.annotations.Mapper;

/**
 * 通知表 Mapper 接口
 */
@Mapper
public interface NotificationMapper extends BaseMapper<Notification> {

}
