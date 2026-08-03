import type {ApiResponse, ClassesVO, ClassSelVO} from "@/types";
import request from "@/utils/request.ts";

/**
 * 查询班级列表绑定到下拉框
 */
export const getClassSelList = (): Promise<ApiResponse<ClassSelVO[]>> => {
    return request.get('/Class/Sel/list')
}
/**
 * 获取班级信息
 */
export const getClasses = (): Promise<ApiResponse<ClassesVO[]>> => {
    return request.get('/Class/classes')
}