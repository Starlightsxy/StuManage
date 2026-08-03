package com.sxy.studentmanage.controller;


import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.constant.ValidMessage;
import com.sxy.studentmanage.dto.admin.AdminDTO;
import com.sxy.studentmanage.dto.admin.SendCodeRequest;
import com.sxy.studentmanage.dto.admin.VerifyCodeRequest;
import com.sxy.studentmanage.service.AdminService;
import com.sxy.studentmanage.utils.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@RestController
@RequestMapping(ValidMessage.ADMIN_REQUEST_MAPPING)
@RequiredArgsConstructor

public class AdminController {
    private final AdminService adminService;

    /**
     * 登录
     *
     * @param adminDTO
     * @return
     */
    @PostMapping("/login")
    public Result Login(@RequestBody @Valid AdminDTO adminDTO) {
        return Result.success(adminService.adminLoginService(adminDTO));
    }

    /**
     * 退出登录
     *
     * @param token 请求头中获取到token并将其删除
     * @return
     */
    @PostMapping("/logout")
    public Result Logout(@RequestHeader("token") String token) {
        //TODO 删除Redis中的token
        System.out.println(token);
        return Result.success(SystemConstEnum.LOGOUT_SUCCEEDED.getStringValue());
    }

    /**
     * 发送验证码
     *
     * @param sendCodeRequest
     * @return
     */
    @PostMapping("/send")
    public Result sendCode(@Valid @RequestBody SendCodeRequest sendCodeRequest) {
        adminService.sendCode(sendCodeRequest.getPhoneNumber());
        return Result.success(SystemConstEnum.CODE_SEND_SUCCEEDED.getStringValue());


    }

    /**
     * 验证验证码
     *
     * @param verifyCodeRequest
     */
    @PostMapping("/verify")
    public Result verifyCode(@Valid @RequestBody VerifyCodeRequest verifyCodeRequest) {

        return adminService.verifyCode(verifyCodeRequest) ?
                Result.success(SystemConstEnum.VERIFY_SUCCEEDED.getStringValue()) :
                Result.success(SystemConstEnum.VERIFY_ERROR.getStringValue());

    }

}
