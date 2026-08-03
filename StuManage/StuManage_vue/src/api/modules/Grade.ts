import request from "@/utils/request";
import type {ApiResponse, GradeSelVO, GradesVO} from "@/types";

/**
 * 查询年级列表绑定到下拉框
 */
export const getGradeSelList = (): Promise<ApiResponse<GradeSelVO[]>> => {
    return request.get('/Grade/grades/sel')
}

/**
 * 查询所有年级信息
 */
export const getGrades = ():Promise<ApiResponse<GradesVO[]>> => {
    return request.get('/Grade/grades')
}