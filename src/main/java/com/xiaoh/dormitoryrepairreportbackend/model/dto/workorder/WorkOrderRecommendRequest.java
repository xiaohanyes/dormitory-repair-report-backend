package com.xiaoh.dormitoryrepairreportbackend.model.dto.workorder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 工单AI推荐维修人员请求
 */
@Data
@Schema(description = "工单AI推荐维修人员请求")
public class WorkOrderRecommendRequest implements Serializable {

    @Schema(description = "工单ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "工单ID不能为空")
    private Long workOrderId;

    @Schema(description = "推荐数量", example = "5")
    private Integer count = 5;

    private static final long serialVersionUID = 1L;
}
