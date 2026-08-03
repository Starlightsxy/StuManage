<script setup lang="ts">
import type {TeachersVO} from "@/types";
import {getTeachers} from "@/api/modules/Teacher.ts";

onMounted(() => {
  handleGetTeachers()
})
// el-card的加载
const loading = ref(false)
// 所有教师数据
const teachers = ref<TeachersVO[]>([])
// 处理获取教师信息
const handleGetTeachers = async () => {
  loading.value = true
  try {
    teachers.value = (await getTeachers()).data
  } catch (e) {
    console.log(e)
  } finally {
    loading.value = false;
  }
}

// 处理删除
const handleTeacherDel = (row: TeachersVO) => {
  console.log(row)
}
// 处理保存
const handleTeacherSave = (row: TeachersVO) => {
  console.log(row)
}
</script>

<template>
  <div class="teacher">
    <el-card v-loading="loading">
      <template #header>
        <div class="card-header">
          <div>
            教师信息
          </div>
          <div>
            1
          </div>
        </div>
      </template>

      <el-table row-key="gradeNo"
                :data="teachers" :default-sort="{prop:'teacherNo',order:'ascending'}">
        <el-table-column prop="teacherNo" label="编号"/>
        <el-table-column prop="teacherName" label="教师姓名"/>
        <el-table-column prop="teacherSex" label="教师性别" min-width="120"
                         :formatter="(row:TeachersVO) => {return row.teacherSex === 0 ? '男' : '女'}"/>
        <el-table-column prop="teacherAge" label="教师年龄" min-width="120"/>

        <el-table-column prop="subjectName" label="教学科目" min-width="120"
        >
          <template #default="{ row }">
            <el-tag
                v-for="subject in row.subjectName"
                :key="subject"
                size="small"
                style="margin: 2px"
            >
              {{ subject }}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column fixed="right" label="操作" min-width="120">
          <template #default="scope">
            <el-button link type="primary" size="small" @click="handleTeacherDel(scope.row  as TeachersVO)">删除
            </el-button>
            <el-button link type="primary" size="small" @click="handleTeacherSave(scope.row as TeachersVO)">编辑
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <div class="card-footer">
          <div>
            <el-button>2</el-button>
          </div>
          <div>
            1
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