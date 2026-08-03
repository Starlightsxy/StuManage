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
@TableName(ValidMessage.TEACHER)
public class Teacher implements Serializable {
  /*  @TableId(type = IdType.AUTO)
    // 教师编号
    private Integer teacherNo;
    // 教师名称
    private String teacherName;
    // 教师性别
    private Integer teacherSex;
    // 教师年龄
    private Integer teacherAge;
    // 教师所教学的科目
    private Integer role;// 该老师所教学的科目 1语文 2数学 3英语 4生物 5化学 6地理 7体育 8历史 9政治 通过位掩码存储判断
    private Integer teacherRole;// 该老师的固定职务 1班主任 2普通老师*/
    // 教师编号
    @TableId(type = IdType.AUTO)
    private Integer teacherNo;
    // 教师姓名
    private String teacherName;
    // 性别 0-男 1-女
    private Integer teacherSex;
    // 教师年龄
    private Integer teacherAge;
    // 任教科目（权限组合值：1语文 2数学 3英语 4生物 5化学 6地理 7体育 8历史 9政治）
    private Integer subject;
}
