package cn.iocoder.yudao.module.ailebo.dal.mysql.robot;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.robot.RobotDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.ailebo.controller.admin.robot.vo.*;

/**
 * 机器人 Mapper
 *
 * @author ailebo
 */
@Mapper
public interface RobotMapper extends BaseMapperX<RobotDO> {

    default PageResult<RobotDO> selectPage(RobotPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RobotDO>()
                .eqIfPresent(RobotDO::getMemberId, reqVO.getMemberId())
                .likeIfPresent(RobotDO::getName, reqVO.getName())
                .eqIfPresent(RobotDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(RobotDO::getStatus, reqVO.getStatus())
                .eqIfPresent(RobotDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(RobotDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RobotDO::getId));
    }

    /**
     * 根据设备ID查询机器人
     *
     * @param deviceId 设备ID
     * @return 机器人信息
     */
    default RobotDO selectByDeviceId(String deviceId) {
        return selectOne(new LambdaQueryWrapperX<RobotDO>()
                .eq(RobotDO::getDeviceId, deviceId));
    }

    /**
     * 根据会员ID查询机器人
     *
     * @param memberId 会员ID
     * @return 机器人信息
     */
    default RobotDO selectByMemberId(Long memberId) {
        return selectOne(new LambdaQueryWrapperX<RobotDO>()
                .eq(RobotDO::getMemberId, memberId));
    }

}