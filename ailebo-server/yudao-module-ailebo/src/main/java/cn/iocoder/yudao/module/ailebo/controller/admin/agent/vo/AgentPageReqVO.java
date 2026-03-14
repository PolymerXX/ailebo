package cn.iocoder.yudao.module.ailebo.controller.admin.agent.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 管理后台 - 智能体分页 Request VO
 *
 * @author ailebo
 */
@Schema(description = "管理后台 - 智能体分页 Request VO")
@Data
public class AgentPageReqVO extends PageParam {

    @Schema(description = "会员ID", example = "28840")
    private Long memberId;

    @Schema(description = "名称", example = "芋艿")
    private String name;

    @Schema(description = "声音ID", example = "voice_001")
    private String voiceId;

    @Schema(description = "机器人名称", example = "myBot001")
    private String botName;

    @Schema(description = "机器人ID", example = "29794")
    private String botId;

    @Schema(description = "app_id", example = "12720")
    private String appId;

    @Schema(description = "状态 1: 启用 0: 禁用", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}