package cn.iocoder.yudao.module.ailebo.controller.admin.agent.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

/**
 * 管理后台 - 智能体 Response VO
 *
 * @author ailebo
 */
@Schema(description = "管理后台 - 智能体 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AgentRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "29325")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "会员ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9530")
    @ExcelProperty("会员ID")
    private Long memberId;

    @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("名称")
    private String name;

    @Schema(description = "声音ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "voice_20289")
    @ExcelProperty("声音ID")
    private String voiceId;

    @Schema(description = "机器人名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "myBot001")
    @ExcelProperty("机器人名称")
    private String botName;

    @Schema(description = "机器人ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5536")
    @ExcelProperty("机器人ID")
    private String botId;

    @Schema(description = "app_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24807")
    @ExcelProperty("app_id")
    private String appId;

    @Schema(description = "public_key", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("public_key")
    private String publicKey;

    @Schema(description = "private_key", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("private_key")
    private String privateKey;

    @Schema(description = "状态 1: 启用 0: 禁用", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态 1: 启用 0: 禁用")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "内容", example = "你猜")
    @ExcelProperty("内容")
    private String content;

    @Schema(description = "内容类型", example = "你猜")
    @ExcelProperty("内容类型")
    private String contentType;

}