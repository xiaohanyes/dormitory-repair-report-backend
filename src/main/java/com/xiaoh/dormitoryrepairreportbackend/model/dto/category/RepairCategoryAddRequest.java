package com.xiaoh.dormitoryrepairreportbackend.model.dto.category;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * 维修类别添加请求
 */
@Data
@Schema(description = "维修类别添加请求")
public class RepairCategoryAddRequest implements Serializable {

    @Schema(description = "类别名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "类别名称不能为空")
    private String categoryName;

    @Schema(description = "类别描述")
    private String description;

    @Schema(description = "是否启用(0:禁用, 1:启用)", example = "1")
    private Integer isActive = 1;

    private static final long serialVersionUID = 1L;
}
