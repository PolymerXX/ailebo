package cn.iocoder.yudao.module.ailebo.controller.admin.firmware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 固件新增/修改 Request VO")
@Data
public class FirmwareSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30112")
    private Long id;

    @Schema(description = "版本号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "版本号不能为空")
    private String version;

    @Schema(description = "文件url", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @NotEmpty(message = "文件url不能为空")
    private String fileUrl;

    @Schema(description = "状态 1: 启用 2: 禁用", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态 1: 启用 2: 禁用不能为空")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

}