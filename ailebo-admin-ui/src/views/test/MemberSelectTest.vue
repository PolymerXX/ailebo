<template>
  <div class="p-4">
    <h2 class="text-lg font-bold mb-4">会员选择器测试</h2>
    
    <div class="mb-4">
      <h3 class="text-md font-semibold mb-2">表单测试</h3>
      <el-form :model="testForm" label-width="100px">
        <el-form-item label="选择的会员">
          <MemberSelect v-model="testForm.memberId" />
        </el-form-item>
        <el-form-item label="会员ID">
          <el-input :model-value="testForm.memberId" readonly />
        </el-form-item>
      </el-form>
    </div>
    
    <div class="mb-4">
      <h3 class="text-md font-semibold mb-2">搜索测试</h3>
      <el-form :model="searchForm" label-width="100px">
        <el-form-item label="搜索会员">
          <MemberSelect v-model="searchForm.memberId" />
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive } from 'vue'
import MemberSelect from '@/views/member/user/components/MemberSelect.vue'

// 测试表单数据
const testForm = reactive({
  memberId: undefined as number | undefined
})

// 搜索表单数据
const searchForm = reactive({
  memberId: undefined as number | undefined
})
</script>