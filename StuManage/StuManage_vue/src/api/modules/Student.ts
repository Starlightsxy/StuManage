import type {ApiResponse, page, StuDataDTO, StuDataVO, StudentVIEW} from "@/types";

import request from "@/utils/request.ts";

/**
 * 查询所有学生分页信息
 */
export const getStudentPage = (currentPage: number, pageSize: number): Promise<ApiResponse<page<StudentVIEW[]>>> => {
    return request.get(`/Stu/PageStu/${currentPage}/${pageSize}`);

}
/**
 * 导出学生信息 文件下载
 */
export const exportStudentData = (stuExportDTOList: StudentVIEW[]): Promise<Blob> => {
    return request.post('/Stu/export', {stuExportDTOList}, {
        responseType: "blob",
    })
}

/**
 * 根据学生编号删除或批量删除学生信息
 * @param data
 */
export const delStuDataByStuNos = (data: number[]): Promise<ApiResponse<string>> => {
    return request.delete('/Stu/delStu', {
        params: { stuNos: data.join(',') }
    })
}

/**
 * 保存或修改用户信息
 * @param data
 */
export const saveStuData = (data: StuDataDTO) => {
    return request.post(`/Stu/saveStu`, data)
}

/**
 * 根据学生编号查询学生完整信息
 * @param data
 */
export const getStuDataByNo = (data: number): Promise<ApiResponse<StuDataVO>> => {
    return request.get(`/Stu/stuOne/${data}`)
}