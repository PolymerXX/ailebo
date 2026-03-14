package cn.iocoder.yudao.module.ailebo.controller.app.agent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentByDeviceIdReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentCreateReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentEnableReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentInfoRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentPageReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentPageRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentTutorialRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentUpdateReqVO;
import cn.iocoder.yudao.module.ailebo.service.agent.AgentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

/**
 * 用户 App - 智能体控制器
 *
 * @author ailebo
 */
@Tag(name = "用户 App - 智能体")
@RestController
@RequestMapping("/ailebo/agent")
@Validated
public class AppAgentController {

    @Resource
    private AgentService agentService;

    @PostMapping("/get-agent-by-device-id")
    @Operation(summary = "通过设备ID获取智能体信息")
    @PermitAll
    public CommonResult<AppAgentRespVO> getAgentByDeviceId(@Valid @RequestBody AppAgentByDeviceIdReqVO reqVO) {
        return success(agentService.getAgentByDeviceId(reqVO.getDeviceId()));
    }

    @PostMapping("/create")
    @Operation(summary = "创建智能体")
    @PermitAll
    public CommonResult<Long> createAgent(@Valid @RequestBody AppAgentCreateReqVO createReqVO) {
        return success(agentService.createAgentByApp(getLoginUserId(), createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新智能体")
    @PermitAll
    public CommonResult<Boolean> updateAgent(@Valid @RequestBody AppAgentUpdateReqVO updateReqVO) {
        agentService.updateAgentByApp(getLoginUserId(), updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除智能体")
    @Parameter(name = "id", description = "智能体编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteAgent(@RequestParam("id") Long id) {
        agentService.deleteAgentByApp(getLoginUserId(), id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取智能体分页")
    @PermitAll
    public CommonResult<PageResult<AppAgentPageRespVO>> getAgentPage(@Valid AppAgentPageReqVO pageReqVO) {
        return success(agentService.getAgentPageByApp(getLoginUserId(), pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "获取智能体详情")
    @Parameter(name = "id", description = "智能体编号", required = true, example = "1")
    @PermitAll
    public CommonResult<AppAgentInfoRespVO> getAgentInfo(@RequestParam("id") Long id) {
        return success(agentService.getAgentInfoByApp(getLoginUserId(), id));
    }

    @PutMapping("/enable")
    @Operation(summary = "启用/禁用智能体")
    @PermitAll
    public CommonResult<Boolean> enableAgent(@Valid @RequestBody AppAgentEnableReqVO reqVO) {
        agentService.enableAgentByApp(getLoginUserId(), reqVO.getId(), reqVO.getEnable());
        return success(true);
    }

    @GetMapping("/get-tutorial")
    @Operation(summary = "获取学习中心教程")
    @PermitAll
    public CommonResult<AppAgentTutorialRespVO> getTutorial() {
        return success(agentService.getTutorial());
    }

    @PostMapping("/duplicate")
    @Operation(summary = "复制智能体")
    @Parameter(name = "id", description = "要复制的智能体编号", required = true, example = "1")
    @PermitAll
    public CommonResult<Long> duplicateAgent(@RequestParam("id") Long id) {
        return success(agentService.duplicateAgentByApp(getLoginUserId(), id));
    }

}
