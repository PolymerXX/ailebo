import { createApp } from 'vue'
import App from './App.vue'
import router, { setupRouter } from '@/router'
import { setupStore } from '@/store'

// 引入 Element Plus 样式
import 'element-plus/dist/index.css'

// 创建应用实例
const app = createApp(App)

// 配置 store
setupStore(app)

// 配置路由
setupRouter(app)

// 等待路由准备就绪后挂载
router.isReady().then(() => {
  app.mount('#app')
})

