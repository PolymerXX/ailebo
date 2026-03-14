<template>
  <div class="learning-container">
    <div class="page-header">
      <h1 class="page-title">学习中心</h1>
    </div>
    
    <el-card v-loading="loading" class="content-card">
      <div v-if="tutorialContent" class="tutorial-content" v-html="tutorialContent"></div>
      <el-empty v-else description="暂无教程内容" />
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getTutorial } from '@/api/agent'

const loading = ref(false)
const tutorialContent = ref('')

// 获取教程内容
const fetchTutorial = async () => {
  loading.value = true
  try {
    const res = await getTutorial()
    if (res && res.data) {
      tutorialContent.value = res.data.content || ''
    }
  } catch (error) {
    console.error('获取教程内容失败:', error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchTutorial()
})
</script>

<style scoped lang="scss">
.learning-container {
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

.content-card {
  :deep(.el-card__body) {
    padding: 32px;
  }
}

.tutorial-content {
  line-height: 1.8;
  color: #333;
  
  // 为 HTML 内容添加样式
  :deep(h1) {
    font-size: 28px;
    font-weight: 600;
    margin: 20px 0 16px;
    color: #333;
  }
  
  :deep(h2) {
    font-size: 24px;
    font-weight: 600;
    margin: 18px 0 14px;
    color: #333;
  }
  
  :deep(h3) {
    font-size: 20px;
    font-weight: 600;
    margin: 16px 0 12px;
    color: #333;
  }
  
  :deep(p) {
    margin: 12px 0;
    color: #666;
  }
  
  :deep(ul), :deep(ol) {
    margin: 12px 0;
    padding-left: 24px;
    color: #666;
  }
  
  :deep(li) {
    margin: 8px 0;
  }
  
  :deep(a) {
    color: #e91e63;
    text-decoration: none;
    
    &:hover {
      text-decoration: underline;
    }
  }
  
  :deep(img) {
    max-width: 100%;
    height: auto;
    margin: 16px 0;
    border-radius: 8px;
  }
  
  :deep(code) {
    padding: 2px 6px;
    background: #f5f7fa;
    border-radius: 4px;
    font-family: 'Courier New', monospace;
    font-size: 14px;
  }
  
  :deep(pre) {
    padding: 16px;
    background: #f5f7fa;
    border-radius: 8px;
    overflow-x: auto;
    margin: 16px 0;
    
    code {
      padding: 0;
      background: transparent;
    }
  }
  
  :deep(blockquote) {
    margin: 16px 0;
    padding: 12px 20px;
    background: #f5f7fa;
    border-left: 4px solid #e91e63;
    color: #666;
  }
  
  :deep(table) {
    width: 100%;
    margin: 16px 0;
    border-collapse: collapse;
    
    th, td {
      padding: 12px;
      border: 1px solid #e5e7eb;
      text-align: left;
    }
    
    th {
      background: #f5f7fa;
      font-weight: 600;
      color: #333;
    }
  }
  
  :deep(hr) {
    margin: 24px 0;
    border: none;
    border-top: 1px solid #e5e7eb;
  }
}
</style>

