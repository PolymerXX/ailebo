package cn.iocoder.yudao.module.ailebo.controller.admin.robot;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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

import cn.iocoder.yudao.module.ailebo.controller.admin.robot.vo.*;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.robot.RobotDO;
import cn.iocoder.yudao.module.ailebo.service.robot.RobotService;

@Tag(name = "管理后台 - 机器人")
@RestController
@RequestMapping("/ailebo/robot")
@Validated
public class RobotController {

    @Resource
    private RobotService robotService;

    @PostMapping("/create")
    @Operation(summary = "创建机器人")
    @PreAuthorize("@ss.hasPermission('ailebo:robot:create')")
    public CommonResult<Long> createRobot(@Valid @RequestBody RobotSaveReqVO createReqVO) {
        return success(robotService.createRobot(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新机器人")
    @PreAuthorize("@ss.hasPermission('ailebo:robot:update')")
    public CommonResult<Boolean> updateRobot(@Valid @RequestBody RobotSaveReqVO updateReqVO) {
        robotService.updateRobot(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除机器人")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ailebo:robot:delete')")
    public CommonResult<Boolean> deleteRobot(@RequestParam("id") Long id) {
        robotService.deleteRobot(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除机器人")
                @PreAuthorize("@ss.hasPermission('ailebo:robot:delete')")
    public CommonResult<Boolean> deleteRobotList(@RequestParam("ids") List<Long> ids) {
        robotService.deleteRobotListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得机器人")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ailebo:robot:query')")
    public CommonResult<RobotRespVO> getRobot(@RequestParam("id") Long id) {
        RobotDO robot = robotService.getRobot(id);
        return success(BeanUtils.toBean(robot, RobotRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得机器人分页")
    @PreAuthorize("@ss.hasPermission('ailebo:robot:query')")
    public CommonResult<PageResult<RobotRespVO>> getRobotPage(@Valid RobotPageReqVO pageReqVO) {
        PageResult<RobotDO> pageResult = robotService.getRobotPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RobotRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出机器人 Excel")
    @PreAuthorize("@ss.hasPermission('ailebo:robot:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRobotExcel(@Valid RobotPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RobotDO> list = robotService.getRobotPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "机器人.xls", "数据", RobotRespVO.class,
                        BeanUtils.toBean(list, RobotRespVO.class));
    }

    @GetMapping("/get-import-template")
    @Operation(summary = "获得导入机器人模板")
    public void importTemplate(HttpServletResponse response) throws IOException {
        // 手动创建导出 demo
        List<RobotImportExcelVO> list = Arrays.asList(
                RobotImportExcelVO.builder().name("机器人1").deviceId("001A2B3C4D5E").bindMember("").remark("").build(),
                RobotImportExcelVO.builder().name("机器人2").deviceId("001A2B3C4D5E").bindMember("").remark("").build()
        );
        // 输出
        ExcelUtils.write(response, "机器人导入模板.xls", "机器人列表", RobotImportExcelVO.class, list);
    }

    @PostMapping("/import")
    @Operation(summary = "导入机器人")
    @Parameters({
            @Parameter(name = "file", description = "Excel 文件", required = true),
            @Parameter(name = "updateSupport", description = "是否支持更新，默认为 true", example = "true")
    })
    @PreAuthorize("@ss.hasPermission('ailebo:robot:import')")
    public CommonResult<RobotImportRespVO> importExcel(@RequestParam("file") MultipartFile file,
                                                       @RequestParam(value = "updateSupport", required = false, defaultValue = "true") Boolean updateSupport) throws Exception {
        List<RobotImportExcelVO> list = ExcelUtils.read(file, RobotImportExcelVO.class);
        return success(robotService.importRobotList(list, updateSupport));
    }

}