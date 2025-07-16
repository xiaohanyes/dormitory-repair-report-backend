package com.xiaoh.dormitoryrepairreportbackend.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 管理员信息表
 */
@TableName(value = "user_admin")
@Data
@Schema(description = "管理员信息表")
public class UserAdmin implements Serializable {

    /**
     * 用户ID
     */
    @TableId(value = "user_id")
    @Schema(description = "用户ID")
    private Long userId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
