package cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户 App - 最新固件版本响应 VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 最新固件版本响应 VO")
@Data
public class AppFirmwareLatestRespVO {

    @Schema(description = "固件版本号", requiredMode = Schema.RequiredMode.REQUIRED, example = "v1.0.0")
    private String version;

    @Schema(description = "文件url", example = "https://example.com/firmware/v1.0.0.bin")
    private String fileUrl;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime updateTime;

}
