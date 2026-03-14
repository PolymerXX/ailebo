package cn.iocoder.yudao.module.ailebo.controller.app.robot.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * 用户 App - 机器人绑定 Request VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 机器人绑定 Request VO")
@Data
public class AppRobotBindReqVO {

    @Schema(description = "设备ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "DEVICE123456")
    @NotEmpty(message = "设备ID不能为空")
    private String deviceId;

    @Schema(description = "设备名称", example = "DEVICE123456")
    private String name;
}

