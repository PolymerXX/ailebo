import axios, { AxiosError, AxiosInstance, AxiosResponse, InternalAxiosRequestConfig } from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'
import { config } from './config'
import { getAccessToken, removeToken } from '@/utils/auth'
import errorCode from './errorCode'

const { result_code, base_url, request_timeout } = config

// 需要忽略的提示
const ignoreMsgs = ['无效的刷新令牌', '刷新令牌已过期']

// 是否显示重新登录
export const isRelogin = { show: false }

// 创建 axios 实例
const service: AxiosInstance = axios.create({
  baseURL: base_url,
  timeout: request_timeout,
  withCredentials: false
})

// request 拦截器
service.interceptors.request.use(
  (config: InternalAxiosRequestConfig) => {
    const accessToken = getAccessToken()
    if (accessToken) {
      config.headers.Authorization = 'Bearer ' + accessToken
    }
    return config
  },
  (error: AxiosError) => {
    console.log(error)
    return Promise.reject(error)
  }
)

// response 拦截器
service.interceptors.response.use(
  async (response: AxiosResponse<any>) => {
    const { data } = response
    if (!data) {
      throw new Error('请求没有返回数据')
    }

    const code = data.code || result_code
    const msg = data.msg || errorCode[code] || errorCode['default']

    if (ignoreMsgs.indexOf(msg) !== -1) {
      return Promise.reject(msg)
    } else if (code === 401) {
      return handleAuthorized()
    } else if (code === 500) {
      ElMessage.error('服务器内部错误')
      return Promise.reject(new Error(msg))
    } else if (code !== 200 && code !== 0) {
      ElMessage.error(msg)
      return Promise.reject('error')
    } else {
      return data
    }
  },
  (error: AxiosError) => {
    console.log('err' + error)
    let { message } = error
    if (message === 'Network Error') {
      message = '网络连接异常'
    } else if (message.includes('timeout')) {
      message = '系统接口请求超时'
    } else if (message.includes('Request failed with status code')) {
      message = '系统接口' + message.substr(message.length - 3) + '异常'
    }
    ElMessage.error(message)
    return Promise.reject(error)
  }
)

const handleAuthorized = () => {
  if (!isRelogin.show) {
    if (window.location.href.includes('login')) {
      return
    }
    isRelogin.show = true
    ElMessageBox.confirm('登录状态已过期，您可以继续留在该页面，或者重新登录', '系统提示', {
      showCancelButton: false,
      closeOnClickModal: false,
      showClose: false,
      closeOnPressEscape: false,
      confirmButtonText: '重新登录',
      type: 'warning'
    }).then(() => {
      removeToken()
      isRelogin.show = false
      window.location.href = '/login'
    })
  }
  return Promise.reject('登录状态已过期')
}

export { service }

