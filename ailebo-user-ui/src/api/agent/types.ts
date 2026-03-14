

// 智能体信息
export interface AgentVO {
  id: number
  name: string
  botName: string
  description?: string
  avatar?: string
  status: number
  createTime: string
  updateTime: string
}

// 智能体列表请求
export interface AgentPageReqVO {
  pageNo: number
  pageSize: number
  status?: number
}

// 分页响应
export interface PageResult<T> {
  list: T[]
  total: number
}

// 创建智能体请求
export interface AgentCreateReqVO {
  name: string
  botName: string
  botId: string
  appId: string
  publicKey: string
  privateKey: string
  voiceId: string
  status: number
  content?: string
  contentType?: string
  remark?: string
}

// 更新智能体请求
export interface AgentUpdateReqVO {
  id: number
  name: string
  botName: string
  botId: string
  appId: string
  publicKey: string
  privateKey: string
  voiceId: string
  status: number
  content?: string
  contentType?: string
  remark?: string
}

// 启用/停用智能体请求
export interface AgentEnableReqVO {
  id: number
  enable: boolean
}

// 学习中心教程响应
export interface AgentTutorialRespVO {
  content: string
}

