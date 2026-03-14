package cn.iocoder.yudao.module.ailebo.controller.app.robot;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.ailebo.controller.app.robot.vo.AppRobotBindReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.robot.vo.AppRobotInfoReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.robot.vo.AppRobotInfoRespVO;
import cn.iocoder.yudao.module.ailebo.service.robot.RobotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

/**
 * 用户 App - 机器人控制器
 *
 * @author ailebo
 */
@Tag(name = "用户 App - 机器人")
@RestController
@RequestMapping("/ailebo/robot")
@Validated
public class AppRobotController {

    @Resource
    private RobotService robotService;

    @PostMapping("/bind")
    @Operation(summary = "绑定机器人")
    @PermitAll
    public CommonResult<Boolean> bindRobot(@Valid @RequestBody AppRobotBindReqVO reqVO) {
        robotService.bindRobot(getLoginUserId(), reqVO.getDeviceId(),reqVO.getName());
        return success(true);
    }

    @PostMapping("/unbind")
    @Operation(summary = "解绑机器人")
    @PermitAll
    public CommonResult<Boolean> unbindRobot() {
        robotService.unbindRobot(getLoginUserId());
        return success(true);
    }

    @GetMapping("/info")
    @Operation(summary = "查看机器人信息")
    @PermitAll
    public CommonResult<AppRobotInfoRespVO> getRobotInfo() {
        return success(robotService.getRobotInfo(getLoginUserId()));
    }

    @PostMapping("/get-info-by-device-id")
    @Operation(summary = "查看机器人信息")
    @PermitAll
    public CommonResult<AppRobotInfoRespVO> getRobotInfo(@Valid @RequestBody AppRobotInfoReqVO reqVO) {
        return success(robotService.getRobotInfo(reqVO.getDeviceId()));
    }

}

