package com.sxy.studentmanage.dto.admin;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 * 发送验证码请求
 * @author 洁心未眠
 * @Package com.sxy.api.dto.admin
 * @date 2026/7/15 22:50
 */
@Data
public class SendCodeRequest {
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phoneNumber;
}
