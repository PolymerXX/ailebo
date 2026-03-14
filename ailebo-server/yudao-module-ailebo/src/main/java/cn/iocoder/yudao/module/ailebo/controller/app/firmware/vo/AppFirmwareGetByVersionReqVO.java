package cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 用户 App - 根据版本号获取固件信息 Request VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 根据版本号获取固件信息 Request VO")
@Data
public class AppFirmwareGetByVersionReqVO {

    @Schema(description = "版本号", requiredMode = Schema.RequiredMode.REQUIRED, example = "v1.0.0")
    @NotBlank(message = "版本号不能为空")
    private String version;

    @Schema(description = "设备ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "device-001")
    @NotBlank(message = "设备ID不能为空")
    private String deviceId;

}



