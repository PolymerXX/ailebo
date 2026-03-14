package cn.iocoder.yudao.module.ailebo.service.agent;

import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import cn.iocoder.yudao.module.ailebo.controller.admin.agent.vo.*;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentCreateReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentInfoRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentPageReqVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentPageRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentTutorialRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentUpdateReqVO;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.agent.AgentDO;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.robot.RobotDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.ailebo.dal.mysql.agent.AgentMapper;
import cn.iocoder.yudao.module.ailebo.dal.mysql.robot.RobotMapper;
import cn.iocoder.yudao.module.infra.api.config.ConfigApi;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.ailebo.enums.ErrorCodeConstants.*;

/**
 * 智能体 Service 实现类
 *
 * @author ailebo
 */
@Service
@Validated
public class AgentServiceImpl implements AgentService {

    @Resource
    private AgentMapper agentMapper;
    
    @Resource
    private RobotMapper robotMapper;
    
    @Resource
    private ConfigApi configApi;

    @Override
    public Long createAgent(AgentSaveReqVO createReqVO) {
        // 如果新建的智能体状态为启用，则禁用同一会员下的其他智能体
        if (createReqVO.getStatus() != null && createReqVO.getStatus() == 1) {
            disableOtherAgents(createReqVO.getMemberId(), null);
        }
        
        // 插入
        AgentDO agent = BeanUtils.toBean(createReqVO, AgentDO.class);
        agentMapper.insert(agent);

        // 返回
        return agent.getId();
    }

    @Override
    public void updateAgent(AgentSaveReqVO updateReqVO) {
        // 校验存在
        validateAgentExists(updateReqVO.getId());
        
        // 如果更新的智能体状态为启用，则禁用同一会员下的其他智能体
        if (updateReqVO.getStatus() != null && updateReqVO.getStatus() == 1) {
            disableOtherAgents(updateReqVO.getMemberId(), updateReqVO.getId());
        }
        
        // 更新
        AgentDO updateObj = BeanUtils.toBean(updateReqVO, AgentDO.class);
        agentMapper.updateById(updateObj);
    }

    @Override
    public void deleteAgent(Long id) {
        // 校验存在
        validateAgentExists(id);
        // 删除
        agentMapper.deleteById(id);
    }

    @Override
        public void deleteAgentListByIds(List<Long> ids) {
        // 删除
        agentMapper.deleteByIds(ids);
        }


    private void validateAgentExists(Long id) {
        if (agentMapper.selectById(id) == null) {
            throw exception(AGENT_NOT_EXISTS);
        }
    }

    /**
     * 禁用同一会员下的其他智能体
     * 确保同一个会员下最多只有一个智能体处于启用状态
     *
     * @param memberId 会员ID
     * @param excludeAgentId 排除的智能体ID（更新时使用）
     */
    private void disableOtherAgents(Long memberId, Long excludeAgentId) {
        if (memberId == null) {
            return;
        }
        
        // 查询该会员下的所有智能体
        List<AgentDO> agents = agentMapper.selectListByMemberId(memberId);
        
        // 禁用除当前智能体外的所有启用状态的智能体
        for (AgentDO agent : agents) {
            // 跳过当前要启用的智能体
            if (excludeAgentId != null && agent.getId().equals(excludeAgentId)) {
                continue;
            }
            // 如果智能体是启用状态，则禁用它
            if (agent.getStatus() != null && agent.getStatus() == 1) {
                AgentDO updateObj = new AgentDO();
                updateObj.setId(agent.getId());
                updateObj.setStatus(0); // 设置为禁用状态
                agentMapper.updateById(updateObj);
            }
        }
    }

    @Override
    public AgentDO getAgent(Long id) {
        return agentMapper.selectById(id);
    }

    @Override
    public PageResult<AgentDO> getAgentPage(AgentPageReqVO pageReqVO) {
        return agentMapper.selectPage(pageReqVO);
    }

    @Override
    public AppAgentRespVO getAgentByDeviceId(String deviceId) {
        // 1. 通过设备ID查询机器人信息，获取会员ID
        RobotDO robot = robotMapper.selectByDeviceId(deviceId);
        if (robot == null) {
            throw exception(ROBOT_NOT_FOUND_BY_DEVICE_ID);
        }

        // 2. 通过会员ID查询状态为1（启用）的智能体
        AgentDO agent = agentMapper.selectByMemberIdAndStatus(robot.getMemberId(), 1);
        if (agent == null) {
            throw exception(AGENT_NOT_FOUND_BY_MEMBER_ID);
        }

        // 3. 构建响应对象
        AppAgentRespVO respVO = new AppAgentRespVO();
        respVO.setPublicKey(agent.getPublicKey());
        respVO.setPrivateKey(agent.getPrivateKey());
        respVO.setBotId(agent.getBotId());
        respVO.setBotName(agent.getBotName());
        respVO.setAppId(agent.getAppId());
        respVO.setVoiceId(agent.getVoiceId());
        respVO.setUpdateTime(agent.getUpdateTime());
        
        return respVO;
    }

    // ========== App 端接口实现 ==========

    @Override
    public Long createAgentByApp(Long memberId, AppAgentCreateReqVO createReqVO) {
        
        // 构建智能体对象
        AgentDO agent = BeanUtils.toBean(createReqVO, AgentDO.class);
        agent.setMemberId(memberId);
        
        // 插入数据库
        agentMapper.insert(agent);
        
        Long id = agent.getId();

        // 如果更新的智能体状态为启用，则禁用同一会员下的其他智能体
        if (createReqVO.getStatus() != null && createReqVO.getStatus() == 1) {
            disableOtherAgents(memberId, id);
        }

        return id;
    }

    @Override
    public void updateAgentByApp(Long memberId, AppAgentUpdateReqVO updateReqVO) {
        // 1. 校验智能体是否存在
        AgentDO existAgent = agentMapper.selectById(updateReqVO.getId());
        if (existAgent == null) {
            throw exception(AGENT_NOT_EXISTS);
        }
        
        // 2. 校验智能体是否属于当前会员
        if (!existAgent.getMemberId().equals(memberId)) {
            throw exception(AGENT_NOT_BELONG_TO_MEMBER);
        }
        
        // 3. 更新智能体
        AgentDO updateObj = BeanUtils.toBean(updateReqVO, AgentDO.class);

        agentMapper.updateById(updateObj);

        // 如果更新的智能体状态为启用，则禁用同一会员下的其他智能体
        if (updateReqVO.getStatus() != null && updateReqVO.getStatus() == 1) {
            disableOtherAgents(memberId, updateReqVO.getId());
        }
    }

    @Override
    public void deleteAgentByApp(Long memberId, Long id) {
        // 1. 校验智能体是否存在
        AgentDO existAgent = agentMapper.selectById(id);
        if (existAgent == null) {
            throw exception(AGENT_NOT_EXISTS);
        }
        
        // 2. 校验智能体是否属于当前会员
        if (!existAgent.getMemberId().equals(memberId)) {
            throw exception(AGENT_NOT_BELONG_TO_MEMBER);
        }
        
        // 3. 删除智能体
        agentMapper.deleteById(id);
    }

    @Override
    public PageResult<AppAgentPageRespVO> getAgentPageByApp(Long memberId, AppAgentPageReqVO pageReqVO) {
        // 查询当前会员的智能体分页数据
        PageResult<AgentDO> pageResult = agentMapper.selectPageByMemberId(memberId, pageReqVO);
        
        // 转换为响应对象
        return BeanUtils.toBean(pageResult, AppAgentPageRespVO.class);
    }

    @Override
    public AppAgentInfoRespVO getAgentInfoByApp(Long memberId, Long id) {
        // 1. 校验智能体是否存在
        AgentDO agent = agentMapper.selectById(id);
        if (agent == null) {
            throw exception(AGENT_NOT_EXISTS);
        }
        
        // 2. 校验智能体是否属于当前会员
        if (!agent.getMemberId().equals(memberId)) {
            throw exception(AGENT_NOT_BELONG_TO_MEMBER);
        }
        
        // 3. 转换为响应对象
        return BeanUtils.toBean(agent, AppAgentInfoRespVO.class);
    }

    @Override
    public void enableAgentByApp(Long memberId, Long id, Boolean enable) {
        // 1. 校验智能体是否存在
        AgentDO agent = agentMapper.selectById(id);
        if (agent == null) {
            throw exception(AGENT_NOT_EXISTS);
        }
        
        // 2. 校验智能体是否属于当前会员
        if (!agent.getMemberId().equals(memberId)) {
            throw exception(AGENT_NOT_BELONG_TO_MEMBER);
        }
        
        // 3. 如果是启用操作，先禁用该会员下的其他智能体
        if (enable) {
            disableOtherAgents(memberId, id);
        }
        
        // 4. 更新智能体状态（1-启用，0-禁用）
        AgentDO updateObj = new AgentDO();
        updateObj.setId(id);
        updateObj.setStatus(enable ? 1 : 0);
        agentMapper.updateById(updateObj);
    }

    @Override
    public AppAgentTutorialRespVO getTutorial() {
        // 从配置表获取学习中心教程内容
        String tutorialContent = configApi.getConfigValueByKey("article.ailebo.tutorial");
        
        // 构建响应对象
        AppAgentTutorialRespVO respVO = new AppAgentTutorialRespVO();
        respVO.setContent(tutorialContent);
        return respVO;
    }

    @Override
    public Long duplicateAgentByApp(Long memberId, Long agentId) {
        // 1. 校验智能体是否存在
        AgentDO sourceAgent = agentMapper.selectById(agentId);
        if (sourceAgent == null) {
            throw exception(AGENT_NOT_EXISTS);
        }
        
        // 2. 校验智能体是否属于当前会员
        if (!sourceAgent.getMemberId().equals(memberId)) {
            throw exception(AGENT_NOT_BELONG_TO_MEMBER);
        }
        
        // 3. 创建新的智能体对象，复制原智能体的所有字段
        AgentDO newAgent = new AgentDO();
        newAgent.setMemberId(memberId);
        newAgent.setName(sourceAgent.getName());
        newAgent.setAvatar(sourceAgent.getAvatar());
        newAgent.setToken(sourceAgent.getToken());
        newAgent.setVoiceId(sourceAgent.getVoiceId());
        newAgent.setBotName(sourceAgent.getBotName());
        newAgent.setBotId(sourceAgent.getBotId());
        newAgent.setAppId(sourceAgent.getAppId());
        newAgent.setPublicKey(sourceAgent.getPublicKey());
        newAgent.setPrivateKey(sourceAgent.getPrivateKey());
        newAgent.setTone(sourceAgent.getTone());
        newAgent.setStatus(0); // 设置状态为禁用
        newAgent.setRemark(sourceAgent.getRemark());
        newAgent.setContent(sourceAgent.getContent());
        newAgent.setContentType(sourceAgent.getContentType());
        
        // 4. 插入新的智能体
        agentMapper.insert(newAgent);
        
        return newAgent.getId();
    }

}