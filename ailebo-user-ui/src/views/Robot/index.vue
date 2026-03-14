<template>
  <div class="machine-container">
    <div class="page-header">
      <h1 class="page-title">机器人管理</h1>
    </div>
    
    <el-card v-loading="loading" class="robot-card">
      <!-- 已绑定机器人 -->
      <div v-if="robotInfo" class="robot-info">
        <div class="info-section">
          <h3 class="section-title">机器人信息</h3>
          <el-descriptions :column="2" border>
            <el-descriptions-item label="机器人ID">
              {{ robotInfo.deviceId }}
            </el-descriptions-item>
            <el-descriptions-item label="机器人名称">
              {{ robotInfo.name }}
            </el-descriptions-item>
            <!-- <el-descriptions-item label="状态">
              <el-tag :type="robotInfo.status === 'online' ? 'success' : 'info'">
                {{ robotInfo.status === 'online' ? '在线' : '离线' }}
              </el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="绑定时间">
              {{ formatTime(robotInfo.bindTime) }}
            </el-descriptions-item> -->
            <el-descriptions-item v-if="robotInfo.lastOnlineTime" label="最后在线时间" :span="2">
              {{ formatTime(robotInfo.lastOnlineTime) }}
            </el-descriptions-item>
          </el-descriptions>
        </div>
        
        <div class="action-section">
          <el-button type="danger" @click="handleUnbind" :loading="unbindLoading">
            解绑机器人
          </el-button>
        </div>
      </div>
      
      <!-- 未绑定机器人 -->
      <div v-else class="bind-form">
        <el-empty description="暂未绑定机器人">
          <template #default>
            <div class="bind-section">
              <h3 class="section-title">绑定机器人</h3>
              <el-form
                ref="formRef"
                :model="formData"
                :rules="formRules"
                label-width="180px"
                label-position="left"
                style="width: 450px; margin: 0 auto;"
              >
                <el-form-item label="机器人ID（MAC地址）" prop="deviceId">
                  <el-input
                    v-model="formData.deviceId"
                    placeholder="请输入机器人ID，如：001A2B3C4D5E"
                    clearable
                  />
                </el-form-item>
                
                <el-form-item label="机器人名称" prop="name">
                  <el-input
                    v-model="formData.name"
                    placeholder="请输入机器人名称（可选）"
                    clearable
                  />
                </el-form-item>
                
                <el-form-item >
                  <el-button type="primary" @click="handleBind" :loading="bindLoading">
                    绑定机器人
                  </el-button>
                </el-form-item>
              </el-form>
            </div>
          </template>
        </el-empty>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getRobotInfo, bindRobot, unbindRobot } from '@/api/robot'
import type { RobotInfoVO, RobotBindReqVO } from '@/api/robot/types'
import { formatDate } from '@/utils/formatTime'

const loading = ref(false)
const bindLoading = ref(false)
const unbindLoading = ref(false)
const robotInfo = ref<RobotInfoVO | null>(null)
const formRef = ref<FormInstance>()

const formData = reactive<RobotBindReqVO>({
  deviceId: '',
  name: ''
})

const formRules = reactive<FormRules>({
  deviceId: [
    { required: true, message: '请输入机器人ID', trigger: 'blur' },
    { min: 12, max: 12, message: '机器人ID长度为 12 个字符', trigger: 'blur' }
  ]
})

// 格式化时间
const formatTime = (time: string) => {
  return formatDate(new Date(time), 'YYYY/MM/DD HH:mm:ss')
}

// 获取机器人信息
const fetchRobotInfo = async () => {
  loading.value = true
  try {
    const res = await getRobotInfo()
    if (res && res.data !== undefined) {
      robotInfo.value = res.data
    }
  } catch (error) {
    console.error('获取机器人信息失败:', error)
  } finally {
    loading.value = false
  }
}

// 绑定机器人
const handleBind = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      bindLoading.value = true
      try {
        await bindRobot(formData)
        ElMessage.success('绑定成功')
        formData.deviceId = ''
        formData.name = ''
        await fetchRobotInfo()
      } catch (error) {
        console.error('绑定机器人失败:', error)
      } finally {
        bindLoading.value = false
      }
    }
  })
}

// 解绑机器人
const handleUnbind = async () => {
  try {
    await ElMessageBox.confirm('确定要解绑这个机器人吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    unbindLoading.value = true
    try {
      await unbindRobot()
      ElMessage.success('解绑成功')
      robotInfo.value = null
      await fetchRobotInfo()
    } catch (error) {
      console.error('解绑机器人失败:', error)
    } finally {
      unbindLoading.value = false
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('解绑失败:', error)
    }
  }
}

onMounted(() => {
  fetchRobotInfo()
})
</script>

<style scoped lang="scss">
.machine-container {
  padding: 32px;
  min-height: 100vh;
}

.page-header {
  margin-bottom: 24px;
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  color: #333;
  margin: 0;
}

.robot-card {
  max-width: 1200px;
  
  :deep(.el-card__body) {
    padding: 32px;
  }
}

.robot-info {
  .info-section {
    margin-bottom: 24px;
  }
  
  .section-title {
    font-size: 18px;
    font-weight: 600;
    color: #333;
    margin: 0 0 16px 0;
  }
  
  .action-section {
    display: flex;
    justify-content: center;
    padding-top: 24px;
    border-top: 1px solid #f0f0f0;
  }
}

.bind-form {
  .bind-section {
    padding: 20px;
  }
  
  .section-title {
    font-size: 18px;
    font-weight: 600;
    color: #333;
    margin: 0 0 24px 0;
    text-align: center;
  }
}
</style>

