<template>
  <div class="update-container">
    <div class="page-header">
      <h1 class="page-title">编辑智能体</h1>
    </div>

    <el-card v-loading="pageLoading" class="form-card">
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="120px"
        label-position="left"
      >
        <el-form-item label="智能体名称" prop="name">
          <el-input
            v-model="formData.name"
            placeholder="请输入智能体名称"
            maxlength="50"
            show-word-limit
          />
        </el-form-item>

        <el-form-item label="机器人名称" prop="botName">
          <el-input
            v-model="formData.botName"
            placeholder="请输入机器人名称（只能包含字母和数字）"
            maxlength="50"
          />
        </el-form-item>

        <el-form-item label="BotID" prop="botId">
          <el-input v-model="formData.botId" placeholder="请输入BotID" />
        </el-form-item>

        <el-form-item label="应用ID" prop="appId">
          <el-input v-model="formData.appId" placeholder="请输入应用ID" />
        </el-form-item>

        <el-form-item label="Public Key" prop="publicKey">
          <el-input
            v-model="formData.publicKey"
            type="textarea"
            placeholder="请输入Public Key"
            :rows="3"
          />
        </el-form-item>

        <el-form-item label="Private Key" prop="privateKey">
          <el-input
            v-model="formData.privateKey"
            type="textarea"
            placeholder="请输入Private Key"
            :rows="3"
          />
          <div class="pem-upload-container">
            <el-upload
              ref="privateKeyUploadRef"
              :auto-upload="false"
              :show-file-list="false"
              accept=".pem"
              :on-change="handlePrivateKeyFileChange"
            >
              <el-button type="primary" plain size="small">导入PEM文件</el-button>
            </el-upload>
            <span class="upload-tip">支持.pem格式文件</span>
          </div>
        </el-form-item>

        <el-form-item label="声音ID" prop="voiceId">
          <el-input v-model="formData.voiceId" placeholder="请输入声音ID" />
        </el-form-item>

        <el-form-item label="内容类型" prop="contentType">
          <el-select
            v-model="formData.contentType"
            placeholder="请选择内容类型"
            clearable
            style="width: 100%"
          >
            <el-option label="文本" value="text" />
            <el-option label="图片" value="image" />
          </el-select>
        </el-form-item>
        
        <el-form-item label="内容" prop="content">
          <el-input
            v-model="formData.content"
            type="textarea"
            placeholder="请输入内容（可选）"
            :rows="5"
            maxlength="2000"
            show-word-limit
          />
        </el-form-item>

       


        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="formData.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="formData.remark"
            type="textarea"
            placeholder="请输入备注（可选）"
            :rows="3"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="loading">
            保存修改
          </el-button>
          <el-button @click="handleCancel"> 取消 </el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import { ElMessage, type FormInstance, type FormRules, type UploadFile } from "element-plus";
import { getAgent, updateAgent } from "@/api/agent";
import type { AgentUpdateReqVO } from "@/api/agent/types";

const router = useRouter();
const route = useRoute();
const formRef = ref<FormInstance>();
const privateKeyUploadRef = ref();
const loading = ref(false);
const pageLoading = ref(false);

const formData = reactive<AgentUpdateReqVO>({
  id: 0,
  name: "",
  botName: "",
  botId: "",
  appId: "",
  publicKey: "",
  privateKey: "",
  voiceId: "",
  status: 1,
  content: "",
  contentType: "",
  remark: "",
});

const formRules = reactive<FormRules>({
  name: [{ required: true, message: "请输入智能体名称", trigger: "blur" }],
  botName: [
    { required: true, message: "请输入机器人名称", trigger: "blur" },
    {
      pattern: /^[a-zA-Z0-9]+$/,
      message: "机器人名称只能包含字母和数字",
      trigger: "blur",
    },
  ],
  botId: [{ required: true, message: "请输入BotID", trigger: "blur" }],
  appId: [{ required: true, message: "请输入应用ID", trigger: "blur" }],
  publicKey: [{ required: true, message: "请输入Public Key", trigger: "blur" }],
  privateKey: [
    { required: true, message: "请输入Private Key", trigger: "blur" },
  ],
  voiceId: [{ required: true, message: "请输入声音ID", trigger: "blur" }],
  status: [{ required: true, message: "请选择状态", trigger: "change" }],
});

// 处理私钥PEM文件上传
const handlePrivateKeyFileChange = (file: UploadFile) => {
  if (!file.raw) {
    ElMessage.error("文件读取失败");
    return;
  }
  
  // 检查文件类型
  if (!file.name.endsWith('.pem')) {
    ElMessage.error("请上传.pem格式的文件");
    return;
  }
  
  // 读取文件内容
  const reader = new FileReader();
  reader.onload = (e) => {
    try {
      const content = e.target?.result as string;
      if (content) {
        formData.privateKey = content;
        ElMessage.success("PEM文件内容已导入");
      } else {
        ElMessage.error("文件内容为空");
      }
    } catch (error) {
      console.error("读取PEM文件失败:", error);
      ElMessage.error("读取PEM文件失败");
    }
  };
  
  reader.onerror = () => {
    ElMessage.error("文件读取失败");
  };
  
  reader.readAsText(file.raw);
  
  // 清空上传组件的文件列表
  if (privateKeyUploadRef.value) {
    privateKeyUploadRef.value.clearFiles();
  }
};

// 获取智能体详情
const getAgentDetail = async () => {
  const id = Number(route.params.id);
  if (!id) {
    ElMessage.error("参数错误");
    router.back();
    return;
  }

  pageLoading.value = true;
  try {
    const res = await getAgent(id);
    if (res && res.data) {
      const data = res.data as any;
      formData.id = data.id;
      formData.name = data.name;
      formData.botName = data.botName || "";
      formData.botId = data.botId || "";
      formData.appId = data.appId || "";
      formData.publicKey = data.publicKey || "";
      formData.privateKey = data.privateKey || "";
      formData.voiceId = data.voiceId || "";
      formData.status = data.status ?? 1;
      formData.content = data.content || "";
      formData.contentType = data.contentType || "";
      formData.remark = data.remark || "";
    }
  } catch (error) {
    console.error("获取智能体详情失败:", error);
    ElMessage.error("获取智能体详情失败");
    router.back();
  } finally {
    pageLoading.value = false;
  }
};

// 提交表单
const handleSubmit = async () => {
  if (!formRef.value) return;

  await formRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true;
      try {
        await updateAgent(formData);
        ElMessage.success("修改成功");
        router.push("/agents");
      } catch (error) {
        console.error("修改智能体失败:", error);
      } finally {
        loading.value = false;
      }
    }
  });
};

// 取消
const handleCancel = () => {
  router.back();
};

onMounted(() => {
  getAgentDetail();
});
</script>

<style scoped lang="scss">
.update-container {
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

.form-card {
  max-width: 800px;

  :deep(.el-card__body) {
    padding: 32px;
  }
}

.pem-upload-container {
  margin-top: 8px;
  display: flex;
  align-items: center;
  gap: 12px;
  
  .upload-tip {
    font-size: 12px;
    color: #909399;
  }
}
</style>
