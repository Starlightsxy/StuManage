package com.sxy.studentmanage.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sxy.studentmanage.constant.ValidMessage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 教师关联班级表
 * @author 洁心未眠
 * @Package com.sxy.api.pojo
 * @date 2026/7/24 18:25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@TableName(ValidMessage.TEACHER_CLASS)
public class TeacherClass {
    // id
    @TableId(type = IdType.AUTO)
    private Integer id;
    // 教师编号
    private Integer teacherNo;
    // 班级编号
    private Integer classesNo;
    // 该教师在此班级任教的科目
    private Integer subject;
    // 是否是班主任 1-是 0-否
    private Integer isHeadTeacher;
}
