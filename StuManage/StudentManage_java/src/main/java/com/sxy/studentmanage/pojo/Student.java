package com.sxy.studentmanage.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sxy.studentmanage.constant.ValidMessage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName(ValidMessage.STUDENT)
public class Student implements Serializable {
    /*@TableId(type = IdType.AUTO)
    private Integer stuNo;
    private String stuName;
    private int stuSex;// 0 男  1 女
    private int stuAge;
    private int stuGrade;
    private int stuClass;*/

    // 学号
    @TableId(type = IdType.AUTO)
    private Integer stuNo;
    // 学生姓名
    private String stuName;
    // 性别 0-男 1-女
    private Integer stuSex;
    // 年龄
    private Integer stuAge;
    // 年级编号
    private Integer gradeNo;
    // 班级编号
    private Integer classesNo;
}
