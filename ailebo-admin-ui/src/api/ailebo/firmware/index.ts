import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 固件信息 */
export interface Firmware {
          id: number; // ID
          version?: string; // 版本号
          fileUrl?: string; // 文件url
          status?: number; // 状态 1: 启用 0: 禁用
          remark: string; // 备注
  }

// 固件 API
export const FirmwareApi = {
  // 查询固件分页
  getFirmwarePage: async (params: any) => {
    return await request.get({ url: `/ailebo/firmware/page`, params })
  },

  // 查询固件详情
  getFirmware: async (id: number) => {
    return await request.get({ url: `/ailebo/firmware/get?id=` + id })
  },

  // 新增固件
  createFirmware: async (data: Firmware) => {
    return await request.post({ url: `/ailebo/firmware/create`, data })
  },

  // 修改固件
  updateFirmware: async (data: Firmware) => {
    return await request.put({ url: `/ailebo/firmware/update`, data })
  },

  // 删除固件
  deleteFirmware: async (id: number) => {
    return await request.delete({ url: `/ailebo/firmware/delete?id=` + id })
  },

  /** 批量删除固件 */
  deleteFirmwareList: async (ids: number[]) => {
    return await request.delete({ url: `/ailebo/firmware/delete-list?ids=${ids.join(',')}` })
  },

  // 导出固件 Excel
  exportFirmware: async (params) => {
    return await request.download({ url: `/ailebo/firmware/export-excel`, params })
  }
}