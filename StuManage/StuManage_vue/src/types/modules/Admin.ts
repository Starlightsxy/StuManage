export interface AdminForm {
    userName: string;
    password: string;
    role: number | null;
    phoneNumber: string ;
    code: string;
}

export interface AdminLoginResponse {
    userName: string;
    role: number | null;
    token: string;
    phone_number: string;
    email: string;
}

/**
 * 发送验证码的DTO
 */
export interface SendCodeRequest {
    phoneNumber: string;// 手机号
}

/**
 * 验证验证码请求DTO
 */
export interface VerifyCodeRequest {
    phoneNumber: string;// 手机号
    code: string;// 验证码
}
