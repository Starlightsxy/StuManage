package com.sxy.studentmanage.dto.admin;

import com.baomidou.mybatisplus.annotation.TableName;
import com.sxy.studentmanage.constant.ValidMessage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@NoArgsConstructor
@AllArgsConstructor
@Data
@TableName("admin")
public class AdminDTO {
    @NotBlank(message = ValidMessage.USER_EMPTY)
    private String userName;

    @NotBlank(message = ValidMessage.PASSWORD_EMPTY)
    @Min(value = 6, message = ValidMessage.PASSWORD_MAX)
    private String password;

    @NotNull(message = ValidMessage.ROLE_EMPTY)
    private Integer role; // 1 管理员 2 班主任 3 老师 4 学生


    // 这里的判断主要是为了防止，前端验证码校验之后删除了手机号表单，还可以能直接登录
    // TODO 暂时关闭验证
    /*@NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phoneNumber;

    @NotBlank(message = "验证码不能为空")
    @Pattern(regexp = "^\\d{6}$", message = "验证码必须为6位数字")
    private String code;
*/
}
