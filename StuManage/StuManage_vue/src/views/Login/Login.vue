<script setup lang="ts">

import type {AdminForm, AdminLoginResponse} from "@/types/modules/Admin.ts";
import type {FormInstance, FormRules} from "element-plus";
import {useLoginStore} from "@/store";
import router from "@/router";
import {adminLogin} from "@/api";


// 登录的请求体
const formDate = ref<AdminForm>({
  userName: "",
  password: "",
  role: null,
  phoneNumber: '',
  code: '',
})

// 校验
const rules = reactive<FormRules<AdminForm>>({
  userName: [
    {
      required: true, message: "用户名不能为空", trigger: "blur"
    }
  ],
  password: [
    {
      required: true, message: "密码不能为空", trigger: "blur"
    },
    {
      min: 6, max: 6, message: "请输入6位数的密码", trigger: ["change", "blur"]
    }
  ],
  role: [
    {
      required: true, message: "请选择角色", trigger: "blur"
    }
  ],
  phoneNumber: [
    {required: true, message: '请输入手机号', trigger: 'blur'},
    {pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号格式', trigger: 'blur'}
  ],
  code: [
    {required: true, message: '请输入验证码', trigger: 'blur'},
    {pattern: /^\d{6}$/, message: '验证码必须为6位数字', trigger: 'blur'}
  ]
})


// 表单实例
const form = ref<FormInstance>()

const loginLoading = ref(false)
// 提交登录表单
const subForm = async (formEl: FormInstance | undefined) => {

  if (!formEl) return
  await formEl.validate()
  loginLoading.value = true
  try {
    const res = await adminLogin<AdminLoginResponse>(formDate.value)
    const {token, userName, role, phone_number, email} = res.data
    useLoginStore().RememberMe(userName, typeof role === "number" ? role : 0, token, phone_number, email)
    ElMessage.success("登陆成功")
    router.push("/")
  } catch (e) {
    console.log(e)
  } finally {
    loginLoading.value = false
  }


}

// TODO 暂时关闭验证
/*

// 验证码发送的loading
const codeLoading = ref(false)
// 验证码发送倒计时
const codeTimeExpire = ref(0)
// 禁用获取验证码
const codeButtonDisabled = ref(false);
// 验证码是否发送成功，用于判断显示输入验证码功能
const codeIsHidden = ref(false);
// 验证验证码的loading
const codeVerifyLoading = ref(false);
// 判断验证码验证是否成功,并禁用输入验证码功能
const codeVerifyIsTrue = ref(false);
*/


// 发送验证码的请求体
/*const sendCodeReq = ref<SendCodeRequest>({
  phoneNumber: ''
})

// 验证验证码的请求体
const verifyCodeReq = ref<VerifyCodeRequest>({
  phoneNumber: '',
  code: '',
})*/
/**
 * 处理发送验证码
 * @param formEl
 */
/*const handleSendCode = async (formEl: FormInstance | undefined) => {
  // 验证其他表单项不能为空
  if (!formEl) return
  // await formEl.validate() //TODO暂时只验证手机号的规则
  await formEl.validateField("phoneNumber")


  sendCodeReq.value.phoneNumber = formDate.value.phoneNumber
  try {
    codeLoading.value = true
    // 发送验证码
    await sendCode(sendCodeReq.value)
    codeIsHidden.value = true;
    // 禁用发送验证码功能
    codeButtonDisabled.value = true;

    // 倒计时
    codeTimeExpire.value = 60
    const timer = setInterval(() => {
      codeTimeExpire.value--
      if (codeTimeExpire.value <= 0) {
        // 倒计时归零 开启发送验证码功能
        codeButtonDisabled.value = false
        clearInterval(timer)
        codeTimeExpire.value = 0
      }
    }, 1000)
  } catch (e) {
    console.log(e)
  } finally {
    codeLoading.value = false
  }


}*/

/**
 * 处理验证验证码的请求
 * @param formEl
 */
/*const handleVerifyCode = async (formEl: FormInstance | undefined) => {
  // 验证其他表单项不能为空
  if (!formEl) return
  await formEl.validate();

  const {phoneNumber, code} = formDate.value
  verifyCodeReq.value = {phoneNumber, code}

  // 发送请求验证
  try {
    codeVerifyLoading.value = true

    await verifyCode(verifyCodeReq.value)

    codeVerifyIsTrue.value = true

  } catch (e) {
    console.log(e)
  } finally {
    codeVerifyLoading.value = false
  }


}*/
</script>

<template>
  <!-- 1. 外层容器：占满全屏高度，Flex 列布局 -->
  <div class="common-layout">
    <el-container class="app-container">
      <el-header>让学生有一个美好的明天</el-header>

      <!-- 2. el-main：占据剩余空间 (flex: 1)，并让内部内容居中 -->
      <el-main>
        <el-row style="width: 100%;">
          <!-- 3. 去掉 :offset，让登录框自然居中，或者调整为 :offset="0" -->
          <el-col :offset="14" :span="6">
            <el-card>
              <template #header>
                <div style="text-align: center; font-size: 18px;">登录</div>
              </template>
              <el-form ref="form" :rules="rules" :model="formDate" label-width="80px">
                <el-form-item prop="userName" label="用户名：">
                  <el-input v-model="formDate.userName" placeholder="用户名"/>
                </el-form-item>
                <el-form-item label="密码：" prop="password">
                  <el-input v-model="formDate.password" type="password" placeholder="密码"/>
                </el-form-item>
                <el-form-item prop="role" label="角色：">
                  <el-select v-model="formDate.role" placeholder="角色">
                    <el-option label="管理员" :value=1></el-option>
                    <el-option label="班主任" :value=2></el-option>
                    <el-option label="老师" :value=3></el-option>
                    <el-option label="学生" :value=4></el-option>
                  </el-select>
                </el-form-item>

                <!--                TODO 暂时关闭验证-->
                <!--                <el-form-item label="手机号：" prop="phoneNumber">
                                  <el-input
                                      :disabled="codeVerifyIsTrue"
                                      v-model="formDate.phoneNumber"
                                      style="max-width: 600px"
                                      placeholder="请输入手机号"
                                      class="input-with-select"
                                  >
                                    <template #append>
                                      <el-button :loading="codeLoading" :disabled="codeButtonDisabled" @click="handleSendCode(form)">{{
                                          codeTimeExpire ? codeTimeExpire : '获取验证码'
                                        }}
                                      </el-button>
                                    </template>

                                  </el-input>
                                </el-form-item>

                <el-form-item v-if="codeIsHidden" label="验证码：" prop="code">
                  <el-space>
                    <el-input-otp :disabled="codeVerifyIsTrue" v-model="formDate.code"/>
                    <el-button :type="codeVerifyIsTrue?'success':'primary'" :loading="codeVerifyLoading"
                               @click="handleVerifyCode(form)">{{ codeVerifyIsTrue ? '验证成功' : '验证' }}
                    </el-button>
                  </el-space>
                </el-form-item>
                -->
                <el-form-item>
                  <el-button :loading="loginLoading" type="primary" @click="subForm(form)" style="width: 100%;">登录
                  </el-button>
                </el-form-item>
              </el-form>
              <template #footer>
                <div style="text-align:center;font-size:14px;">
                  <a style="color: #999; text-decoration: none;" href="#">忘记密码？</a>
                </div>
              </template>
            </el-card>
          </el-col>
        </el-row>
      </el-main>
      <el-footer class="footer">赣公网备案</el-footer>
    </el-container>
    <!--    <el-dialog
          v-model=""
        />-->
  </div>
</template>

<style scoped>
/* 核心布局样式 */
.common-layout {
  min-height: 100vh; /* 占满整个屏幕高度 */
  display: flex;
  flex-direction: column; /* 垂直排列：头 -> 中 -> 尾 */
}

.app-container {
  width: 100%;
  /* el-container 默认就是 flex column，这里确保它撑开 */
  flex: 1;
}

.el-header {
  text-align: center;
  line-height: var(--el-header-height);
  color: white;
  background-color: #423737;
  flex-shrink: 0; /* 防止 header 被压缩 */
}

.el-main {
  flex: 1; /* 关键：占据中间所有剩余空间 */
  display: flex; /* 开启 Flex 布局以便子元素居中 */
  align-items: center; /* 垂直居中 */
  justify-content: center; /* 水平居中 */
  background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
  padding: 0; /* 去掉默认 padding，让卡片贴边或按需调整 */
}

.el-footer {
  text-align: center;
  line-height: var(--el-footer-height);
  background-color: #423737;
  color: #fff;
  flex-shrink: 0; /* 防止 footer 被压缩 */
}

/* 调整卡片样式 */
:deep(.el-card) {
  width: 100%;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}
</style>
