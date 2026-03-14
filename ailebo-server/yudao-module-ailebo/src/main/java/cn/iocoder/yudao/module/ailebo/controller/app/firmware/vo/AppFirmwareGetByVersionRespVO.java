package cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户 App - 根据版本号获取固件信息 Response VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 根据版本号获取固件信息 Response VO")
@Data
public class AppFirmwareGetByVersionRespVO {

    @Schema(description = "ID", example = "1")
    private Long id;

    @Schema(description = "版本号", example = "v1.0.0")
    private String version;

    @Schema(description = "文件url", example = "https://example.com/firmware/v1.0.0.bin")
    private String fileUrl;

    @Schema(description = "状态 1: 启用 0: 禁用", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "修复了若干bug")
    private String remark;

    @Schema(description = "创建时间", example = "2024-01-01 12:00:00")
    private LocalDateTime createTime;

}



