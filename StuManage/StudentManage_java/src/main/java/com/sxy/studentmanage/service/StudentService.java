package com.sxy.studentmanage.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sxy.studentmanage.dto.student.StuDataSaveDTO;
import com.sxy.studentmanage.dto.student.StuExportDTO;
import com.sxy.studentmanage.pojo.Student;
import com.sxy.studentmanage.vo.pagevo.PageVO;
import com.sxy.studentmanage.vo.studentvo.StuListVO;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


public interface StudentService extends IService<Student> {

    /**
     * 获取学生分页信息
     * @param currentPage 当前页
     * @param pageSize 每页大小
     * @return 返回分页集合
     */
    PageVO<StuListVO> getStudentPage(int currentPage, int pageSize);

    /**
     * 文件下载
     * @param stuExportDTOList
     * @param response
     * @throws IOException
     */
    void exportStudentToExcel(List<StuExportDTO> stuExportDTOList, HttpServletResponse response) ;

    /**
     * 根据学生编号删除学生
     * @param stuNos
     * @return
     */
    boolean delStuByStuNo(List<Integer> stuNos);

    
    boolean saveOrUpd(StuDataSaveDTO stuDataSaveDTO) throws IllegalAccessException;
}
