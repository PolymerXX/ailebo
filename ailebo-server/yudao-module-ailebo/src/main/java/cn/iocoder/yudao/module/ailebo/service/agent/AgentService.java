package cn.iocoder.yudao.module.ailebo.service.agent;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.ailebo.controller.admin.agent.vo.*;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentCreateReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentInfoRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentPageReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentPageRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentTutorialRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentUpdateReqVO;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.agent.AgentDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 智能体 Service 接口
 *
 * @author ailebo
 */
public interface AgentService {

    /**
     * 创建智能体
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAgent(@Valid AgentSaveReqVO createReqVO);

    /**
     * 更新智能体
     *
     * @param updateReqVO 更新信息
     */
    void updateAgent(@Valid AgentSaveReqVO updateReqVO);

    /**
     * 删除智能体
     *
     * @param id 编号
     */
    void deleteAgent(Long id);

    /**
    * 批量删除智能体
    *
    * @param ids 编号
    */
    void deleteAgentListByIds(List<Long> ids);

    /**
     * 获得智能体
     *
     * @param id 编号
     * @return 智能体
     */
    AgentDO getAgent(Long id);

    /**
     * 获得智能体分页
     *
     * @param pageReqVO 分页查询
     * @return 智能体分页
     */
    PageResult<AgentDO> getAgentPage(AgentPageReqVO pageReqVO);

    /**
     * 通过设备ID获取智能体信息
     *
     * @param deviceId 设备ID
     * @return 智能体响应信息
     */
    AppAgentRespVO getAgentByDeviceId(String deviceId);

    // ========== App 端接口 ==========

    /**
     * App 端 - 创建智能体
     *
     * @param memberId 会员ID
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAgentByApp(Long memberId, @Valid AppAgentCreateReqVO createReqVO);

    /**
     * App 端 - 更新智能体
     *
     * @param memberId 会员ID
     * @param updateReqVO 更新信息
     */
    void updateAgentByApp(Long memberId, @Valid AppAgentUpdateReqVO updateReqVO);

    /**
     * App 端 - 删除智能体
     *
     * @param memberId 会员ID
     * @param id 编号
     */
    void deleteAgentByApp(Long memberId, Long id);

    /**
     * App 端 - 获取智能体分页
     *
     * @param memberId 会员ID
     * @param pageReqVO 分页查询条件
     * @return 智能体分页结果
     */
    PageResult<AppAgentPageRespVO> getAgentPageByApp(Long memberId, @Valid AppAgentPageReqVO pageReqVO);

    /**
     * App 端 - 获取智能体详情
     *
     * @param memberId 会员ID
     * @param id 智能体ID
     * @return 智能体详情
     */
    AppAgentInfoRespVO getAgentInfoByApp(Long memberId, Long id);

    /**
     * App 端 - 启用/禁用智能体
     *
     * @param memberId 会员ID
     * @param id 智能体ID
     * @param enable 是否启用（true-启用，false-禁用）
     */
    void enableAgentByApp(Long memberId, Long id, Boolean enable);

    /**
     * App 端 - 获取学习中心教程
     *
     * @return 教程内容
     */
    AppAgentTutorialRespVO getTutorial();

    /**
     * App 端 - 复制智能体
     *
     * @param memberId 会员ID
     * @param agentId 要复制的智能体ID
     * @return 新创建的智能体ID
     */
    Long duplicateAgentByApp(Long memberId, Long agentId);

}