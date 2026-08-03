<script setup lang="ts">
import {getGrades} from "@/api";
import type {GradesVO} from "@/types";
import {Plus} from "@element-plus/icons-vue";

onMounted(() => {
  handleGetGrades()
})
// el-card的加载
const loading = ref(false)
// 所有年级数据
const grades = ref<GradesVO[]>([])
// 处理获取年级信息
const handleGetGrades = async () => {
  loading.value = true
  try {
    grades.value = (await getGrades()).data
  } catch (e) {
    console.log(e)
  } finally {
    loading.value = false;
  }
}

// 处理删除
const handleGradeDel = (row: GradesVO) => {
  console.log(row)
}
// 处理保存
const handleGradeSave = (row: GradesVO | null) => {
  console.log(row)
}
</script>

<template>
  <div class="grade">
    <el-card v-loading="loading">
      <template #header>
        <div class="card-header">
          <div>
            年级信息
          </div>
          <div>
            1
          </div>
        </div>
      </template>

      <el-table row-key="gradeNo"
                :data="grades" :default-sort="{prop:'gradeNo',order:'ascending'}">
        <el-table-column prop="gradeNo" label="编号"/>
        <el-table-column prop="gradeName" label="年级名称"/>
        <el-table-column fixed="right" label="操作" min-width="120">
          <template #default="scope">
            <el-button link type="primary" size="small" @click="handleGradeDel(scope.row  as GradesVO)">删除</el-button>
            <el-button link type="primary" size="small" @click="handleGradeSave(scope.row as GradesVO)">编辑</el-button>
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <div class="card-footer">
          <div>
            <el-tooltip class="box-item" effect="dark" content="添加年级"
                        placement="top">
              <el-button type="primary" @click="handleGradeSave(null)" :icon="Plus"></el-button>
            </el-tooltip>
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