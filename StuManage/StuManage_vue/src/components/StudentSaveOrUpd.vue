<script setup lang="ts">

import type {FormInstance} from "element-plus";
import {getClassSelList, getGradeSelList, getStuDataByNo, saveStuData} from "@/api";
import type {ClassSelVO, GradeSelVO, StuDataDTO, StudentVIEW} from "@/types";

const props = defineProps<{
  isVisible: boolean
  stuSave?: StudentVIEW | null    // ✅ StudentVIEW 直接放进去
}>()
// 该组件的formData，防止前端传递控制而使用stuSave.stuNo报错
const formData = ref<StuDataDTO>({
  stuNo: null,
  stuName: null,
  stuSex: undefined,
  stuAge: null,
  gradeNo: null,
  classesNo: null
})


const emit = defineEmits<{
  (e: 'update:isVisible', val: boolean): void,
  (e: 'saved'): void
}>()

const dialogVisible = computed({
  get: () => props.isVisible,
  set: (val) => emit('update:isVisible', val)
})

const GradeList = ref<GradeSelVO[]>()
const ClassList = ref<ClassSelVO[]>()

onMounted(async () => {
  await getGradeClassSel()
})
// 查询下拉列表
const getGradeClassSel = async () => {
  GradeList.value = (await getGradeSelList()).data
  ClassList.value = (await getClassSelList()).data
  console.log(ClassList.value)
  console.log(GradeList.value)

}
const handleOpen = async () => {
  if (props.stuSave) {
    // 由于传递类型与需要类型不一致，所以这里每次打开编辑都要通过学生id重新查询一次完整信息并赋值，来做后续的修改
    formData.value =  (await getStuDataByNo(props.stuSave.stuNo)).data

  } else {
    formData.value = {
      stuNo: null,
      stuName: null,
      stuSex: undefined,
      stuAge: null,
      gradeNo: null,
      classesNo: null
    }
  }
}

// 表单实例
const saveForm = ref<FormInstance>()

const handleSave = async () => {
  console.log(formData.value)
  // 修改和保存
  await saveStuData(formData.value)
  // 保存成功后关闭弹窗
  emit('update:isVisible', false)
  // 通知父组件操作成功刷新列表
  emit('saved')
}
</script>

<template>
  <el-dialog
      v-model="dialogVisible"
      :title="formData.stuNo?'修改学生信息':'新增学生信息'"
      width="500"
      align-center
      @open="handleOpen"
  >
    <el-form :model="formData" ref="saveForm" label-position="left">
      <el-form-item v-if="formData.stuNo" label="学号：">
        <el-input disabled v-model="formData.stuNo"/>
      </el-form-item>
      <el-form-item label="姓名：">
        <el-input v-model="formData.stuName" placeholder="请输入姓名"/>
      </el-form-item>
      <el-form-item label="性别：">
        <el-radio-group v-model="formData.stuSex">
          <el-radio :value="0" size="large">男</el-radio>
          <el-radio :value="1" size="large">女</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="年龄：">
        <el-input v-model="formData.stuAge" placeholder="请输入年龄"/>
      </el-form-item>
      <el-form-item label="年级：">
        <el-select
            v-model="formData.gradeNo"
            placeholder="请选择年级"
            clearable
        >
          <el-option v-for="item in GradeList" :key="item.gradeNo" :label="item.gradeName" :value="item.gradeNo"/>
        </el-select>
      </el-form-item>
      <el-form-item label="班级：">
        <el-select
            v-model="formData.classesNo"
            placeholder="请选择年级"
            clearable
        >
          <el-option v-for="item in ClassList" :key="item.classesNo" :label="item.className" :value="item.classesNo"/>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="() => emit('update:isVisible', false)">取消</el-button>
        <el-button @click="handleSave" type="primary">{{ formData.stuNo ? '保存' : '添加' }}</el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
</template>

<style scoped>

</style>