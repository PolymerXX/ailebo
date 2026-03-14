<template>
  <ContentWrap>
    <div class="app-container">
      <el-card shadow="hover" class="box-card">
        <template #header>
          <div class="card-header">
            <span>教程文章编辑</span>
            <el-button type="primary" @click="handleSave" :loading="saveLoading">
              保存
            </el-button>
          </div>
        </template>
        
        <div v-loading="loading" class="editor-container">
          <Editor
            v-model="content"
            :editorId="editorId"
            height="600px"
            @change="handleChange"
          />
        </div>
      </el-card>
    </div>
  </ContentWrap>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { ContentWrap } from '@/components/ContentWrap'
import { Editor } from '@/components/Editor'
import { getConfigKey, updateConfig, getConfigPage, createConfig, type ConfigVO } from '@/api/infra/config'

defineOptions({ name: 'Tutorial' })

const editorId = 'tutorial-editor'
const content = ref('')
const loading = ref(false)
const saveLoading = ref(false)
const configData = ref<ConfigVO>()

// 获取配置数据
const fetchConfig = async () => {
  loading.value = true
  try {
    // 先获取配置值
    const res = await getConfigKey('article.ailebo.tutorial')
    content.value = res || ''
    
    // 尝试获取完整的配置对象
    try {
      // 通过分页查询获取配置列表
      const pageRes = await getConfigPage({ 
        pageNo: 1, 
        pageSize: 100, 
        key: 'article.ailebo.tutorial' 
      })
      
      // 查找匹配的配置项
      if (pageRes && pageRes.list && pageRes.list.length > 0) {
        const foundConfig = pageRes.list.find((item: any) => item.key === 'article.ailebo.tutorial')
        if (foundConfig) {
          configData.value = foundConfig
          return
        }
      }
    } catch (pageError) {
      console.warn('获取配置详情失败，使用默认配置:', pageError)
    }
    
    // 如果没有找到配置，创建一个默认的配置对象
    configData.value = {
      id: undefined,
      category: 'article', // 设置 category 为 article
      name: '教程文章', // 设置一个默认名称
      key: 'article.ailebo.tutorial',
      value: res || '',
      type: 0,
      visible: true,
      remark: 'Ailebo 教程文章配置',
      createTime: new Date()
    }
  } catch (error) {
    console.error('获取配置失败:', error)
    ElMessage.error('获取配置失败')
  } finally {
    loading.value = false
  }
}

// 处理内容变化
const handleChange = (editor: any) => {
  content.value = editor.getHtml()
}

// 保存配置
const handleSave = async () => {
  if (!configData.value) {
    ElMessage.error('配置数据未初始化')
    return
  }
  
  saveLoading.value = true
  try {
    // 更新配置值
    const updatedConfig = { ...configData.value, value: content.value }
    
    // 根据是否有 ID 决定是创建还是更新
    if (updatedConfig.id) {
      // 有 ID，更新现有配置
      await updateConfig(updatedConfig)
      ElMessage.success('更新成功')
    } else {
      // 没有 ID，创建新配置
      await createConfig(updatedConfig)
      ElMessage.success('创建成功')
      
      // 创建成功后，重新获取配置以获取 ID
      await fetchConfig()
    }
  } catch (error) {
    console.error('保存失败:', error)
    ElMessage.error('保存失败')
  } finally {
    saveLoading.value = false
  }
}

// 初始化
onMounted(() => {
  fetchConfig()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.editor-container {
  min-height: 600px;
}
</style>