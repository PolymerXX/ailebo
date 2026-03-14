import request from '@/config/axios'
import type { NameLoginVO, LoginRespVO } from './types'

// 使用真实名字 + 密码登录
export const nameLogin = (data: NameLoginVO) => {
  return request.post<LoginRespVO>({ url: '/member/auth/name-login', data })
}

// 登出
export const logout = () => {
  return request.post({ url: '/member/auth/logout' })
}

