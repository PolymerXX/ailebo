package cn.iocoder.yudao.module.ailebo.service.firmware;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import cn.iocoder.yudao.module.ailebo.controller.admin.firmware.vo.*;
import cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareLatestRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareDownloadRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareGetByVersionRespVO;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.firmware.FirmwareDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.ailebo.dal.mysql.firmware.FirmwareMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.ailebo.enums.ErrorCodeConstants.*;

/**
 * 固件 Service 实现类
 *
 * @author ailebo
 */
@Service
@Validated
public class FirmwareServiceImpl implements FirmwareService {

    @Resource
    private FirmwareMapper firmwareMapper;

    @Override
    public Long createFirmware(FirmwareSaveReqVO createReqVO) {
        // 插入
        FirmwareDO firmware = BeanUtils.toBean(createReqVO, FirmwareDO.class);
        firmwareMapper.insert(firmware);

        // 返回
        return firmware.getId();
    }

    @Override
    public void updateFirmware(FirmwareSaveReqVO updateReqVO) {
        // 校验存在
        validateFirmwareExists(updateReqVO.getId());
        // 更新
        FirmwareDO updateObj = BeanUtils.toBean(updateReqVO, FirmwareDO.class);
        firmwareMapper.updateById(updateObj);
    }

    @Override
    public void deleteFirmware(Long id) {
        // 校验存在
        validateFirmwareExists(id);
        // 删除
        firmwareMapper.deleteById(id);
    }

    @Override
        public void deleteFirmwareListByIds(List<Long> ids) {
        // 删除
        firmwareMapper.deleteByIds(ids);
        }


    private void validateFirmwareExists(Long id) {
        if (firmwareMapper.selectById(id) == null) {
            throw exception(FIRMWARE_NOT_EXISTS);
        }
    }

    @Override
    public FirmwareDO getFirmware(Long id) {
        return firmwareMapper.selectById(id);
    }

    @Override
    public PageResult<FirmwareDO> getFirmwarePage(FirmwarePageReqVO pageReqVO) {
        return firmwareMapper.selectPage(pageReqVO);
    }

    @Override
    public AppFirmwareLatestRespVO getLatestFirmware() {
        // 查询最新的启用状态固件
        FirmwareDO latestFirmware = firmwareMapper.selectLatestFirmware();
        if (latestFirmware == null) {
            throw exception(FIRMWARE_LATEST_NOT_EXISTS);
        }

        // 构建响应对象
        AppFirmwareLatestRespVO respVO = new AppFirmwareLatestRespVO();
        respVO.setVersion(latestFirmware.getVersion());
        respVO.setUpdateTime(latestFirmware.getUpdateTime());
        respVO.setFileUrl(latestFirmware.getFileUrl());
        return respVO;
    }

    @Override
    public AppFirmwareDownloadRespVO getFirmwareDownload(String version) {
        // 根据版本号查询固件
        FirmwareDO firmware = firmwareMapper.selectByVersion(version);
        if (firmware == null) {
            throw exception(FIRMWARE_VERSION_NOT_EXISTS);
        }

        // 构建响应对象
        AppFirmwareDownloadRespVO respVO = new AppFirmwareDownloadRespVO();
        respVO.setVersion(firmware.getVersion());
        respVO.setFileUrl(firmware.getFileUrl());
        return respVO;
    }

    @Override
    public AppFirmwareGetByVersionRespVO getFirmwareByVersion(String version, String deviceId) {
        // 根据版本号查询固件
        FirmwareDO firmware = firmwareMapper.selectByVersion(version);
        if (firmware == null) {
            throw exception(FIRMWARE_VERSION_NOT_EXISTS);
        }

        // 构建响应对象
        return BeanUtils.toBean(firmware, AppFirmwareGetByVersionRespVO.class);
    }

}