package com.sxy.studentmanage.service.impl;

import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sxy.studentmanage.Exception.BusinessException;
import com.sxy.studentmanage.mapper.AdminMapper;
import com.sxy.studentmanage.service.AdminService;
import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.dto.admin.AdminDTO;
import com.sxy.studentmanage.dto.admin.VerifyCodeRequest;
import com.sxy.studentmanage.pojo.Admin;
import com.sxy.studentmanage.utils.JwtUtil;
import com.sxy.studentmanage.utils.SendCode;
import com.sxy.studentmanage.vo.adminvo.AdminVO;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {

    private final AdminMapper adminMapper;
    private final RedisTemplate<String, String> stringRedisTemplate;
    private final JwtUtil jwtUtil;

    // 是否经过验证
    private static boolean isVerify = false;

    private static final String SEND_LIMIT_PREFIX = SystemConstEnum.SEND_LIMIT_PREFIX.getStringValue();
    private static final String SEND_CODE_KEY_PREFIX = SystemConstEnum.CODE_KEY_PREFIX.getStringValue();
    private static final long CODE_EXPIRE_TIME = 300;// 5分钟内有效
    private static final long SEND_INTERVAL = 60;// 60秒以内不能发送

    @Override
    public AdminVO adminLoginService(AdminDTO adminDTO) {
        // 判断是否经过手机号验证码验证的才经过登录
        // TODO 暂时关闭验证
        /*if (!isVerify) {
            throw new BusinessException(SystemConstEnum.UNVERIFY.getStringValue());
        }*/

        //TODO 可以随时在这里进行验证，无序调用api接口进一步验证
        /*if(!verifyCode(new VerifyCodeRequest(adminDTO.getPhoneNumber(), adminDTO.getCode()))){
            throw new BusinessException("未通过验证");
        }*/

        // 由于user_name是唯一字段，查询的时候直接根据user_name一个作为条件查询即可
        var admin = adminMapper.selectOne(new QueryWrapper<Admin>().eq(SystemConstEnum.USER_NAME.getStringValue(), adminDTO.getUserName()));
        if (admin == null) {
            throw new BusinessException(SystemConstEnum.USER_NOT_FOUND.getStringValue());
        }
        // 检验密码是否正确
        if (!BCrypt.checkpw(adminDTO.getPassword(), admin.getPassword())) {
            throw new BusinessException(SystemConstEnum.USER_PASSWORD_OR_USERNAME_ERROR.getStringValue());
        }
        // 检验该用户是否为指定管理
        if (!Objects.equals(admin.getRole(), adminDTO.getRole())) {
            throw new BusinessException(SystemConstEnum.USER_ROLE_ERROR.getStringValue());
        }
        // 登陆成功后，将信息变为accessToken返回前端
        var map = new HashMap<String, Object>();
        map.put(SystemConstEnum.CURRENT_USER.getStringValue(), admin.getWorkerId());
        map.put(SystemConstEnum.USER_NAME.getStringValue(), adminDTO.getUserName());
        map.put(SystemConstEnum.USER_ROLE.getStringValue(), admin.getRole());
        map.put(SystemConstEnum.USER_PHONE.getStringValue(), admin.getPhoneNumber());
        map.put(SystemConstEnum.USER_EMAIL.getStringValue(), admin.getEmail());

        var Token = jwtUtil.generateAccessToken(admin.getWorkerId(), map);
        return new AdminVO(adminDTO.getUserName(), Token, admin.getRole(), admin.getPhoneNumber(), admin.getEmail());
    }

    /**
     * 发送验证码
     */
    @Override
    public void sendCode(String phone) {

        // 判断整个流程是否出错
        SendCode sendCode = new SendCode();
        // TODO 可以不用记录时间频率，因为前端的倒计时刷新一次页面就直接可以再次发送了，这个时候虽然也能触发后端的这个时间未过60秒不能发送，但是将这个时间去除，改为将原来的验证码移除，避免旧验证码也可以生效
        // 检查发送频率  记录该手机号的最后发送时间
        String limitKey = SEND_LIMIT_PREFIX + phone;
        // 最后发送时间
        String lastSendTime = stringRedisTemplate.opsForValue().get(limitKey);
        // 最后发送时间不为空，也就是发送过了
        if (lastSendTime != null) {
            // 获取当前时间减去最后发送时间等于剩下多少时间
            long elapsed = (System.currentTimeMillis() - Long.parseLong(lastSendTime)) / 1000;
            // 当剩下的时间小于总秒数60，需要提示用户等待
            if (elapsed < SEND_INTERVAL) {
                long remaining = SEND_INTERVAL - elapsed;
                throw new BusinessException("请等待：" + remaining + "秒后再试");
            }
        }

        String code = sendCode.send(phone, CODE_EXPIRE_TIME);

        if (code != null) {
            // 存储验证码状态
            String codeKey = SEND_CODE_KEY_PREFIX + phone;
            // 存储验证码并设置超时时间5分钟内有效
            stringRedisTemplate.opsForValue().set(codeKey, code, CODE_EXPIRE_TIME, TimeUnit.SECONDS);

            // 记录发送时间（用于频率控制）  +10 是为了网络延迟或系统误差
            stringRedisTemplate.opsForValue().set(limitKey, String.valueOf(System.currentTimeMillis()), SEND_INTERVAL + 10, TimeUnit.SECONDS);
        } else {
            throw new BusinessException(SystemConstEnum.CODE_SEND_ERROR.getStringValue());
        }


    }

    /**
     * 验证验证码
     *
     * @param verifyCodeRequest 类中包括phone 和 code
     * @return
     */
    @Override
    public boolean verifyCode(VerifyCodeRequest verifyCodeRequest) {
        // 获取手机号
        String phone = verifyCodeRequest.getPhoneNumber();
        // 构造验证码对应手机号的key
        String codeKey = SEND_CODE_KEY_PREFIX + phone;
        // 获取redis中的验证码
        String redisCode = (String) stringRedisTemplate.opsForValue().get(codeKey);

        // 判断为空代表验证码过期
        if (redisCode == null) {
            throw new BusinessException(SystemConstEnum.CODE_EXPIRED.getStringValue());
        }

        // 验证码错误逻辑
        if (!redisCode.equals(verifyCodeRequest.getCode())) {
            throw new BusinessException(SystemConstEnum.CODE_ERROR.getStringValue());
        }

        // 验证成功后删除验证码和发送时效
        stringRedisTemplate.delete(codeKey);
        stringRedisTemplate.delete(SEND_LIMIT_PREFIX + phone);
        return isVerify = true;
    }


}
