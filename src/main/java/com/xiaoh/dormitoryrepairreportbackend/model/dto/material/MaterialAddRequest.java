package com.xiaoh.dormitoryrepairreportbackend.model.dto.material;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 物料添加请求
 */
@Data
@Schema(description = "物料添加请求")
public class MaterialAddRequest implements Serializable {

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "物料名称不能为空")
    private String name;

    @Schema(description = "规格型号")
    private String model;

    @Schema(description = "单位(个/米/套)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "单位不能为空")
    private String unit;

    @Schema(description = "库存数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "库存数量不能为空")
    private Integer stockCount;

    @Schema(description = "库存预警值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "库存预警值不能为空")
    private Integer warningThreshold;

    private static final long serialVersionUID = 1L;
}
