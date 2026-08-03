import request from "@/utils/request.ts";
import type {ApiResponse} from "@/types";

export const CaptchaGenerate = <T>():Promise<ApiResponse<T>> => {
    return request.get('/slide-captcha/generate')
}

type TrailPoint = {
    x: number
    y: number
    t: number

}
export const CaptchaVerify = <T>(data: { token: string, x: number, trail: TrailPoint[] }): Promise<ApiResponse<T>> => {
    return request.post('/slide-captcha/verify', data)
}