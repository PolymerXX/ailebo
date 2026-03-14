package cn.iocoder.yudao.module.ailebo.controller.app.agent.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户 App - 智能体分页 Request VO
 *
 * @author ailebo
 */
@Schema(description = "用户 App - 智能体分页 Request VO")
@Data
public class AppAgentPageReqVO extends PageParam {

    @Schema(description = "名称", example = "我的智能体")
    private String name;

    @Schema(description = "状态 1: 启用 2: 禁用", example = "1")
    private Integer status;

}

