package cn.iocoder.yudao.module.ailebo.dal.dataobject.agent;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 智能体 DO
 *
 * @author ailebo
 */
@TableName("ailebo_agent")
@KeySequence("ailebo_agent_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgentDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 会员ID
     */
    private Long memberId;
    /**
     * 名称
     */
    private String name;
    /**
     * 头像
     */
    private String avatar;
    /**
     * token
     */
    private String token;
    /**
     * 声音ID
     */
    private String voiceId;
    /**
     * 机器人名称
     */
    private String botName;
    /**
     * 机器人ID
     */
    private String botId;
    /**
     * app_id
     */
    private String appId;
    /**
     * public_key
     */
    private String publicKey;
    /**
     * private_key
     */
    private String privateKey;
    /**
     * 音色 1: 女声 2: 男声
     */
    private Integer tone;
    /**
     * 状态 1: 启用 0: 禁用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

    /**
     * 内容
     */
    private String content;

    /**
     * 内容类型
     */
    private String contentType;


}