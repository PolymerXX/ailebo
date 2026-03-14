package cn.iocoder.yudao.module.ailebo.controller.app.agent.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 用户 App - 通过设备ID获取智能体请求 VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 通过设备ID获取智能体请求 VO")
@Data
public class AppAgentByDeviceIdReqVO {

    @Schema(description = "设备ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "device_123")
    @NotBlank(message = "设备ID不能为空")
    private String deviceId;

}
