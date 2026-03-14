package cn.iocoder.yudao.module.ailebo.controller.app.firmware;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareLatestRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareDownloadRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareGetByVersionReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareGetByVersionRespVO;
import cn.iocoder.yudao.module.ailebo.service.firmware.FirmwareService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 用户 App - 固件控制器
 *
 * @author ailebo
 */
@Tag(name = "用户 App - 固件")
@RestController
@RequestMapping("/ailebo/firmware")
@Validated
public class AppFirmwareController {

    @Resource
    private FirmwareService firmwareService;

    @GetMapping("/get-latest-firmware")
    @Operation(summary = "获取当前最新固件版本号")
    @PermitAll
    public CommonResult<AppFirmwareLatestRespVO> getLatestFirmware() {
        return success(firmwareService.getLatestFirmware());
    }

//    @GetMapping("/download-firmware")
//    @Operation(summary = "下载指定版本号的固件文件")
//    @Parameter(name = "version", description = "版本号", required = true, example = "v1.0.0")
//    @PermitAll
//    public CommonResult<AppFirmwareDownloadRespVO> downloadFirmware(@RequestParam("version") String version) {
//        return success(firmwareService.getFirmwareDownload(version));
//    }

    @PostMapping("/get-firmware-by-version")
    @Operation(summary = "获取指定版本号的固件信息")
    @PermitAll
    public CommonResult<AppFirmwareGetByVersionRespVO> getFirmwareByVersion(@RequestBody @Valid AppFirmwareGetByVersionReqVO reqVO) {
        return success(firmwareService.getFirmwareByVersion(reqVO.getVersion(), reqVO.getDeviceId()));
    }

}
