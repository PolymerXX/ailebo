package cn.iocoder.yudao.module.ailebo.service.robot;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.ailebo.controller.admin.robot.vo.*;
import cn.iocoder.yudao.module.ailebo.controller.app.robot.vo.AppRobotInfoRespVO;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.robot.RobotDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 机器人 Service 接口
 *
 * @author ailebo
 */
public interface RobotService {

    /**
     * 创建机器人
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRobot(@Valid RobotSaveReqVO createReqVO);

    /**
     * 更新机器人
     *
     * @param updateReqVO 更新信息
     */
    void updateRobot(@Valid RobotSaveReqVO updateReqVO);

    /**
     * 删除机器人
     *
     * @param id 编号
     */
    void deleteRobot(Long id);

    /**
    * 批量删除机器人
    *
    * @param ids 编号
    */
    void deleteRobotListByIds(List<Long> ids);

    /**
     * 获得机器人
     *
     * @param id 编号
     * @return 机器人
     */
    RobotDO getRobot(Long id);

    /**
     * 获得机器人分页
     *
     * @param pageReqVO 分页查询
     * @return 机器人分页
     */
    PageResult<RobotDO> getRobotPage(RobotPageReqVO pageReqVO);

    // ========== App 端接口 ==========

    /**
     * App 端 - 绑定机器人
     *
     * @param memberId 会员ID
     * @param deviceId 设备ID
     */
    void bindRobot(Long memberId, String deviceId,String deviceName);

    /**
     * App 端 - 解绑机器人
     *
     * @param memberId 会员ID
     */
    void unbindRobot(Long memberId);

    /**
     * App 端 - 获取机器人信息
     *
     * @param memberId 会员ID
     * @return 机器人信息
     */
    AppRobotInfoRespVO getRobotInfo(Long memberId);

    AppRobotInfoRespVO getRobotInfo(String deviceId);

    /**
     * 批量导入机器人
     *
     * @param importRobots    导入机器人列表
     * @param isUpdateSupport 是否支持更新
     * @return 导入结果
     */
    cn.iocoder.yudao.module.ailebo.controller.admin.robot.vo.RobotImportRespVO importRobotList(
            List<cn.iocoder.yudao.module.ailebo.controller.admin.robot.vo.RobotImportExcelVO> importRobots,
            boolean isUpdateSupport);
}