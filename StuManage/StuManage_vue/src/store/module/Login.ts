// 组合式api vue3

import {defineStore} from 'pinia'

export const useLoginStore = defineStore(
    'studentManager-login',
    () => {
        // state
        const loginInfo = ref({
            userName: '',
            Role: 0,
            token: '',
            phoneNumber:'',
            email:''
        })

        // getters
        const getUserName = computed(() => loginInfo.value.userName)
        const getToken = computed(() => loginInfo.value.token)
        const getRole = computed(() => loginInfo.value.Role)
        const getPhoneNumber = computed(() => loginInfo.value.phoneNumber)
        const getEmail = computed(() => loginInfo.value.email)

        // 存储登录信息
        function RememberMe(name: string, role: number,token:string,phoneNumber:string,email:string) {
            loginInfo.value.userName = name
            loginInfo.value.Role = role
            loginInfo.value.token = token
            loginInfo.value.phoneNumber = phoneNumber
            loginInfo.value.email = email
        }
        // 删除登录信息
        function DelRememberMe() {
            loginInfo.value.userName = ''
            loginInfo.value.Role = 0
            loginInfo.value.token = ''
            loginInfo.value.phoneNumber = ''
            loginInfo.value.email = ''
        }

        return {
            loginInfo,
            getUserName,
            getToken,
            getRole,
            getPhoneNumber,
            getEmail,
            RememberMe,
            DelRememberMe
        }
    },
    {
        persist: true
    }
)
