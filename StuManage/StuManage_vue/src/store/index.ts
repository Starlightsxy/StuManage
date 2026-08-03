import { createPinia } from 'pinia'
import persist from 'pinia-plugin-persistedstate'
// 创建pinia实例
const pinia = createPinia()
// 使用持久化插件
pinia.use(persist)
// 导出pinia实例
export default pinia
export * from './module/Login.ts'
export * from './module/theme.ts'