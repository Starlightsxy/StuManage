package com.sxy.studentmanage.dto.student;

import com.sxy.studentmanage.constant.ValidMessage;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class StuDataSaveDTO {
    private Integer stuNo;
    @NotBlank(message = ValidMessage.STU_NAME_EMPTY)
    private String stuName;

    @NotNull(message = ValidMessage.STU_SEX_EMPTY)
    private Integer stuSex;// 0 男  1 女

    @NotNull(message = ValidMessage.STU_AGE_EMPTY)
    @Min(value = 16, message = ValidMessage.STU_AGE_MAX)
    private Integer stuAge;

    @NotNull(message = ValidMessage.STU_GRADE_EMPTY)
    private Integer gradeNo;

    @NotNull(message = ValidMessage.STU_CLASS_EMPTY)
    private Integer classesNo;
}
