import type { App } from 'vue'
import { createRouter, createWebHistory, type RouteRecordRaw } from 'vue-router'
import { getAccessToken } from '@/utils/auth'

// 路由配置
const routes: RouteRecordRaw[] = [
  {
    path: '/',
    redirect: '/agents'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login/index.vue'),
    meta: {
      title: '登录'
    }
  },
  {
    path: '/',
    component: () => import('@/layout/index.vue'),
    meta: {
      requiresAuth: true
    },
    children: [
      {
        path: 'home',
        name: 'Home',
        component: () => import('@/views/Home/index.vue'),
        meta: {
          title: '首页'
        }
      },
      {
        path: 'agents',
        name: 'AgentList',
        component: () => import('@/views/Agent/List.vue'),
        meta: {
          title: '我的智能体'
        }
      },
      {
        path: 'agents/create',
        name: 'AgentCreate',
        component: () => import('@/views/Agent/Create.vue'),
        meta: {
          title: '创建智能体'
        }
      },
      {
        path: 'agents/update/:id',
        name: 'AgentUpdate',
        component: () => import('@/views/Agent/Update.vue'),
        meta: {
          title: '编辑智能体'
        }
      },
      {
        path: 'agents/config/:id',
        name: 'AgentConfig',
        component: () => import('@/views/Agent/Config.vue'),
        meta: {
          title: '配置智能体'
        }
      },
      {
        path: 'robot',
        name: 'RobotManage',
        component: () => import('@/views/Robot/index.vue'),
        meta: {
          title: '机器人管理'
        }
      },
      {
        path: 'learning',
        name: 'Learning',
        component: () => import('@/views/Learning/index.vue'),
        meta: {
          title: '学习中心'
        }
      },
      {
        path: 'message',
        name: 'Message',
        component: () => import('@/views/Message/index.vue'),
        meta: {
          title: '消息中心'
        }
      }
    ]
  }
]

// 创建路由实例
const router = createRouter({
  history: createWebHistory(import.meta.env.VITE_BASE_PATH),
  routes,
  scrollBehavior: () => ({ left: 0, top: 0 })
})

// 路由守卫
router.beforeEach((to, _from, next) => {
  const token = getAccessToken()
  
  // 检查当前路由或其父路由是否需要认证
  const requiresAuth = to.matched.some(record => record.meta.requiresAuth)
  
  if (requiresAuth && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/agents')
  } else {
    next()
  }
})

export const setupRouter = (app: App<Element>) => {
  app.use(router)
}

export default router

