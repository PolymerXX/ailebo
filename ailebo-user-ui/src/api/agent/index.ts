import request from '@/config/axios'
import type { AgentVO, AgentPageReqVO, PageResult, AgentCreateReqVO, AgentUpdateReqVO, AgentEnableReqVO, AgentTutorialRespVO } from './types'

// 获取智能体列表
export const getAgentPage = (params: AgentPageReqVO) => {
  return request.get<PageResult<AgentVO>>({ url: '/ailebo/agent/page', params })
}

// 获取智能体详情
export const getAgent = (id: number) => {
  return request.get<AgentVO>({ url: `/ailebo/agent/get?id=${id}` })
}

// 创建智能体
export const createAgent = (data: AgentCreateReqVO) => {
  return request.post({ url: '/ailebo/agent/create', data })
}

// 更新智能体
export const updateAgent = (data: AgentUpdateReqVO) => {
  return request.put({ url: '/ailebo/agent/update', data })
}

// 删除智能体
export const deleteAgent = (id: number) => {
  return request.delete({ url: `/ailebo/agent/delete?id=${id}` })
}

// 启用/停用智能体
export const enableAgent = (data: AgentEnableReqVO) => {
  return request.put({ url: '/ailebo/agent/enable', data })
}

// 复制智能体
export const duplicateAgent = (id: number) => {
  return request.post({ url: `/ailebo/agent/duplicate?id=${id}` })
}

// 获取学习中心教程
export const getTutorial = () => {
  return request.get<AgentTutorialRespVO>({ url: '/ailebo/agent/get-tutorial' })
}

