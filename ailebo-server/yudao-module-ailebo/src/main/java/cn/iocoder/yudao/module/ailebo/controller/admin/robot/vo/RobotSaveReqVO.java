package cn.iocoder.yudao.module.ailebo.controller.admin.robot.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 机器人新增/修改 Request VO")
@Data
public class RobotSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15258")
    private Long id;

    @Schema(description = "会员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26627")
//    @NotNull(message = "会员ID不能为空")
    private Long memberId;

    @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "名称不能为空")
    private String name;

    @Schema(description = "device_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26783")
    @NotEmpty(message = "device_id不能为空")
    private String deviceId;

    @Schema(description = "状态 1: 启用 2: 禁用", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态 1: 启用 2: 禁用不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}