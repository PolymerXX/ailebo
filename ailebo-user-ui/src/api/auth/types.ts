// 登录请求
export interface NameLoginVO {
  name: string
  password: string
}

// 登录响应
export interface LoginRespVO {
  userId: number
  accessToken: string
  refreshToken: string
  expiresTime: number
  openid?: string
}

