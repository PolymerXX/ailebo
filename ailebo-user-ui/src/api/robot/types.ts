// 智能体状态
export enum RobotStatus {
  IDLE = 'idle',       // 启用
  IN_USE = 'in_use',   // 使用中
  DISABLED = 'disabled' // 禁用
}

// 智能体信息
export interface RobotVO {
  id: number
  name: string
  description: string
  avatar?: string
  status: RobotStatus
  updateTime: string
}

// 智能体列表请求
export interface RobotPageReqVO {
  pageNo: number
  pageSize: number
  status?: RobotStatus
}

// 分页响应
export interface PageResult<T> {
  list: T[]
  total: number
}

// 创建/更新智能体请求
export interface RobotSaveReqVO {
  id?: number
  name: string
  description: string
  avatar?: string
}

// 机器人信息
export interface RobotInfoVO {
  id: number
  deviceId: string
  name: string
  status: string
  bindTime: string
  lastOnlineTime?: string
}

// 绑定机器人请求
export interface RobotBindReqVO {
  deviceId: string
  name?: string
}

