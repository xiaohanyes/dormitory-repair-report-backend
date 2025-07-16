package com.xiaoh.dormitoryrepairreportbackend.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 维修工信息表
 */
@TableName(value = "user_maintenance")
@Data
@Schema(description = "维修工信息表")
public class UserMaintenance implements Serializable {

    /**
     * 用户ID
     */
    @TableId(value = "user_id")
    @Schema(description = "用户ID")
    private Long userId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
