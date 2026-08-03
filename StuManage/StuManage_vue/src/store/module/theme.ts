import {defineStore} from 'pinia'
import {ref} from 'vue'

export const useThemeStore = defineStore('theme', () => {
    const isDark = ref(true)

    // 初始化时从 localStorage 读取
    const saved = localStorage.getItem('theme')
    if (saved === 'light') {
        isDark.value = false
    }
    applyTheme()

    // 切换方法
    function toggle() {
        isDark.value = !isDark.value
        applyTheme()
    }

    function applyTheme() {
        const el = document.documentElement
        if (isDark.value) {
            el.classList.add('dark')
            el.classList.remove('light')
        } else {
            el.classList.add('light')
            el.classList.remove('dark')
        }
        localStorage.setItem('theme', isDark.value ? 'dark' : 'light')
    }

    return {isDark, toggle}
})