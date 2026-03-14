package cn.iocoder.yudao.module.ailebo.controller.app.agent.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户 App - 智能体响应 VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 智能体响应 VO")
@Data
public class AppAgentRespVO {

    @Schema(description = "公钥", requiredMode = Schema.RequiredMode.REQUIRED, example = "public_key_example")
    private String publicKey;

    @Schema(description = "私钥", requiredMode = Schema.RequiredMode.REQUIRED, example = "private_key_example")
    private String privateKey;

    @Schema(description = "bot name", requiredMode = Schema.RequiredMode.REQUIRED, example = "bot_name")
    private String botName;

    @Schema(description = "bot ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "bot_123")
    private String botId;

    @Schema(description = "应用ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "app_456")
    private String appId;

    @Schema(description = "声音ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "voice_123")
    private String voiceId;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
