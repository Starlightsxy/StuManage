import axios, {
    type AxiosInstance,
    type AxiosResponse,
    type InternalAxiosRequestConfig
} from 'axios'
import {useLoginStore} from "@/store";
import router from "@/router";
import {ElMessage} from "element-plus";

const request: AxiosInstance = axios.create({
    baseURL: `http://localhost:80/v1`,
    timeout: 10000
})

// 请求拦截器
request.interceptors.request.use(
    (req: InternalAxiosRequestConfig) => {

        const token = useLoginStore().getToken
        // 检查token是否存在
        if (token) {

            // 如果是手动清除的localStorage，那也要判断localStorage中是否还有token
            const storageData = localStorage.getItem("studentManager-login")
            let storageToken = null

            if (storageData) {
                const parsed = JSON.parse(storageData);
                storageToken = parsed?.loginInfo?.token;
            }

            if (!storageToken) {
                ElMessage.error("登陆已过期，请重新登陆")
                setTimeout(() => {
                    window.location.href = '/login';
                }, 1000)
                return Promise.reject()
            }
            // 请求头设置token 这里设置storageToken是为了保证，我手动修改localstorage的数据时能够实时更新
            req.headers.set("token", storageToken)
        }

        return req
    },
    (err) => {
        return Promise.reject(err)
    }
)
// 响应拦截器
request.interceptors.response.use(
    (res: AxiosResponse) => {
        // 文件下载响应，直接返回 Blob，不走 JSON 解析
        if (res.config.responseType === 'blob') {
            // 检查响应头：如果返回的是 JSON → 校验失败，解析错误信息
            const contentType = res.headers['content-type']
            if (contentType && contentType.includes('application/json')) {
                // Blob 转文本
                const reader = new FileReader()
                return new Promise((_resolve, reject) => {

                    reader.onload = () => {
                        try {
                            const json = JSON.parse(reader.result as string)
                            ElMessage.error(json.msg || '请求失败')
                            reject(json)
                        } catch {
                            reject(res.data)
                        }
                    }
                    reader.onerror = () => reject(res.data)
                    reader.readAsText(res.data as Blob)
                })
            }
            return res.data
        }

        if (res.data.code !== 200 || res.status !== 200) {
            ElMessage.error(res.data.msg)
            return Promise.reject(res.data)
        }
        if (res.data?.msg) {
            ElMessage.success(res.data.msg)
        }
        return res.data
    },
    (err) => {

        if (err.response) {
            let code = err.response.status
            switch (code) {
                case 401:
                    ElMessage.error(err.response.data)
                    useLoginStore().DelRememberMe()
                    router.push('/login')
                    break;
                default:

                    break

            }
            return
        }

        console.log(err);
        let txt = "AxiosError"
        let regex = new RegExp(txt);
        if (regex.test(err)) {
            ElMessage.error("网络错误")
            return
        }

        return Promise.reject(err)
    }
)

export default request