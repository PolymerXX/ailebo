package cn.iocoder.yudao.module.ailebo.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * AI乐博错误码枚举类
 *
 * ailebo 系统，使用 1-100-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== AI乐博通用错误 1-100-001-000 ==========
    ErrorCode AILEBO_NOT_EXISTS = new ErrorCode(1_100_001_001, "AI乐博记录不存在");
    ErrorCode AILEBO_DISABLED = new ErrorCode(1_100_001_002, "AI乐博功能已禁用");


    // ========== 智能体 1-100-002-000 ==========
    ErrorCode AGENT_NOT_EXISTS = new ErrorCode(1_100_002_002, "智能体不存在");
    ErrorCode AGENT_NOT_BELONG_TO_MEMBER = new ErrorCode(1_100_002_004, "智能体不属于当前会员");

    // ========== 固件 1-100-003-000 ==========
    ErrorCode FIRMWARE_NOT_EXISTS = new ErrorCode(1_100_003_002, "固件不存在");
    ErrorCode FIRMWARE_LATEST_NOT_EXISTS = new ErrorCode(1_100_003_003, "暂无可用的最新固件版本");
    ErrorCode FIRMWARE_VERSION_NOT_EXISTS = new ErrorCode(1_100_003_004, "指定版本的固件不存在");

    // ========== 机器人 1-100-004-000 ==========
    ErrorCode ROBOT_NOT_EXISTS = new ErrorCode(1_100_004_002, "机器人不存在");
    ErrorCode ROBOT_NOT_FOUND_BY_DEVICE_ID = new ErrorCode(1_100_004_003, "根据设备ID未找到机器人");
    ErrorCode ROBOT_MEMBER_ALREADY_BOUND = new ErrorCode(1_100_004_004, "该会员已关联其他机器人，一个会员只能关联一个机器人");
    ErrorCode ROBOT_ALREADY_BOUND_TO_OTHER_MEMBER = new ErrorCode(1_100_004_005, "该机器人已被其他会员绑定");
    ErrorCode ROBOT_NOT_BOUND = new ErrorCode(1_100_004_006, "机器人未绑定到当前会员");
    ErrorCode ROBOT_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_100_004_007, "导入机器人数据不能为空");
    ErrorCode ROBOT_DEVICE_ID_EXISTS = new ErrorCode(1_100_004_008, "机器人ID已存在");
    ErrorCode AGENT_NOT_FOUND_BY_MEMBER_ID = new ErrorCode(1_100_002_003, "根据会员ID未找到启用状态的智能体");

}
