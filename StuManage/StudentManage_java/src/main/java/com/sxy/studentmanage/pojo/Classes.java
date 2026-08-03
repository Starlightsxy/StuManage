package com.sxy.studentmanage.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sxy.studentmanage.constant.ValidMessage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
@TableName(ValidMessage.CLASSES)
public class Classes implements Serializable {
    /*  @TableId(type = IdType.AUTO)
      // 教室编号
      private Integer classesNo;
      // 教室名称 一班 、二班 、三班
      private String classesName;
      // 最大学生数量
      private Integer classesMax;
      // 老师编号
      private Integer teacherNo;
      // 年级编号
      private Integer gradeNo;
      // 老师管理该班级中的职位
      private Integer teacherRole; // 1 班主任 2 普通教师   管理该班级中当前班级的职位
      // 老师对该班级教学科目
      private Integer role; // 该老师教学什么科目，且该科目必须在teacher表中存在 1语文 2数学 3英语 4生物 5化学 6地理 7体育 8历史 9政治*/

    // 班级编号
    @TableId(type = IdType.AUTO)
    private Integer classesNo;
    // 班级名称 如高一1班 高二1班
    private String className;
    // 所属年级编号
    private Integer gradeNo;
    // 班主任教师编号
    private Integer headTeacherId;
}
