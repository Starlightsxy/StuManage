
<script setup>
import {onMounted, ref} from 'vue'
import {DArrowRight} from "@element-plus/icons-vue";
import {CaptchaGenerate, CaptchaVerify} from "@/api/index.js";

const emit = defineEmits(['verified'])

const thumbX = ref(0)
const isDragging = ref(false)
const verified = ref(false)
const token = ref('')
const trail = ref([])

onMounted(async () => {
  const res = await CaptchaGenerate()
  token.value = res.data.token
})

const mouseDown = (e) => {
  if (verified.value) return

  const el = e.currentTarget;
  isDragging.value = true
  trail.value = []
  const startTime = Date.now()

  const startX = e.clientX;
  const maxX = el.parentElement.clientWidth - el.clientWidth - 2;

  const onMove = (ev) => {
    let dx = ev.clientX - startX;
    thumbX.value = Math.max(0, Math.min(maxX, dx));
    el.style.left = thumbX.value + 'px';

    trail.value.push({
      x: Math.round(thumbX.value),
      y: Math.round(Math.sin(Date.now() / 80) * 2),
      t: Date.now() - startTime,
    })
  };

  const onUp = async () => {
    document.removeEventListener('mousemove', onMove);
    document.removeEventListener('mouseup', onUp);
    isDragging.value = false

    if (thumbX.value >= maxX - 5) {
      const res = await CaptchaVerify({
        token: token.value,
        x: thumbX.value,
        trail: trail.value,
      })
      if (res.code === 200) {
        verified.value = true
        // 验证成功通知父组件
        emit('verified')
      } else {
        thumbX.value = 0;
        el.style.left = '0px';
      }
    } else {
      thumbX.value = 0;
      el.style.left = '0px';
    }
  };

  document.addEventListener('mousemove', onMove);
  document.addEventListener('mouseup', onUp);
};


</script>
<template>
  <div class="slide-captcha">
    <div class="sliderBg" :class="{ dragging: isDragging }">
      <div class="slider-fill" :style="{ width: thumbX + 'px' }"></div>
      <div class="slider" :style="{ left: thumbX + 'px' }" @mousedown="mouseDown">
        <el-icon size="12">
          <DArrowRight/>
        </el-icon>
      </div>
      <span v-if="verified">
        验证成功
      </span>
      <span v-else>
        向右滑动验证
      </span>
    </div>
  </div>
</template>


<style scoped>
.slide-captcha {
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
}

.sliderBg {
  width: 300px;
  line-height: 34px;
  height: 34px;
  background: #e8e8e8;
  position: relative;
  text-align: center;
  overflow: hidden;
}

.sliderBg span {
  pointer-events: none;
  font-size: 14px;
  color: gray;
  user-select: none;
  position: relative;
  z-index: 3;
}

.slider-fill {
  position: absolute;
  left: 0;
  top: 0;
  height: 100%;
  background: greenyellow;
  pointer-events: none;
  z-index: 0;
}

.sliderBg::after {
  content: '';
  position: absolute;
  width: 200px;
  height: 32px;
  pointer-events: none;
  background-image: linear-gradient(rgba(0,0,0,0),rgba(255,255,255,.3),rgba(0,0,0,0));
  transform: rotate(-45deg);
  left: -150px;
  animation: slideAcross 1.2s cubic-bezier(0.25, 0.46, 0.45, 0.94) infinite;
}

.sliderBg.dragging::after {
  animation: none;
  display: none;
}

@keyframes slideAcross {
  0% {
    left: -150px;
  }
  100% {
    left: 300px;
  }
}

.slider {
  width: 40px;
  line-height: 32px;
  height: 32px;
  background: #ffffff;
  border: 1px solid gray;
  position: absolute;
  text-align: center;
  cursor: pointer;
  z-index: 4;
}
</style>