package com.sxy.studentmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sxy.studentmanage.pojo.Student;
import com.sxy.studentmanage.vo.studentvo.StuListVO;
import org.apache.ibatis.annotations.Select;

import java.util.List;


public interface StudentMapper extends BaseMapper<Student> {
    /**
     * 查询所有学生信息（包含年纪名称和班级名称）
     * @return
     */
    @Select("SELECT " +
            "s.stu_no," +
            "s.stu_name," +
            "s.stu_sex," +
            "s.stu_age," +
            "g.grade_name," +
            "c.class_name  " +
            "FROM student s " +
            "LEFT JOIN  grade g  ON s.grade_no = g.grade_no " +
            "LEFT JOIN classes c ON s.classes_no = c.classes_no ORDER BY s.stu_no")
    List<StuListVO> selectAllStudentsWithInfo();
}
