package cn.iocoder.yudao.module.ailebo.controller.app.agent.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户 App - 学习中心教程 Response VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 学习中心教程 Response VO")
@Data
public class AppAgentTutorialRespVO {

    @Schema(description = "教程内容", example = "这是学习中心教程内容")
    private String content;

}

