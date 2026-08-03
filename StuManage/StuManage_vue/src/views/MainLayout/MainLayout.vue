<script setup lang="ts">
import {useLoginStore, useThemeStore} from "@/store";
import {Avatar, Expand, Fold, Folder, Moon, Sunny, Tickets, User} from "@element-plus/icons-vue";
import router from "@/router";
import {adminLogout} from "@/api";

const themeStore = useThemeStore()
type menusType = {
  index: string,
  name: string,
  icon: object
}
const theme = ref(false)
// 菜单列表
const menus = shallowRef<menusType[]>([
  {
    index: "/stuManage",
    name: "学生信息",
    icon: User
  },
  {
    index: "/grade",
    name: "年级信息",
    icon: Tickets
  },
  {
    index: "/teacher",
    name: "教师信息",
    icon: Avatar
  }, {
    index: "/classes",
    name: "教室信息",
    icon: Folder
  }
])

// menu菜单展开收缩
const isCollapse = ref(false);

/**
 * 退出登录
 */
const handleLogout = async () => {
  try {
    await ElMessageBox.confirm("确定退出吗？", "温馨提示", {
      confirmButtonText: "确认",
      cancelButtonText: "取消",
      type: "warning",
    })
    await adminLogout()
    useLoginStore().DelRememberMe()
    router.push("/login")

  } catch (e) {
    console.log(e)
  } finally {

  }


}

</script>

<template>
  <div class="common-layout">
    <el-container>
      <el-header style="background-color: gray">
        <p>学生管理系统</p>
        <div>
          <el-space>
            <el-text class="logout" @click="handleLogout()">退出系统</el-text>

            <el-tooltip class="box-item"
                        :content="+themeStore.isDark?'切换白天':'切换黑夜'"
                        placement="top">
              <el-switch class="theme-switch"
                         v-model="theme"
                         @change="themeStore.toggle()"
                         :active-action-icon="Moon"
                         :inactive-action-icon="Sunny"
              />
            </el-tooltip>
          </el-space>
        </div>

      </el-header>
      <el-container>
        <el-aside :style="{ width: isCollapse ? '64px' : '200px' }"
                  style="height: 100vh; overflow-y: hidden;transition: width 0.3s ease">
          <el-menu
              router
              :collapse="isCollapse"
              default-active="/stuManage"
              class="el-menu-vertical-demo">
            <el-menu-item index="" @click="isCollapse = !isCollapse">
              <el-icon>
                <Fold v-if="isCollapse"/>
                <Expand v-else/>
              </el-icon>
              <template #title>
                {{ isCollapse ? '展开' : '收起' }}
              </template>
            </el-menu-item>
            <el-menu-item v-for="(item,index) in menus" :key="index" :index="item.index">
              <el-icon>
                <component :is="item.icon"/>
              </el-icon>
              <template #title>

                {{ item.name }}
              </template>

            </el-menu-item>
          </el-menu>
        </el-aside>
        <el-main>
          <router-view></router-view>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<style scoped>
.logout {
  cursor: pointer;
}

.el-header {
  line-height: 60px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.common-layout {
  height: 100vh;
  overflow: hidden;
}

.el-container {
  height: 100%;
}

.el-container > .el-container {
  height: auto;
}

.el-aside {
  height: 100% !important;
}

.el-menu-vertical-demo {
  height: 100%;
}
</style>
