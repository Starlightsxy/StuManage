package com.sxy.studentmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sxy.studentmanage.pojo.Classes;
import com.sxy.studentmanage.vo.classvo.ClassesVO;
import org.apache.ibatis.annotations.Select;

import java.util.List;


public interface ClassesMapper extends BaseMapper<Classes> {

    /**
     * 查询所有班级信息
     *
     * @return
     */
    @Select("SELECT " +
            " c.classes_no," +
            " c.class_name," +
            " g.grade_name, " +
            " t.teacher_name AS head_teacher_name " +
            " FROM classes c " +
            " LEFT JOIN grade g  ON c.grade_no = g.grade_no" +
            " LEFT JOIN teacher t ON c.head_teacher_id = t.teacher_no")
    List<ClassesVO> getClasses();
}
