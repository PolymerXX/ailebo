import { service } from './service'
import { config } from './config'

const { result_code } = config

const request = (option: any) => {
  const { url, method, params, data, headers, responseType } = option
  return service({
    url: url,
    method,
    params,
    data,
    responseType: responseType,
    headers: {
      'Content-Type': 'application/json;charset=UTF-8',
      ...headers
    }
  })
}

export default {
  get: <T = any>(option: any) => {
    return request({ method: 'get', ...option }) as Promise<IResponse<T>>
  },
  post: <T = any>(option: any) => {
    return request({ method: 'post', ...option }) as Promise<IResponse<T>>
  },
  delete: <T = any>(option: any) => {
    return request({ method: 'delete', ...option }) as Promise<IResponse<T>>
  },
  put: <T = any>(option: any) => {
    return request({ method: 'put', ...option }) as Promise<IResponse<T>>
  }
}

export interface IResponse<T = any> {
  code: number
  data: T
  msg: string
}

