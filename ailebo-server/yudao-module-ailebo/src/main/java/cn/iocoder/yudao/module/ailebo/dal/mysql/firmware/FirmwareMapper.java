package cn.iocoder.yudao.module.ailebo.dal.mysql.firmware;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.firmware.FirmwareDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.ailebo.controller.admin.firmware.vo.*;

/**
 * 固件 Mapper
 *
 * @author ailebo
 */
@Mapper
public interface FirmwareMapper extends BaseMapperX<FirmwareDO> {

    default PageResult<FirmwareDO> selectPage(FirmwarePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FirmwareDO>()
                .eqIfPresent(FirmwareDO::getVersion, reqVO.getVersion())
                .eqIfPresent(FirmwareDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(FirmwareDO::getStatus, reqVO.getStatus())
                .eqIfPresent(FirmwareDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(FirmwareDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(FirmwareDO::getId));
    }

    /**
     * 获取最新的启用状态固件
     *
     * @return 最新固件信息
     */
    default FirmwareDO selectLatestFirmware() {
        return selectOne(new LambdaQueryWrapperX<FirmwareDO>()
                .eq(FirmwareDO::getStatus, 1) // 只查询启用状态的固件
                .orderByDesc(FirmwareDO::getCreateTime)
                .last("LIMIT 1"));
    }

    /**
     * 根据版本号查询固件
     *
     * @param version 版本号
     * @return 固件信息
     */
    default FirmwareDO selectByVersion(String version) {
        return selectOne(new LambdaQueryWrapperX<FirmwareDO>()
                .eq(FirmwareDO::getVersion, version)
                .eq(FirmwareDO::getStatus, 1)); // 只查询启用状态的固件
    }

}