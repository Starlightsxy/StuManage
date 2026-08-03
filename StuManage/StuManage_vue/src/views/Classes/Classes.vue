<script setup lang="ts">
import type {ClassesVO} from "@/types";
import {getClasses} from "@/api";

onMounted(() => {
  handleGetClasses()
})
// el-card的加载
const loading = ref(false)
// 所有教师数据
const classes = ref<ClassesVO[]>([])
// 处理获取教师信息
const handleGetClasses = async () => {
  loading.value = true
  try {
    classes.value = (await getClasses()).data
  } catch (e) {
    console.log(e)
  } finally {
    loading.value = false;
  }
}

// 处理删除
const handleTeacherDel = (row: ClassesVO) => {
  console.log(row)
}
// 处理保存
const handleTeacherSave = (row: ClassesVO) => {
  console.log(row)
}
</script>

<template>
  <div class="teacher">
    <el-card v-loading="loading">
      <template #header>
        <div class="card-header">
          <div>
            班级信息
          </div>
          <div>
            &nbsp;
          </div>
        </div>
      </template>

<!--      :default-sort 排序 prop指定排序列，order指定排序方式-->
      <el-table row-key="gradeNo" :default-sort="{ prop: 'gradeNo', order: 'ascending' }" :data="classes">
        <el-table-column prop="classesNo" label="班级编号"/>
        <el-table-column prop="className" label="班级名称"/>
        <el-table-column prop="gradeName" label="年级名称" min-width="120"/>
        <el-table-column prop="headTeacherName" label="教师名称" min-width="120"/>
        <el-table-column fixed="right" label="操作" min-width="120">
          <template #default="scope">
            <el-button link type="primary" size="small" @click="handleTeacherDel(scope.row  as ClassesVO)">删除
            </el-button>
            <el-button link type="primary" size="small" @click="handleTeacherSave(scope.row as ClassesVO)">编辑
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <div class="card-footer">
          <div>
<!--            <el-button>&nbsp;</el-button>-->
            &nbsp;
          </div>
          <div>
            &nbsp;
          </div>
        </div>
      </template>
    </el-card>
  </div>
</template>

<style scoped>
.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.el-card {
  max-height: 650px;
}
</style>