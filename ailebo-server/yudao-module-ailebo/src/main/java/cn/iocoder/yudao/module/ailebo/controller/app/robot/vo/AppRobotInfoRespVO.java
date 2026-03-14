package cn.iocoder.yudao.module.ailebo.controller.app.robot.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户 App - 机器人信息 Response VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 机器人信息 Response VO")
@Data
public class AppRobotInfoRespVO {

    @Schema(description = "机器人ID", example = "1")
    private Long id;

    @Schema(description = "名称", example = "我的机器人")
    private String name;

    @Schema(description = "设备ID", example = "DEVICE123456")
    private String deviceId;

    @Schema(description = "状态 1: 启用 0: 禁用", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "这是我的机器人")
    private String remark;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}

