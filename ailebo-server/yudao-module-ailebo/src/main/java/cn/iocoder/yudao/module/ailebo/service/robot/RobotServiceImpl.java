package cn.iocoder.yudao.module.ailebo.service.robot;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import cn.iocoder.yudao.module.ailebo.controller.admin.robot.vo.*;
import cn.iocoder.yudao.module.ailebo.controller.app.robot.vo.AppRobotInfoRespVO;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.robot.RobotDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.ailebo.dal.mysql.robot.RobotMapper;
import cn.iocoder.yudao.module.member.dal.dataobject.user.MemberUserDO;
import cn.iocoder.yudao.module.member.dal.mysql.user.MemberUserMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.ailebo.enums.ErrorCodeConstants.*;

/**
 * 机器人 Service 实现类
 *
 * @author ailebo
 */
@Service
@Validated
public class RobotServiceImpl implements RobotService {

    @Resource
    private RobotMapper robotMapper;

    @Resource
    private MemberUserMapper memberUserMapper;

    @Override
    public Long createRobot(RobotSaveReqVO createReqVO) {
        // 校验会员是否已关联其他机器人
        validateMemberNotBound(createReqVO.getMemberId(), null);
        
        // 插入
        RobotDO robot = BeanUtils.toBean(createReqVO, RobotDO.class);
        robotMapper.insert(robot);

        // 返回
        return robot.getId();
    }

    @Override
    public void updateRobot(RobotSaveReqVO updateReqVO) {
        // 校验存在
        validateRobotExists(updateReqVO.getId());
        // 校验会员是否已关联其他机器人
        validateMemberNotBound(updateReqVO.getMemberId(), updateReqVO.getId());
        
        // 更新
        RobotDO updateObj = BeanUtils.toBean(updateReqVO, RobotDO.class);
        robotMapper.updateById(updateObj);

        if(updateObj.getMemberId() == null) {
            LambdaUpdateWrapper<RobotDO> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.set(RobotDO::getMemberId, null)
                    .eq(RobotDO::getId, updateObj.getId());
            robotMapper.update(updateWrapper);
        }
    }

    @Override
    public void deleteRobot(Long id) {
        // 校验存在
        validateRobotExists(id);
        // 删除
        robotMapper.deleteById(id);
    }

    @Override
        public void deleteRobotListByIds(List<Long> ids) {
        // 删除
        robotMapper.deleteByIds(ids);
        }


    private void validateRobotExists(Long id) {
        if (robotMapper.selectById(id) == null) {
            throw exception(ROBOT_NOT_EXISTS);
        }
    }

    /**
     * 校验会员是否已关联其他机器人
     * 一个会员最多只能关联一个机器人
     *
     * @param memberId 会员ID
     * @param excludeRobotId 排除的机器人ID（更新时使用）
     */
    private void validateMemberNotBound(Long memberId, Long excludeRobotId) {
        if (memberId == null) {
            return;
        }
        
        RobotDO existingRobot = robotMapper.selectByMemberId(memberId);
        // 如果存在机器人记录，且不是当前更新的机器人，则抛出异常
        if (existingRobot != null && !existingRobot.getId().equals(excludeRobotId)) {
            throw exception(ROBOT_MEMBER_ALREADY_BOUND);
        }
    }

    @Override
    public RobotDO getRobot(Long id) {
        return robotMapper.selectById(id);
    }

    @Override
    public PageResult<RobotDO> getRobotPage(RobotPageReqVO pageReqVO) {
        return robotMapper.selectPage(pageReqVO);
    }

    // ========== App 端接口实现 ==========

    @Override
    public void bindRobot(Long memberId, String deviceId,String deviceName) {
        // 1. 校验该会员是否已绑定其他机器人
        RobotDO existingRobot = robotMapper.selectByMemberId(memberId);
        if (existingRobot != null) {
            throw exception(ROBOT_MEMBER_ALREADY_BOUND);
        }

        // 2. 根据设备ID查找机器人
        RobotDO robot = robotMapper.selectByDeviceId(deviceId);
        if (robot == null) {
            throw exception(ROBOT_NOT_FOUND_BY_DEVICE_ID);
        }

        // 3. 校验机器人是否已被其他会员绑定
        if (robot.getMemberId() != null && !robot.getMemberId().equals(memberId)) {
            throw exception(ROBOT_ALREADY_BOUND_TO_OTHER_MEMBER);
        }

        // 4. 绑定机器人到会员
        RobotDO updateObj = new RobotDO();
        updateObj.setId(robot.getId());
        updateObj.setName(deviceName);
        updateObj.setMemberId(memberId);
        robotMapper.updateById(updateObj);
    }

    @Override
    public void unbindRobot(Long memberId) {
        // 1. 查询该会员绑定的机器人
        RobotDO robot = robotMapper.selectByMemberId(memberId);
        if (robot == null) {
            throw exception(ROBOT_NOT_BOUND);
        }

        // 2. 将机器人的 memberId 置空
        LambdaUpdateWrapper<RobotDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(RobotDO::getMemberId, null)
                .eq(RobotDO::getId, robot.getId());
        robotMapper.update(updateWrapper);
    }

    @Override
    public AppRobotInfoRespVO getRobotInfo(Long memberId) {
        // 查询该会员绑定的机器人
        RobotDO robot = robotMapper.selectByMemberId(memberId);
        if (robot == null) {
//            throw exception(ROBOT_NOT_BOUND);
            return null;
        }

        // 转换为响应对象
        return BeanUtils.toBean(robot, AppRobotInfoRespVO.class);
    }

    @Override
    public AppRobotInfoRespVO getRobotInfo(String deviceId) {
        RobotDO robot = robotMapper.selectByDeviceId(deviceId);
        if (robot == null) {
            throw exception(ROBOT_NOT_EXISTS);
        }

        // 转换为响应对象
        return BeanUtils.toBean(robot, AppRobotInfoRespVO.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class) // 添加事务，异常则回滚所有导入
    public RobotImportRespVO importRobotList(List<RobotImportExcelVO> importRobots, boolean isUpdateSupport) {
        // 1. 参数校验
        if (CollUtil.isEmpty(importRobots)) {
            throw exception(ROBOT_IMPORT_LIST_IS_EMPTY);
        }

        // 2. 遍历，逐个创建 or 更新
        RobotImportRespVO respVO = RobotImportRespVO.builder()
                .createDeviceIds(new ArrayList<>())
                .updateDeviceIds(new ArrayList<>())
                .failureDeviceIds(new LinkedHashMap<>())
                .build();

        importRobots.forEach(importRobot -> {
            // 2.1 校验必填字段
            try {
                if (StrUtil.isBlank(importRobot.getName())) {
                    respVO.getFailureDeviceIds().put(importRobot.getDeviceId(), "名称不能为空");
                    return;
                }
                if (StrUtil.isBlank(importRobot.getDeviceId())) {
                    respVO.getFailureDeviceIds().put(importRobot.getDeviceId(), "机器人ID不能为空");
                    return;
                }
            } catch (Exception ex) {
                respVO.getFailureDeviceIds().put(importRobot.getDeviceId(), ex.getMessage());
                return;
            }

            // 2.2 处理绑定会员逻辑
            Long memberId = null;
            if (StrUtil.isNotBlank(importRobot.getBindMember())) {
                // 通过name查找member_user表，仅匹配第一个
                MemberUserDO memberUser = memberUserMapper.selectByName(importRobot.getBindMember());
                if (memberUser != null) {
                    memberId = memberUser.getId();
                }
                // 如果找不到member，memberId保持为null
            }
            
            // 2.3 判断如果不存在，则进行插入
            RobotDO existRobot = robotMapper.selectByDeviceId(importRobot.getDeviceId());
            if (existRobot == null) {
                try {
                    RobotDO robot = new RobotDO();
                    robot.setName(importRobot.getName());
                    robot.setDeviceId(importRobot.getDeviceId());
                    robot.setRemark(importRobot.getRemark());
                    robot.setMemberId(memberId); // 设置会员ID
                    robot.setStatus(1); // 默认启用
                    robotMapper.insert(robot);
                    respVO.getCreateDeviceIds().add(importRobot.getDeviceId());
                } catch (Exception ex) {
                    respVO.getFailureDeviceIds().put(importRobot.getDeviceId(), ex.getMessage());
                }
                return;
            }

            // 2.4 如果存在，判断是否允许更新
//            if (!isUpdateSupport) {
//                respVO.getFailureDeviceIds().put(importRobot.getDeviceId(), "机器人ID已存在");
//                return;
//            }

            try {
                RobotDO updateRobot = new RobotDO();
                updateRobot.setId(existRobot.getId());
                updateRobot.setName(importRobot.getName());
                updateRobot.setRemark(importRobot.getRemark());
                updateRobot.setMemberId(memberId); // 更新会员ID
                robotMapper.updateById(updateRobot);
                
                // 如果memberId为null，需要特殊处理以确保数据库字段置为null
                if (memberId == null) {
                    LambdaUpdateWrapper<RobotDO> updateWrapper = new LambdaUpdateWrapper<>();
                    updateWrapper.set(RobotDO::getMemberId, null)
                            .eq(RobotDO::getId, updateRobot.getId());
                    robotMapper.update(updateWrapper);
                }
                
                respVO.getUpdateDeviceIds().add(importRobot.getDeviceId());
            } catch (Exception ex) {
                respVO.getFailureDeviceIds().put(importRobot.getDeviceId(), ex.getMessage());
            }
        });

        return respVO;
    }

}