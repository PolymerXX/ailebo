<template>
  <div class="sidebar">
    <div class="sidebar-header">
      <h2>爱乐博智能体管理平台</h2>
    </div>
    
    <div class="sidebar-content">
      <!-- 添加智能体按钮 -->
      <el-button 
        class="add-robot-btn" 
        type="primary" 
        @click="handleAddRobot"
      >
        +添加智能体
      </el-button>
      
      <!-- 个人空间 -->
      <div class="menu-section">
        <div class="section-title">个人空间</div>
        <el-menu
          :default-active="activeMenu"
          class="sidebar-menu"
          @select="handleMenuSelect"
        >
          <el-menu-item index="/agents">
            <el-icon><Box /></el-icon>
            <span>我的智能体</span>
          </el-menu-item>
          <el-menu-item index="/robot">
            <el-icon><Setting /></el-icon>
            <span>机器人管理</span>
          </el-menu-item>
        </el-menu>
      </div>
      
      <!-- 服务空间 -->
      <div class="menu-section">
        <div class="section-title">服务空间</div>
        <el-menu
          :default-active="activeMenu"
          class="sidebar-menu"
          @select="handleMenuSelect"
        >
          <el-menu-item index="/learning">
            <el-icon><Reading /></el-icon>
            <span>学习中心</span>
          </el-menu-item>
          <el-menu-item index="/message">
            <el-icon><ChatDotRound /></el-icon>
            <span>消息中心</span>
            <el-badge v-if="unreadCount > 0" :value="unreadCount" class="message-badge" />
          </el-menu-item>
        </el-menu>
      </div>
    </div>
    
    <!-- 用户信息 -->
    <div class="sidebar-footer">
      <div class="user-info">
        <el-avatar :size="40" :src="userStore.getUser.avatar">
          {{ userStore.getUser.nickname?.[0] }}
        </el-avatar>
        <span class="username">{{ userStore.getUser.nickname }}</span>
      </div>
      <el-button 
        class="logout-btn" 
        type="danger" 
        @click="handleLogout"
      >
        退出登录
      </el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Box, Setting, Reading, ChatDotRound } from '@element-plus/icons-vue'
import { useUserStore } from '@/store/modules/user'
import { logout } from '@/api/auth'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const unreadCount = ref(0) // 未读消息数

const activeMenu = computed(() => route.path)

const handleMenuSelect = (index: string) => {
  router.push(index)
}

const handleAddRobot = () => {
  router.push('/agents/create')
}

// 退出登录
const handleLogout = async () => {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    // 尝试调用退出登录API，但不阻止退出流程
    try {
      await logout()
    } catch (error) {
      console.error('退出登录API调用失败:', error)
      // 即使API失败也继续执行退出流程
    }
    
    // 无论API是否成功，都执行本地退出操作
    await userStore.logout()
    ElMessage.success('已退出登录')
    router.push('/login')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('退出登录失败:', error)
      // 如果不是用户取消，也要强制退出
      try {
        await userStore.logout()
        router.push('/login')
      } catch (logoutError) {
        console.error('强制退出登录失败:', logoutError)
        // 最后的保障：直接跳转到登录页
        window.location.href = '/login'
      }
    }
  }
}
</script>

<style scoped lang="scss">
.sidebar {
  width: 240px;
  height: 100vh;
  background: #fff;
  display: flex;
  flex-direction: column;
  border-right: 1px solid #e5e7eb;
}

.sidebar-header {
  padding: 20px;
  border-bottom: 1px solid #e5e7eb;
  
  h2 {
    margin: 0;
    font-size: 18px;
    font-weight: 600;
    color: #e91e63;
  }
}

.sidebar-content {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
}

.add-robot-btn {
  width: 100%;
  margin-bottom: 24px;
  background: #e91e63;
  border: none;
  font-weight: 500;
  
  &:hover {
    background: #c2185b;
  }
}

.menu-section {
  margin-bottom: 24px;
}

.section-title {
  font-size: 12px;
  color: #999;
  margin-bottom: 12px;
  padding-left: 8px;
}

.sidebar-menu {
  border: none;
  background: transparent;
  
  :deep(.el-menu-item) {
    height: 44px;
    line-height: 44px;
    margin-bottom: 4px;
    border-radius: 8px;
    
    &:hover {
      background: #f5f7fa;
    }
    
    &.is-active {
      background: #f0f0f0;
      color: #e91e63;
    }
  }
}

.message-badge {
  position: absolute;
  right: 16px;
  top: 50%;
  transform: translateY(-50%);
}

.sidebar-footer {
  padding: 16px 20px;
  border-top: 1px solid #e5e7eb;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px;
  border-radius: 8px;
  margin-bottom: 12px;
  
  .username {
    font-size: 14px;
    color: #333;
    font-weight: 500;
    flex: 1;
  }
}

.logout-btn {
  width: 100%;
  border: none;
  
  &:hover {
    background: #f56c6c;
  }
}
</style>

