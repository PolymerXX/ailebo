package cn.iocoder.yudao.module.ailebo.controller.app.agent.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 用户 App - 智能体启用/禁用 Request VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 智能体启用/禁用 Request VO")
@Data
public class AppAgentEnableReqVO {

    @Schema(description = "智能体ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "智能体ID不能为空")
    private Long id;

    @Schema(description = "是否启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "启用状态不能为空")
    private Boolean enable;

}

