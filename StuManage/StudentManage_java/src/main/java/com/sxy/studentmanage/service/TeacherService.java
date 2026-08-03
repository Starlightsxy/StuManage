package com.sxy.studentmanage.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sxy.studentmanage.pojo.Teacher;
import com.sxy.studentmanage.vo.teachervo.TeacherVO;

import java.util.List;

public interface TeacherService extends IService<Teacher> {

    List<TeacherVO> getTeachers();
}
