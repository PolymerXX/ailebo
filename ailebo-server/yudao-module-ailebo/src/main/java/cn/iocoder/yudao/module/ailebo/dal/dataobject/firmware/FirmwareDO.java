package cn.iocoder.yudao.module.ailebo.dal.dataobject.firmware;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 固件 DO
 *
 * @author ailebo
 */
@TableName("ailebo_firmware")
@KeySequence("ailebo_firmware_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FirmwareDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 版本号
     */
    private String version;
    /**
     * 文件url
     */
    private String fileUrl;
    /**
     * 状态 1: 启用 0: 禁用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;


}