package cn.iocoder.yudao.module.ailebo.dal.mysql.agent;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.agent.AgentDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.ailebo.controller.admin.agent.vo.*;
import cn.iocoder.yudao.module.ailebo.controller.app.agent.vo.AppAgentPageReqVO;

/**
 * 智能体 Mapper
 *
 * @author ailebo
 */
@Mapper
public interface AgentMapper extends BaseMapperX<AgentDO> {

    default PageResult<AgentDO> selectPage(AgentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AgentDO>()
                .eqIfPresent(AgentDO::getMemberId, reqVO.getMemberId())
                .likeIfPresent(AgentDO::getName, reqVO.getName())
                .eqIfPresent(AgentDO::getVoiceId, reqVO.getVoiceId())
                .likeIfPresent(AgentDO::getBotName, reqVO.getBotName())
                .eqIfPresent(AgentDO::getBotId, reqVO.getBotId())
                .eqIfPresent(AgentDO::getAppId, reqVO.getAppId())
                .eqIfPresent(AgentDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AgentDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(AgentDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AgentDO::getId));
    }

    /**
     * 根据会员ID和状态查询智能体
     *
     * @param memberId 会员ID
     * @param status 状态
     * @return 智能体信息
     */
    default AgentDO selectByMemberIdAndStatus(Long memberId, Integer status) {
        return selectOne(new LambdaQueryWrapperX<AgentDO>()
                .eq(AgentDO::getMemberId, memberId)
                .eq(AgentDO::getStatus, status));
    }

    /**
     * 根据会员ID查询所有智能体列表
     *
     * @param memberId 会员ID
     * @return 智能体列表
     */
    default List<AgentDO> selectListByMemberId(Long memberId) {
        return selectList(new LambdaQueryWrapperX<AgentDO>()
                .eq(AgentDO::getMemberId, memberId));
    }

    /**
     * App 端 - 根据会员ID分页查询智能体
     *
     * @param memberId 会员ID
     * @param reqVO 分页查询条件
     * @return 智能体分页结果
     */
    default PageResult<AgentDO> selectPageByMemberId(Long memberId, AppAgentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AgentDO>()
                .eq(AgentDO::getMemberId, memberId)
                .likeIfPresent(AgentDO::getName, reqVO.getName())
                .eqIfPresent(AgentDO::getStatus, reqVO.getStatus())
                .orderByDesc(AgentDO::getId));
    }

}