package cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户 App - 固件下载响应 VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 固件下载响应 VO")
@Data
public class AppFirmwareDownloadRespVO {

    @Schema(description = "固件版本号", requiredMode = Schema.RequiredMode.REQUIRED, example = "v1.0.0")
    private String version;

    @Schema(description = "文件下载URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "http://example.com/firmware/v1.0.0.bin")
    private String fileUrl;

}
