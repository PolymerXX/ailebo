package cn.iocoder.yudao.module.ailebo.controller.admin.robot.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Schema(description = "管理后台 - 机器人导入 Response VO")
@Data
@Builder
public class RobotImportRespVO {

    @Schema(description = "创建成功的机器人ID数组", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> createDeviceIds;

    @Schema(description = "更新成功的机器人ID数组", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> updateDeviceIds;

    @Schema(description = "导入失败的机器人集合，key 为机器人ID，value 为失败原因", requiredMode = Schema.RequiredMode.REQUIRED)
    private Map<String, String> failureDeviceIds;

}
