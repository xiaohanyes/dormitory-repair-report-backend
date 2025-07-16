package com.xiaoh.dormitoryrepairreportbackend.model.dto.skill;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 维修工技能响应DTO
 */
@Data
@Schema(description = "维修工技能响应信息")
public class MaintenanceSkillResponse implements Serializable {

    @Schema(description = "维修工用户ID")
    private Long userId;

    @Schema(description = "维修工账号")
    private String accountName;

    @Schema(description = "维修工昵称")
    private String nickName;

    @Schema(description = "维修工邮箱")
    private String email;

    @Schema(description = "维修工手机号")
    private String phoneNumber;

    @Schema(description = "维修类别ID")
    private Integer categoryId;

    @Schema(description = "维修类别名称")
    private String categoryName;

    @Schema(description = "维修类别描述")
    private String categoryDescription;

    @Schema(description = "技能创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "技能更新时间")
    private LocalDateTime updatedAt;

    private static final long serialVersionUID = 1L;
}
