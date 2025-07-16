package com.xiaoh.dormitoryrepairreportbackend.model.dto.workorder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 工单分配请求
 */
@Data
@Schema(description = "工单分配请求")
public class WorkOrderAssignRequest implements Serializable {

    @Schema(description = "工单ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "工单ID不能为空")
    private Long workOrderId;

    @Schema(description = "处理人ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "处理人ID不能为空")
    private Long handlerId;

    private static final long serialVersionUID = 1L;
}
