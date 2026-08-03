package com.sxy.studentmanage.dto.student;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// 学生信息导出为表格的实体类
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StuExportDTO  {
    private Integer stuNo;
    private String stuName;
    private Integer stuSex;
    private Integer stuAge;
    private String gradeNo;
    private String classesNo;
}
