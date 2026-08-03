package com.sxy.studentmanage.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sxy.studentmanage.dto.admin.AdminDTO;
import com.sxy.studentmanage.dto.admin.VerifyCodeRequest;
import com.sxy.studentmanage.pojo.Admin;
import com.sxy.studentmanage.vo.adminvo.AdminVO;

public interface AdminService extends IService<Admin> {

    AdminVO adminLoginService(AdminDTO adminDTO);

    void sendCode(String phone);

    boolean verifyCode(VerifyCodeRequest verifyCodeRequest);
}
