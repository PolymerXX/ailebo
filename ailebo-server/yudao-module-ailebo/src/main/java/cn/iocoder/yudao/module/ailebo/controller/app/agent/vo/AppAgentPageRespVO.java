package cn.iocoder.yudao.module.ailebo.controller.app.agent.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户 App - 智能体分页 Response VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 智能体分页 Response VO")
@Data
public class AppAgentPageRespVO {

    @Schema(description = "智能体ID", example = "1")
    private Long id;

    @Schema(description = "名称", example = "我的智能体")
    private String name;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "机器人名称", example = "小智")
    private String botName;

    @Schema(description = "机器人ID", example = "bot123")
    private String botId;

    @Schema(description = "音色 1: 女声 2: 男声", example = "1")
    private Integer tone;

    @Schema(description = "状态 1: 启用 2: 禁用", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "这是我的智能体")
    private String remark;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}

