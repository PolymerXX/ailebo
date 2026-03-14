import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 智能体信息 */
export interface Agent {
          id: number; // ID
          memberId?: number; // 会员ID
          name?: string; // 名称
          avatar?: string; // 头像
          token?: string; // token
          voiceId?: string; // 声音ID
          botName?: string; // 机器人名称
          botId?: string; // 机器人ID
          appId?: string; // app_id
          publicKey?: string; // public_key
          privateKey?: string; // private_key
          tone?: number; // 音色 1: 女声 2: 男声
          contentType?: string; // 内容类型 text: 文本 image: 图片
          content?: string; // 内容
          status?: number; // 状态 1: 启用 0: 禁用
          remark: string; // 备注
  }

// 智能体 API
export const AgentApi = {
  // 查询智能体分页
  getAgentPage: async (params: any) => {
    return await request.get({ url: `/ailebo/agent/page`, params })
  },

  // 查询智能体详情
  getAgent: async (id: number) => {
    return await request.get({ url: `/ailebo/agent/get?id=` + id })
  },

  // 新增智能体
  createAgent: async (data: Agent) => {
    return await request.post({ url: `/ailebo/agent/create`, data })
  },

  // 修改智能体
  updateAgent: async (data: Agent) => {
    return await request.put({ url: `/ailebo/agent/update`, data })
  },

  // 删除智能体
  deleteAgent: async (id: number) => {
    return await request.delete({ url: `/ailebo/agent/delete?id=` + id })
  },

  /** 批量删除智能体 */
  deleteAgentList: async (ids: number[]) => {
    return await request.delete({ url: `/ailebo/agent/delete-list?ids=${ids.join(',')}` })
  },

  // 导出智能体 Excel
  exportAgent: async (params) => {
    return await request.download({ url: `/ailebo/agent/export-excel`, params })
  }
}