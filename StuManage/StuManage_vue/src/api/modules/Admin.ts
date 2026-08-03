import request from "@/utils/request.ts";
import type {AdminForm, SendCodeRequest, VerifyCodeRequest} from "@/types/modules/Admin.ts";
import type {ApiResponse} from "@/types";

/**
 * 登录方法
 * @constructor
 */
export const adminLogin = <T>(data: AdminForm): Promise<ApiResponse<T>> => {
    return request.post('/Admin/login', data)
}

/**
 * 退出登录
 */
export const adminLogout = () => {
    return request.post('/Admin/logout')
}

/**
 * 发送验证码
 * @param data
 */
export const sendCode = <T>(data: SendCodeRequest): Promise<ApiResponse<T>> => {
    return request.post(`/Admin/send`, data)
}

/**
 * 验证验证码
 * @param data
 */
export const verifyCode = <T>(data: VerifyCodeRequest): Promise<ApiResponse<T>> => {
    return request.post(`/Admin/verify`, data)
}
