<template>
  <div class="home-container">
    <div class="home-header">
      <h1>欢迎使用爱乐博用户端</h1>
      <div class="user-info">
        <span>{{ userStore.getUser.nickname }}</span>
        <!-- <el-button type="danger" @click="handleLogout">退出登录</el-button> -->
      </div>
    </div>
    
    <!-- <div class="home-content">
      <el-card class="welcome-card">
        <template #header>
          <div class="card-header">
            <span>系统信息</span>
          </div>
        </template>
        <p>您已成功登录爱乐博用户端系统！</p>
      </el-card>
    </div> -->
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/modules/user'
import { logout } from '@/api/auth'

const router = useRouter()
const userStore = useUserStore()

const handleLogout = async () => {
  try {
    // 尝试调用退出登录API，但不阻止退出流程
    try {
      await logout()
    } catch (error) {
      console.error('退出登录API调用失败:', error)
      // 即使API失败也继续执行退出流程
    }
    
    // 无论API是否成功，都执行本地退出操作
    await userStore.logout()
    ElMessage.success('退出登录成功')
    router.push('/login')
  } catch (error) {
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
</script>

<style scoped lang="scss">
.home-container {
  min-height: 100vh;
  background: #f5f7fa;
  padding: 20px;
}

.home-header {
  background: #ffffff;
  padding: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;

  h1 {
    margin: 0;
    font-size: 24px;
    color: #333;
  }

  .user-info {
    display: flex;
    align-items: center;
    gap: 16px;

    span {
      color: #666;
      font-size: 14px;
    }
  }
}

.home-content {
  .welcome-card {
    .card-header {
      font-weight: 600;
      font-size: 16px;
    }

    p {
      margin: 10px 0;
      line-height: 1.8;
      color: #666;
    }
  }
}
</style>

