import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 机器人信息 */
export interface Robot {
          id: number; // ID
          memberId?: number; // 会员ID
          name?: string; // 名称
          deviceId?: string; // device_id
          status?: number; // 状态 1: 启用 0: 禁用
          remark: string; // 备注
  }

// 机器人 API
export const RobotApi = {
  // 查询机器人分页
  getRobotPage: async (params: any) => {
    return await request.get({ url: `/ailebo/robot/page`, params })
  },

  // 查询机器人详情
  getRobot: async (id: number) => {
    return await request.get({ url: `/ailebo/robot/get?id=` + id })
  },

  // 新增机器人
  createRobot: async (data: Robot) => {
    return await request.post({ url: `/ailebo/robot/create`, data })
  },

  // 修改机器人
  updateRobot: async (data: Robot) => {
    return await request.put({ url: `/ailebo/robot/update`, data })
  },

  // 删除机器人
  deleteRobot: async (id: number) => {
    return await request.delete({ url: `/ailebo/robot/delete?id=` + id })
  },

  /** 批量删除机器人 */
  deleteRobotList: async (ids: number[]) => {
    return await request.delete({ url: `/ailebo/robot/delete-list?ids=${ids.join(',')}` })
  },

  // 导出机器人 Excel
  exportRobot: async (params) => {
    return await request.download({ url: `/ailebo/robot/export-excel`, params })
  },

  // 下载机器人导入模板
  importRobotTemplate: async () => {
    return await request.download({ url: `/ailebo/robot/get-import-template` })
  }
}