import WebStorageCache from 'web-storage-cache'

const wsCache = new WebStorageCache({
  storage: 'localStorage'
})

const AccessTokenKey = 'ACCESS_TOKEN'
const RefreshTokenKey = 'REFRESH_TOKEN'

// ========== Token 相关 ==========

export const getAccessToken = () => {
  return wsCache.get(AccessTokenKey)
}

export const getRefreshToken = () => {
  return wsCache.get(RefreshTokenKey)
}

export interface LoginToken {
  accessToken: string
  refreshToken: string
  expiresTime: number
}

export const setToken = (token: LoginToken) => {
  wsCache.set(AccessTokenKey, token.accessToken, { exp: token.expiresTime })
  wsCache.set(RefreshTokenKey, token.refreshToken, { exp: token.expiresTime })
}

export const removeToken = () => {
  wsCache.delete(AccessTokenKey)
  wsCache.delete(RefreshTokenKey)
}

