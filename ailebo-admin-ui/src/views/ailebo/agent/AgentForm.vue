<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-form-item label="会员" prop="memberId">
        <MemberSelect v-model="formData.memberId" />
      </el-form-item>
      <el-form-item label="名称" prop="name">
        <el-input v-model="formData.name" placeholder="请输入名称" />
      </el-form-item>
      <el-form-item  label="机器人名称" prop="botName">
        <el-input v-model="formData.botName" placeholder="请输入机器人名称，只能由字母和数字组成" />
      </el-form-item>

      <!-- 头像字段：可选且隐藏 -->
      <el-form-item v-if="false" label="头像" prop="avatar">
        <el-input v-model="formData.avatar" placeholder="请输入头像" />
      </el-form-item>
      <!-- token字段：可选且隐藏 -->
      <el-form-item v-if="false" label="token" prop="token">
        <el-input v-model="formData.token" placeholder="请输入token" />
      </el-form-item>
      <el-form-item label="声音ID" prop="voiceId">
        <el-input v-model="formData.voiceId" placeholder="请输入声音ID" />
      </el-form-item>

      <el-form-item label="bot ID" prop="botId">
        <el-input v-model="formData.botId" placeholder="请输入botID" />
      </el-form-item>
      <el-form-item label="app_id" prop="appId">
        <el-input v-model="formData.appId" placeholder="请输入app_id" />
      </el-form-item>
      <el-form-item label="public_key" prop="publicKey">
        <el-input v-model="formData.publicKey" placeholder="请输入public_key" />
      </el-form-item>
      <el-form-item label="private_key" prop="privateKey">
        <el-input v-model="formData.privateKey" placeholder="请输入private_key" />
      </el-form-item>
      <el-form-item label="内容类型" prop="contentType">
        <el-select v-model="formData.contentType" placeholder="请选择内容类型" clearable>
          <el-option label="文本" value="text" />
          <el-option label="图片" value="image" />
        </el-select>
      </el-form-item>
      <el-form-item label="内容" prop="content">
        <el-input v-model="formData.content" placeholder="请输入内容" type="textarea" :rows="3" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="1">启用</el-radio>
          <el-radio :value="0">禁用</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="formData.remark" placeholder="请输入备注" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="submitForm" type="primary" :disabled="formLoading">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script setup lang="ts">
import { AgentApi, Agent } from '@/api/ailebo/agent'
import MemberSelect from '@/views/member/user/components/MemberSelect.vue'

/** 智能体 表单 */
defineOptions({ name: 'AgentForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  memberId: undefined,
  name: undefined,
  avatar: undefined,
  token: undefined,
  voiceId: undefined,
  botName: undefined,
  botId: undefined,
  appId: undefined,
  publicKey: undefined,
  privateKey: undefined,
  tone: undefined,
  contentType: undefined,
  content: undefined,
  status: undefined,
  remark: undefined
})
const formRules = reactive({
  memberId: [{ required: true, message: '会员ID不能为空', trigger: 'blur' }],
  name: [{ required: true, message: '名称不能为空', trigger: 'blur' }],
  // 头像字段：可选，移除必填验证
  // avatar: [{ required: true, message: '头像不能为空', trigger: 'blur' }],
  // token字段：可选，移除必填验证
  // token: [{ required: true, message: 'token不能为空', trigger: 'blur' }],
  voiceId: [{ required: true, message: '声音ID不能为空', trigger: 'blur' }],
  botName: [{ required: true, message: '名称不能为空', trigger: 'blur' }],
  botId: [{ required: true, message: 'botID不能为空', trigger: 'blur' }],
  appId: [{ required: true, message: 'app_id不能为空', trigger: 'blur' }],
  publicKey: [{ required: true, message: 'public_key不能为空', trigger: 'blur' }],
  privateKey: [{ required: true, message: 'private_key不能为空', trigger: 'blur' }],
  status: [{ required: true, message: '状态 1: 启用 0: 禁用不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref

/** 打开弹窗 */
const open = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = t('action.' + type)
  formType.value = type
  resetForm()
  // 修改时，设置数据
  if (id) {
    formLoading.value = true
    try {
      formData.value = await AgentApi.getAgent(id)
    } finally {
      formLoading.value = false
    }
  }
}
defineExpose({ open }) // 提供 open 方法，用于打开弹窗

/** 提交表单 */
const emit = defineEmits(['success']) // 定义 success 事件，用于操作成功后的回调
const submitForm = async () => {
  // 校验表单
  await formRef.value.validate()
  // 提交请求
  formLoading.value = true
  try {
    const data = formData.value as unknown as Agent
    if (formType.value === 'create') {
      await AgentApi.createAgent(data)
      message.success(t('common.createSuccess'))
    } else {
      await AgentApi.updateAgent(data)
      message.success(t('common.updateSuccess'))
    }
    dialogVisible.value = false
    // 发送操作成功的事件
    emit('success')
  } finally {
    formLoading.value = false
  }
}

/** 重置表单 */
const resetForm = () => {
  formData.value = {
    id: undefined,
    memberId: undefined,
    name: undefined,
    avatar: undefined,
    token: undefined,
    voiceId: undefined,
    botName: undefined,
    botId: undefined,
    appId: undefined,
    publicKey: undefined,
    privateKey: undefined,
    tone: undefined,
    contentType: undefined,
    content: undefined,
    status: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>