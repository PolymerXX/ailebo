import { defineStore } from 'pinia'
import { store } from '@/store'
import { removeToken } from '@/utils/auth'
import { CACHE_KEY, useCache } from '@/utils/cache'

const { wsCache } = useCache()

interface UserVO {
  id: number
  nickname: string
  avatar?: string
}

interface UserInfoVO {
  isSetUser: boolean
  user: UserVO
}

export const useUserStore = defineStore('user', {
  state: (): UserInfoVO => {
    // 从缓存中恢复用户信息
    const cachedUser = wsCache.get(CACHE_KEY.USER)
    if (cachedUser && cachedUser.user) {
      return {
        isSetUser: true,
        user: cachedUser.user
      }
    }
    return {
      isSetUser: false,
      user: {
        id: 0,
        nickname: ''
      }
    }
  },
  getters: {
    getIsSetUser(): boolean {
      return this.isSetUser
    },
    getUser(): UserVO {
      return this.user
    }
  },
  actions: {
    setUserInfo(userInfo: any) {
      this.user = userInfo.user
      this.isSetUser = true
      wsCache.set(CACHE_KEY.USER, userInfo)
    },
    resetState() {
      this.isSetUser = false
      this.user = {
        id: 0,
        nickname: ''
      }
    },
    async logout() {
      removeToken()
      this.resetState()
      wsCache.delete(CACHE_KEY.USER)
    }
  }
})

export const useUserStoreWithOut = () => {
  return useUserStore(store)
}

