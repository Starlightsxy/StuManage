package com.sxy.studentmanage.dto.admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 * 验证验证码请求
 * @author 洁心未眠
 * @Package com.sxy.api.dto.admin
 * @date 2026/7/15 21:28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
public class VerifyCodeRequest {
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phoneNumber;

    @NotBlank(message = "验证码不能为空")
    @Pattern(regexp = "^\\d{6}$", message = "验证码必须为6位数字")
    private String code;
}
