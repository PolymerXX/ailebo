<template>
  <div class="robot-list-container">
    <div class="page-header">
      <h1 class="page-title">我的智能体</h1>
      <el-button 
        type="primary" 
        class="add-btn-mobile"
        @click="handleAddRobot"
      >
        +添加智能体
      </el-button>
    </div>
    

    
    <!-- 智能体卡片列表 -->
    <div v-loading="loading" class="robot-cards">
      <div 
        v-for="agent in agentList" 
        :key="agent.id" 
        class="robot-card"
      >
        <div class="card-header">
          <div class="robot-info">
            <el-avatar :size="56" :src="agent.avatar" class="robot-avatar">
              {{ agent.name[0] }}
            </el-avatar>
            <div class="robot-detail">
              <h3 class="robot-name">{{ agent.name }}</h3>
              <p class="robot-desc">{{ agent.description }}</p>
            </div>
          </div>
          <div class="card-status">
            <el-tag 
              v-if="agent.status === 0"
              type="info"
            >
              已停用
            </el-tag>
            <el-tag 
              v-if="agent.status === 1"
              type="success"
            >
              使用中
            </el-tag>

           
          </div>
        </div>
        
        <div class="card-footer">
          <span class="update-time">
            
          </span>
          <div class="action-buttons">
            <el-button 
            link 
              v-if="agent.status === 1"
              type="danger"
              
              @click="handleToggleStatus(agent.id, agent.status)"
            >
              停用
            </el-button>
            <el-button 
            link 
              v-if="agent.status === 0"
              type="primary"
              
              @click="handleToggleStatus(agent.id, agent.status)"
            >
              启用
            </el-button>

            <el-button 
              link 
              type="primary"
              @click="handleUpdate(agent.id)"
            >
              编辑
            </el-button>
            <el-button 
              link 
              type="primary"
              @click="handleDuplicate(agent.id)"
            >
              复制
            </el-button>
            <el-button 
              link 
              type="danger"
              @click="handleDelete(agent.id)"
            >
              删除
            </el-button>
          </div>
        </div>
      </div>
      
      <!-- 空状态 -->
      <el-empty 
        v-if="!loading && agentList.length === 0" 
        description="暂无智能体"
        class="empty-state"
      >
        <el-button type="primary" @click="handleAddRobot">
          +添加智能体
        </el-button>
      </el-empty>
    </div>
    
    <!-- 分页 -->
    <div v-if="total > 0" class="pagination">
      <el-pagination
        v-model:current-page="agentQueryParams.pageNo"
        v-model:page-size="agentQueryParams.pageSize"
        :total="total"
        :page-sizes="[10, 20, 50]"
        layout="prev, pager, next"
        @current-change="handlePageChange"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getAgentPage, deleteAgent, enableAgent, duplicateAgent } from '@/api/agent'
import type { AgentVO, AgentPageReqVO } from '@/api/agent/types'

const router = useRouter()

const loading = ref(false)
const agentList = ref<AgentVO[]>([])
const total = ref(0)
const activeTab = ref('all')

const agentQueryParams = reactive<AgentPageReqVO>({
  pageNo: 1,
  pageSize: 10
})

// 获取智能体列表
const getAgentList = async () => {
  loading.value = true
  try {
    const res = await getAgentPage(agentQueryParams)
    if (res && res.data) {
      agentList.value = res.data.list
      total.value = res.data.total
    }
  } catch (error) {
    console.error('获取智能体列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 标签切换
const handleTabChange = (value: string) => {
  agentQueryParams.pageNo = 1
  if (value === 'all') {
    delete agentQueryParams.status
  } else {
    agentQueryParams.status = value as any
  }
  getAgentList()
}

// 分页改变
const handlePageChange = () => {
  getAgentList()
}

// 添加智能体
const handleAddRobot = () => {
  router.push('/agents/create')
}

// 更新智能体
const handleUpdate = (id: number) => {
  router.push(`/agents/update/${id}`)
}

// 删除智能体
const handleDelete = async (id: number) => {
  try {
    await ElMessageBox.confirm('确定要删除这个智能体吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await deleteAgent(id)
    ElMessage.success('删除成功')
    getAgentList()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

// 切换智能体状态（启用/停用）
const handleToggleStatus = async (id: number, currentStatus: number) => {
  try {
    const action = currentStatus === 1 ? '停用' : '启用'
    await ElMessageBox.confirm(`确定要${action}这个智能体吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    // currentStatus === 1 表示当前使用中，需要停用（enable = false）
    // currentStatus === 0 表示当前已停用，需要启用（enable = true）
    await enableAgent({
      id,
      enable: currentStatus === 0
    })
    ElMessage.success(`${action}成功`)
    getAgentList()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('操作失败:', error)
    }
  }
}

// 复制智能体
const handleDuplicate = async (id: number) => {
  try {
    await ElMessageBox.confirm('确定要复制这个智能体吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'info'
    })
    
    await duplicateAgent(id)
    ElMessage.success('复制成功')
    getAgentList()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('复制失败:', error)
    }
  }
}

onMounted(() => {
  getAgentList()
})
</script>

<style scoped lang="scss">
.robot-list-container {
  padding: 32px;
  min-height: 100vh;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  color: #333;
  margin: 0;
}

.add-btn-mobile {
  display: none;
  
  @media (max-width: 768px) {
    display: inline-flex;
  }
}

.filter-tabs {
  margin-bottom: 24px;
  
  :deep(.el-radio-button__inner) {
    border-radius: 20px;
    margin-right: 8px;
  }
}

.robot-cards {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(450px, 1fr));
  gap: 20px;
  margin-bottom: 32px;
  
  @media (max-width: 768px) {
    grid-template-columns: 1fr;
  }
}

.robot-card {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  transition: all 0.3s;
  
  &:hover {
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.12);
    transform: translateY(-2px);
  }
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 16px;
}

.robot-info {
  display: flex;
  gap: 16px;
  flex: 1;
}

.card-status {
  flex-shrink: 0;
}

.robot-avatar {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  font-weight: 600;
  flex-shrink: 0;
}

.robot-detail {
  flex: 1;
  min-width: 0;
}

.robot-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin: 0 0 8px 0;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.robot-desc {
  font-size: 14px;
  color: #999;
  margin: 0;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 16px;
  border-top: 1px solid #f0f0f0;
}

.update-time {
  font-size: 13px;
  color: #999;
}

.action-buttons {
  display: flex;
  gap: 4px;
  
  .el-button {
    padding: 4px 8px;
  }
}

.pagination {
  display: flex;
  justify-content: center;
  padding: 20px 0;
  
  :deep(.el-pagination) {
    .btn-prev,
    .btn-next,
    .el-pager li {
      background: #fff;
      border-radius: 6px;
      
      &:hover {
        color: #e91e63;
      }
      
      &.is-active {
        background: #e91e63;
        color: #fff;
      }
    }
  }
}

.empty-state {
  grid-column: 1 / -1;
  padding: 60px 0;
}
</style>

