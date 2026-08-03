import {createWebHistory, createRouter} from "vue-router";
import {useLoginStore} from "@/store";


const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: "/login",
            name: "登录",
            component: () => import("@/views/Login/Login.vue")
            // component: () => import("@/components/SlideCaptcha.vue")
        },
        {
            path: "/",
            component: () => import("@/views/MainLayout/MainLayout.vue"),
            redirect: "/stuManage",
            meta: {requiresAuth: true},
            children: [
                {
                    path: "stuManage",
                    name: "学生管理页面",
                    component: () => import('@/views/Stu/Stu.vue'),
                }, {
                    path: "grade",
                    name: "年级管理页面",
                    component: () => import('@/views/Grade/Grade.vue'),

                }
                , {
                    path: "teacher",
                    name: "教师管理页面",
                    component: () => import('@/views/Teacher/Teacher.vue'),

                }, {
                    path: "classes",
                    name: "教室管理页面",
                    component: () => import('@/views/Classes/Classes.vue'),

                }
            ]
        },
    ]
})

// 全局路由守卫
router.beforeEach((to, _from, next) => {
    const token = useLoginStore().getToken
    if (to.meta.requiresAuth && !token) {
        ElMessage.error('登陆已过期，请重新登陆')
        next({
            path: "/login",
            query: {redirect: to.fullPath},
        })
    } else if (to.path === '/login' && token) {
        next('/')
    } else {
        next()
    }
})
export default router