package cn.iocoder.yudao.module.ailebo.controller.admin.firmware;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.ailebo.controller.admin.firmware.vo.*;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.firmware.FirmwareDO;
import cn.iocoder.yudao.module.ailebo.service.firmware.FirmwareService;

@Tag(name = "管理后台 - 固件")
@RestController
@RequestMapping("/ailebo/firmware")
@Validated
public class FirmwareController {

    @Resource
    private FirmwareService firmwareService;

    @PostMapping("/create")
    @Operation(summary = "创建固件")
    @PreAuthorize("@ss.hasPermission('ailebo:firmware:create')")
    public CommonResult<Long> createFirmware(@Valid @RequestBody FirmwareSaveReqVO createReqVO) {
        return success(firmwareService.createFirmware(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新固件")
    @PreAuthorize("@ss.hasPermission('ailebo:firmware:update')")
    public CommonResult<Boolean> updateFirmware(@Valid @RequestBody FirmwareSaveReqVO updateReqVO) {
        firmwareService.updateFirmware(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除固件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ailebo:firmware:delete')")
    public CommonResult<Boolean> deleteFirmware(@RequestParam("id") Long id) {
        firmwareService.deleteFirmware(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除固件")
                @PreAuthorize("@ss.hasPermission('ailebo:firmware:delete')")
    public CommonResult<Boolean> deleteFirmwareList(@RequestParam("ids") List<Long> ids) {
        firmwareService.deleteFirmwareListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得固件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ailebo:firmware:query')")
    public CommonResult<FirmwareRespVO> getFirmware(@RequestParam("id") Long id) {
        FirmwareDO firmware = firmwareService.getFirmware(id);
        return success(BeanUtils.toBean(firmware, FirmwareRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得固件分页")
    @PreAuthorize("@ss.hasPermission('ailebo:firmware:query')")
    public CommonResult<PageResult<FirmwareRespVO>> getFirmwarePage(@Valid FirmwarePageReqVO pageReqVO) {
        PageResult<FirmwareDO> pageResult = firmwareService.getFirmwarePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, FirmwareRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出固件 Excel")
    @PreAuthorize("@ss.hasPermission('ailebo:firmware:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportFirmwareExcel(@Valid FirmwarePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<FirmwareDO> list = firmwareService.getFirmwarePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "固件.xls", "数据", FirmwareRespVO.class,
                        BeanUtils.toBean(list, FirmwareRespVO.class));
    }

}