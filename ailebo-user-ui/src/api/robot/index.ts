import request from '@/config/axios'
import type { RobotVO, RobotPageReqVO, PageResult, RobotSaveReqVO, RobotInfoVO, RobotBindReqVO } from './types'

// 获取智能体列表
export const getRobotPage = (params: RobotPageReqVO) => {
  return request.get<PageResult<RobotVO>>({ url: '/member/robot/page', params })
}

// 获取智能体详情
export const getRobot = (id: number) => {
  return request.get<RobotVO>({ url: `/member/robot/get?id=${id}` })
}

// 创建智能体
export const createRobot = (data: RobotSaveReqVO) => {
  return request.post({ url: '/member/robot/create', data })
}

// 更新智能体
export const updateRobot = (data: RobotSaveReqVO) => {
  return request.put({ url: '/member/robot/update', data })
}

// 删除智能体
export const deleteRobot = (id: number) => {
  return request.delete({ url: `/member/robot/delete?id=${id}` })
}

// 启用智能体
export const enableRobot = (id: number) => {
  return request.put({ url: `/member/robot/enable?id=${id}` })
}

// 配置智能体
export const configRobot = (id: number) => {
  return request.put({ url: `/member/robot/config?id=${id}` })
}

// 获取机器人信息
export const getRobotInfo = () => {
  return request.get<RobotInfoVO | null>({ url: '/ailebo/robot/info' })
}

// 绑定机器人
export const bindRobot = (data: RobotBindReqVO) => {
  return request.post({ url: '/ailebo/robot/bind', data })
}

// 解绑机器人
export const unbindRobot = () => {
  return request.post({ url: '/ailebo/robot/unbind' })
}

