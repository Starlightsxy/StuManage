<script setup lang="ts">
import {Delete, Download, Plus} from "@element-plus/icons-vue";
import {delStuDataByStuNos, exportStudentData, getStudentPage} from "@/api";
import type {page, StudentVIEW} from "@/types";
import type {TableInstance} from "element-plus";
import StudentSaveOrUpd from "@/components/StudentSaveOrUpd.vue";

const tableRef = ref<TableInstance>()
const loading = ref(false);
const StuPageList = ref<page<StudentVIEW[]>>()

// 控制表格是否显示复选框
const isCollapse = ref(false)

// 分页状态单独拆出来
const currentPage = ref(1)
const pageSize = ref(20)

const getStuMsg = async () => {
  loading.value = true;
  try {
    StuPageList.value = (await getStudentPage(currentPage.value, pageSize.value)).data
  } catch (error) {
    StuPageList.value = {total: 0, pageList: []}
  } finally {

    loading.value = false;
  }
}

onMounted(() => {
  getStuMsg();
})

const StuListForTable = ref<StudentVIEW[]>([])

// 选中某一行数据
const handleSelectionChange = (row: StudentVIEW[]) => {
  StuListForTable.value = row;
}

// 学生数据操作
const StuDataOperate = async (flag: string) => {
  if (!StuListForTable.value || StuListForTable.value.length === 0) {
    ElMessage.warning("请勾选需要操作的数据")
    return
  }
  if (flag === 'down') {// 文件下载操作
    // 拦截器已经 return res.data 了，所以 blob 直接就是 Blob 对象

    const blob = await exportStudentData(StuListForTable.value)
    ElMessage.success("下载成功")
    // 创建下载链接
    const url = window.URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.setAttribute('download', '学生信息.xlsx')
    document.body.appendChild(link)
    link.click()
    URL.revokeObjectURL(url)
    document.body.removeChild(link)

  } else if (flag === 'del') {  // 学生信息批量 删除操作
    await handleSelDel(StuListForTable.value)
  }

}

// 处理删除
const handleSelDel = async (row: StudentVIEW | StudentVIEW[]) => {
  try {

    await ElMessageBox.confirm("确认删除该学生吗", "温馨提示", {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning',
      icon: markRaw(Delete)
    })

    // 统一转换成数组
    const list = Array.isArray(row) ? row : [row]
    console.log(list)
    // 先等待删除完成
    await delStuDataByStuNos(list?.map(item => item?.stuNo))
    await getStuMsg()  // 再刷新页面
  } catch (error) {
    console.log(error)
  }
}

// 是否打开学生信息修改或添加的对话框
const isVisible = ref(false)
const stuSave = ref<StudentVIEW | null>()

// 处理修改
const handleStuSave = (row: StudentVIEW | null) => {
  // 将子组件打开
  isVisible.value = true
  stuSave.value = row
}
// 处理修改或添加之后的事情
const handleSaved = () => {
  // 关闭对话框，
  isVisible.value = false
  // 刷新
  getStuMsg()
}
</script>

<template>
  <div class="stuInfo">
    <el-card v-loading="loading">
      <template #header>
        <div class="card-header">
          <div>
            学生全部信息
          </div>

          <div>
            <el-tooltip class="box-item" effect="dark" :content="isCollapse?'启用表格功能':'禁用表格功能'"
                        placement="top">
              <el-switch @change="isCollapse = !isCollapse" inline-prompt active-text="启用"
                         inactive-text="禁用" :active-value="!isCollapse">

              </el-switch>
            </el-tooltip>
          </div>

        </div>

      </template>
      <el-table @selection-change="handleSelectionChange" ref="tableRef" row-key="stuNo"
                :data="StuPageList?.pageList" style="width: 100%">
        <el-table-column v-if="isCollapse" type="selection" width="55"/>
        <el-table-column fixed prop="stuNo" label="编号"/>
        <el-table-column prop="stuName" label="姓名"/>
        <el-table-column prop="stuSex" label="性别"
                         :formatter="(row:StudentVIEW) => {return row.stuSex === 0 ? '男' : '女'}"/>
        <el-table-column prop="stuAge" label="年龄"/>
        <el-table-column prop="gradeName" label="年级"/>
        <el-table-column prop="className" label="班级"/>
        <el-table-column fixed="right" label="操作" min-width="120">
          <template #default="scope">
            <el-button link type="primary" size="small" @click="handleSelDel(scope.row as StudentVIEW)">删除</el-button>
            <el-button link type="primary" size="small" @click="handleStuSave(scope.row as StudentVIEW)">编辑
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <div class="card-footer">
          <div>
            <el-tooltip class="box-item" effect="dark" content="下载 "
                        placement="top">
              <el-button :disabled="!isCollapse" @click="StuDataOperate('down')" type="primary"
                         :icon="Download"></el-button>
            </el-tooltip>
            <el-tooltip class="box-item" effect="dark" content="批量删除 "
                        placement="top">
              <el-button :disabled="!isCollapse" @click="StuDataOperate('del')" type="primary"
                         :icon="Delete"></el-button>
            </el-tooltip>
            <el-tooltip class="box-item" effect="dark" content="添加学生"
                        placement="top">
              <el-button type="primary" @click="handleStuSave(null)" :icon="Plus"></el-button>

            </el-tooltip>

          </div>
          <div>
            <el-pagination
                layout="total, sizes, prev, pager, next, jumper"
                v-model:page-size="pageSize"
                v-model:current-page="currentPage"
                :page-sizes="[2, 5, 10,100,300,1000,5000, 10000]"
                :total="StuPageList?.total"
                @size-change="(val: number) => { pageSize = val; getStuMsg(); }"
                @current-change="(val: number) => { currentPage = val; getStuMsg(); }"
            />
          </div>
        </div>
      </template>
    </el-card>
    <StudentSaveOrUpd @saved="handleSaved" v-model:isVisible="isVisible"
                      :stuSave="stuSave"/>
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
