<template>
  <div class="flex items-center gap-2">
    <!-- 只读模式 -->
    <template v-if="readonly">
      <span v-if="selectedMember" class="flex items-center gap-1">
        <img :src="selectedMember.avatar" class="w-4 h-4 rounded-full inline-block" />
        {{ selectedMember.name || selectedMember.nickname }}
      </span>
      <span v-else>-</span>
    </template>
    
    <!-- 编辑模式 -->
    <template v-else>
      <el-input
        v-if="!selectedMember"
        v-model="searchInput"
        placeholder="请输入会员名或ID"
        clearable
        @clear="clearSelection"
        @keyup.enter="handleSearch"
        class="!w-240px"
      >
        <template #append>
          <el-button @click="handleSearch">
            <Icon icon="ep:search" />
          </el-button>
        </template>
      </el-input>
      
      <el-tag v-else closable @close="clearSelection" type="info">
        <img :src="selectedMember.avatar" class="w-4 h-4 rounded-full inline-block mr-1" />
        {{ selectedMember.name || selectedMember.nickname }} (ID: {{ selectedMember.id }})
      </el-tag>
    </template>

    <!-- 会员选择弹窗 -->
    <el-dialog
      v-if="!readonly"
      v-model="dialogVisible"
      title="选择会员"
      width="800px"
      @close="handleDialogClose"
    >
      <el-form :inline="true" :model="queryParams" class="mb-4">
        <el-form-item label="会员名">
          <el-input
            v-model="queryParams.name"
            placeholder="请输入会员名"
            clearable
            @keyup.enter="getMemberList"
            class="!w-240px"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="getMemberList">
            <Icon icon="ep:search" class="mr-5px" /> 搜索
          </el-button>
          <el-button @click="resetQuery">
            <Icon icon="ep:refresh" class="mr-5px" /> 重置
          </el-button>
        </el-form-item>
      </el-form>

      <el-table
        v-loading="loading"
        :data="memberList"
        :stripe="true"
        highlight-current-row
        @current-change="handleCurrentChange"
      >
        <el-table-column type="index" width="50" />
        <el-table-column align="center" label="用户编号" prop="id" width="100" />
        <el-table-column align="center" label="会员名" prop="name" />
        <el-table-column align="center" label="分组" prop="groupName" width="100" />
        <el-table-column align="center" label="状态" prop="status" width="80">
          <template #default="scope">
            <dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="scope.row.status" />
          </template>
        </el-table-column>
        <el-table-column align="center" label="注册时间" prop="createTime" width="180">
          <template #default="scope">
            {{ dateFormatter(scope.row.createTime) }}
          </template>
        </el-table-column>
      </el-table>

      <Pagination
        :total="total"
        v-model:page="queryParams.pageNo"
        v-model:limit="queryParams.pageSize"
        @pagination="getMemberList"
      />

      <template #footer>
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" :disabled="!currentRow" @click="confirmSelection">
          确 定
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, watch } from 'vue'
import { dateFormatter } from '@/utils/formatTime'
import * as UserApi from '@/api/member/user'
import { DICT_TYPE } from '@/utils/dict'
import { useMessage } from '@/hooks/web/useMessage'

/** 会员选择器组件 */
defineOptions({ name: 'MemberSelect' })

const props = defineProps({
  /** 选中的会员ID */
  modelValue: {
    type: Number,
    default: undefined
  },
  /** 是否只读模式 */
  readonly: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['update:modelValue'])

const message = useMessage() // 消息弹窗

// 搜索输入框
const searchInput = ref('')
// 选中的会员信息
const selectedMember = ref<UserApi.UserVO | null>(null)
// 弹窗显示状态
const dialogVisible = ref(false)
// 加载状态
const loading = ref(false)
// 会员列表
const memberList = ref<UserApi.UserVO[]>([])
// 总数
const total = ref(0)
// 当前选中的行
const currentRow = ref<UserApi.UserVO | null>(null)

// 查询参数
const queryParams = ref({
  pageNo: 1,
  pageSize: 10,
  name: ''
})

// 获取会员列表
const getMemberList = async () => {
  loading.value = true
  try {
    const data = await UserApi.getUserPage(queryParams.value)
    memberList.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

// 搜索会员
const handleSearch = () => {
  if (!searchInput.value.trim()) {
    return
  }
  
  // 如果是数字，尝试作为ID查询
  if (/^\d+$/.test(searchInput.value.trim())) {
    getMemberById(parseInt(searchInput.value.trim()))
  } else {
    // 作为会员名搜索
    queryParams.value.name = searchInput.value.trim()
    queryParams.value.pageNo = 1
    dialogVisible.value = true
    getMemberList()
  }
}

// 根据ID获取会员信息
const getMemberById = async (id: number) => {
  try {
    const user = await UserApi.getUser(id)
    if (user) {
      selectedMember.value = user
      emit('update:modelValue', user.id)
    } else {
      // 如果没有找到，打开弹窗
      queryParams.value.name = ''
      queryParams.value.pageNo = 1
      dialogVisible.value = true
      getMemberList()
    }
  } catch (error) {
    // 如果ID不存在，打开弹窗
    queryParams.value.name = ''
    queryParams.value.pageNo = 1
    dialogVisible.value = true
    getMemberList()
  }
}

// 重置查询
const resetQuery = () => {
  queryParams.value = {
    pageNo: 1,
    pageSize: 10,
    name: ''
  }
  getMemberList()
}

// 行选中事件
const handleCurrentChange = (row: UserApi.UserVO | null) => {
  currentRow.value = row
}

// 确认选择
const confirmSelection = () => {
  if (currentRow.value) {
    selectedMember.value = currentRow.value
    emit('update:modelValue', currentRow.value.id)
    dialogVisible.value = false
    searchInput.value = ''
  }
}

// 清除选择
const clearSelection = () => {
  selectedMember.value = null
  currentRow.value = null
  emit('update:modelValue', undefined)
  searchInput.value = ''
}

// 弹窗关闭事件
const handleDialogClose = () => {
  currentRow.value = null
  searchInput.value = ''
}

// 监听modelValue变化，初始化选中状态
const initSelectedMember = async () => {
  if (props.modelValue) {
    await getMemberById(props.modelValue)
  }
}

// 初始化
onMounted(() => {
  initSelectedMember()
})

// 监听modelValue变化，当会员ID变化时重新加载会员信息
watch(
  () => props.modelValue,
  (newValue) => {
    if (newValue) {
      getMemberById(newValue)
    } else {
      selectedMember.value = null
    }
  },
  { immediate: false }
)
</script>