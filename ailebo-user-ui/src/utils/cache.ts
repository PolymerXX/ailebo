import WebStorageCache from 'web-storage-cache'

const wsCache = new WebStorageCache({
  storage: 'localStorage'
})

export const CACHE_KEY = {
  USER: 'user',
  ROLE_ROUTERS: 'roleRouters'
}

export const useCache = () => {
  return {
    wsCache
  }
}

export const deleteUserCache = () => {
  wsCache.delete(CACHE_KEY.USER)
  wsCache.delete(CACHE_KEY.ROLE_ROUTERS)
}

