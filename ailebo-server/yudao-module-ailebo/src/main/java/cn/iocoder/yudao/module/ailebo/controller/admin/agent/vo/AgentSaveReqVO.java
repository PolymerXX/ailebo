package cn.iocoder.yudao.module.ailebo.controller.admin.agent.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

/**
 * 管理后台 - 智能体新增/修改 Request VO
 *
 * @author ailebo
 */
@Schema(description = "管理后台 - 智能体新增/修改 Request VO")
@Data
public class AgentSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26740")
    private Long id;

    @Schema(description = "会员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28840")
    @NotNull(message = "会员ID不能为空")
    private Long memberId;

    @Schema(description = "名称",  example = "芋艿")
    @NotEmpty(message = "名称不能为空")
    private String name;

    @Schema(description = "机器人名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "myBot001")
    @NotEmpty(message = "机器人不能为空")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "机器人只能由字母和数字组成")
    private String botName;

    @Schema(description = "机器人ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "29794")
    @NotEmpty(message = "机器人ID不能为空")
    private String botId;

    @Schema(description = "app_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12720")
    @NotEmpty(message = "app_id不能为空")
    private String appId;

    @Schema(description = "public_key", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "public_key不能为空")
    private String publicKey;

    @Schema(description = "private_key", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "private_key不能为空")
    private String privateKey;

    @Schema(description = "声音ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "voice_12344")
    @NotEmpty(message = "声音ID不能为空")
    private String voiceId;

    @Schema(description = "状态 1: 启用 0: 禁用", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "内容", example = "你猜")
    private String content;

    @Schema(description = "内容类型", example = "你猜")
    private String contentType;

}