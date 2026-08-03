import {createApp} from 'vue'
import ElementPlus from 'element-plus'
import zhCn from 'element-plus/dist/locale/zh-cn.mjs'
// if you just want to import css
import 'element-plus/theme-chalk/dark/css-vars.css'
import router from "./router";
import './assets/main.css'
import pinia from "@/store";
import App from "@/App.vue";

createApp(App).use(ElementPlus, { locale: zhCn }).use(router).use(pinia).mount('#app')