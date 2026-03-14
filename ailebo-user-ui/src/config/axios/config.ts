export const config = {
  // 请求结果的成功code
  result_code: 0,
  // 请求超时时间，毫秒（默认10分钟）
  request_timeout: 600000,
  // api 请求基础路径
  // base_url: import.meta.env.VITE_BASE_URL || 'http://localhost:8080'
  base_url: import.meta.env.VITE_BASE_URL + import.meta.env.VITE_API_URL,
}

