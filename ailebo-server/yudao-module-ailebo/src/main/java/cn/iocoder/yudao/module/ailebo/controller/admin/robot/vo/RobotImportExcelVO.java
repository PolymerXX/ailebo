package cn.iocoder.yudao.module.ailebo.controller.admin.robot.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 机器人 Excel 导入 VO
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免用户导入有问题
public class RobotImportExcelVO {

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("机器人ID")
    private String deviceId;

    @ExcelProperty("绑定的用户名")
    private String bindMember;

    @ExcelProperty("备注")
    private String remark;

}
