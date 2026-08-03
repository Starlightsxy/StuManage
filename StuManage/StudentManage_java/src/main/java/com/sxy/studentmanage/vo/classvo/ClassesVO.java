package com.sxy.studentmanage.vo.classvo;

import lombok.Data;

import java.io.Serializable;

/**
 * 班级信息
 *
 * @author 洁心未眠
 * @Package com.sxy.api.vo.classvo
 * @date 2026/7/22 18:23
 */
@Data
public class ClassesVO implements Serializable {
    // 班级编号
    private Integer classesNo;
    // 班级名称
    private String className;
    // 年级名称
    private String gradeName;
    // 班主任名称
    private String headTeacherName;

}
