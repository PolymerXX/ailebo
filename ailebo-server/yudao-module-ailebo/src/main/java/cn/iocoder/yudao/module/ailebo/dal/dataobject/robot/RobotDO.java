package cn.iocoder.yudao.module.ailebo.dal.dataobject.robot;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 机器人 DO
 *
 * @author ailebo
 */
@TableName("ailebo_robot")
@KeySequence("ailebo_robot_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RobotDO extends BaseDO {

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
     * device_id
     */
    private String deviceId;
    /**
     * 状态 1: 启用 0: 禁用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;


}