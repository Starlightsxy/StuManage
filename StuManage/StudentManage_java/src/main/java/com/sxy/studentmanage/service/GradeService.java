package com.sxy.studentmanage.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sxy.studentmanage.pojo.Grade;
import com.sxy.studentmanage.vo.gradevo.GradeSelVO;
import com.sxy.studentmanage.vo.gradevo.GradeVO;

import java.util.List;

public interface GradeService extends IService<Grade> {

    List<GradeSelVO> getGradeSelList();

    List<GradeVO> getGrades();

//    void delGradeById(Integer id);
}
