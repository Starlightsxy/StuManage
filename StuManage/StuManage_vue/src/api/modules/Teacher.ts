import type {ApiResponse, TeachersVO} from "@/types";
import request from "@/utils/request.ts";

/**
 * 获取所有教师信息
 */
export const getTeachers = (): Promise<ApiResponse<TeachersVO[]>> => {
    return request.get("/teacher/teachers")
}