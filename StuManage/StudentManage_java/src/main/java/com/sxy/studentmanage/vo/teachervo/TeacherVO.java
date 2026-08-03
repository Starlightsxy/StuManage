package com.sxy.studentmanage.vo.teachervo;

import lombok.Data;

import java.util.List;

/**
 * 教师信息VO
 *
 * @author 洁心未眠
 * @Package com.sxy.api.vo.teachervo
 * @date 2026/7/21 22:20
 */
@Data
public class TeacherVO {
    // 教师编号
    private Integer teacherNo;
    // 教师名称
    private String teacherName;
    // 教师性别
    private Integer teacherSex;
    // 教师年龄
    private Integer teacherAge;
    // 科目代码
    private Integer subject;
    // 解析后的科目名称列表
    private List<String> subjectName; // ["语文","数学","英语"]
    // 解析后的科目代码列表
    private List<Integer> subjectCode; // [1,2,3]
}
