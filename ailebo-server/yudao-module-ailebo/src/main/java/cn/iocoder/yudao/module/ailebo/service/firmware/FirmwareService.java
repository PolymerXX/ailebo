package cn.iocoder.yudao.module.ailebo.service.firmware;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.ailebo.controller.admin.firmware.vo.*;
import cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareLatestRespVO;
import cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareDownloadRespVO;
import cn.iocoder.yudao.module.ailebo.dal.dataobject.firmware.FirmwareDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 固件 Service 接口
 *
 * @author ailebo
 */
public interface FirmwareService {

    /**
     * 创建固件
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFirmware(@Valid FirmwareSaveReqVO createReqVO);

    /**
     * 更新固件
     *
     * @param updateReqVO 更新信息
     */
    void updateFirmware(@Valid FirmwareSaveReqVO updateReqVO);

    /**
     * 删除固件
     *
     * @param id 编号
     */
    void deleteFirmware(Long id);

    /**
    * 批量删除固件
    *
    * @param ids 编号
    */
    void deleteFirmwareListByIds(List<Long> ids);

    /**
     * 获得固件
     *
     * @param id 编号
     * @return 固件
     */
    FirmwareDO getFirmware(Long id);

    /**
     * 获得固件分页
     *
     * @param pageReqVO 分页查询
     * @return 固件分页
     */
    PageResult<FirmwareDO> getFirmwarePage(FirmwarePageReqVO pageReqVO);

    /**
     * 获取最新固件版本信息
     *
     * @return 最新固件版本信息
     */
    AppFirmwareLatestRespVO getLatestFirmware();

    /**
     * 根据版本号获取固件下载信息
     *
     * @param version 版本号
     * @return 固件下载信息
     */
    AppFirmwareDownloadRespVO getFirmwareDownload(String version);

    /**
     * 根据版本号和设备ID获取固件信息
     *
     * @param version 版本号
     * @param deviceId 设备ID
     * @return 固件信息
     */
    cn.iocoder.yudao.module.ailebo.controller.app.firmware.vo.AppFirmwareGetByVersionRespVO getFirmwareByVersion(String version, String deviceId);

}