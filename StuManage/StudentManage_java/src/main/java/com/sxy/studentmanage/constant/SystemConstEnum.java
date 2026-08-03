package com.sxy.studentmanage.constant;

import lombok.Getter;

/**
 * 系统枚举类，集中管理所有字符串常量
 *
 * @author 洁心未眠
 * @Package com.sxy.api.constant
 * @date 2026/7/12 21:09
 */
@Getter
public enum SystemConstEnum {

    //    状态码管理
    SUCCESS("200"),
    ERROR("500"),

    // token
    REFRESH_TOKEN_REDIS("refresh_token:"),// refresh_token
    BLACKLIST_ACCESS_REDIS_TOKEN("blacklist:access:"), // 存放注销但未过期的Access token
    // 认证相关（401xxx）
    TOKEN_MISSING("未登录，请先登录"),

    TOKEN_EXPIRED("登录已过期，请刷新"),

    TOKEN_INVALID("Token无效，请重新登录"),


    // 系统错误（500xxx）
    SYSTEM_ERROR("系统繁忙，请稍后重试"),

    //    通用错误
    PARAM_ERROR("参数校验失败"),

    DOWNLOAD_ERROR("文件下载失败"),

    DATA_LOAD_ERROR("数据加载失败"),

    OPERATION_SUCCEEDED("操作成功"),

    DELETE_SUCCEEDED("删除成功"),

    LOGOUT_SUCCEEDED("退出成功"),

    CODE_ERROR("验证码错误"),

    CODE_EXPIRED("验证码已过期，请重新发送"),

    CODE_SEND_ERROR("验证码发送失败"),

    CODE_SEND_SUCCEEDED("验证码已发送"),

    VERIFY_SUCCEEDED("验证成功"),

    VERIFY_ERROR("验证失败"),

    UNVERIFY("未经过验证"),

    //    阿里云 key和id
    ENV_ACCESS_KEY_ID("ALIBABA_CLOUD_ACCESS_KEY_ID"), // 环境变量中的keyId

    ENV_ACCESS_KEY_SECRET("ALIBABA_CLOUD_ACCESS_KEY_SECRET"), // 环境变量中的keySecret

    //    用户管理

    CURRENT_USER("current_user"),

    USER_NOT_FOUND("用户不存在"),

    USER_PASSWORD_OR_USERNAME_ERROR("用户名或密码错误"),

    USER_ROLE_ERROR("角色错误"),

    USER_NAME("user_name"),

    USER_ROLE("user_role"),

    USER_PHONE("phone_number"),

    USER_EMAIL("email"),

    SEND_LIMIT_PREFIX("sms:limit:"),// 该号码的秒数 60秒内不能重复发送

    CODE_KEY_PREFIX("sms:code:"),// 手机验证码


    //    学生管理
    STUS_REDIS_HASH_KEY("stu:"),

    STUS_REDIS_ZSET_KEY("students:list"),

    STUS_REDIS_CACHE_EXPIRE("260"),

    STU_NO("stu_no"),

    // 教室管理
    CLASS_REDIS_HASH_KEY("class:"),

    CLASS_REDIS_ZSET_KEY("classes:list"),

    CLASS_REDIS_CACHE_EXPIRE("260"),

    // 教师管理
    TEACHER_REDIS_KEY("teacher:"),

    TEACHER_REDIS_ZSET_KEY("teachers:list"),

    TEACHER_REDIS_CACHE_EXPIRE("60"),

    // 年级管理
    GRADE_REDIS_KEY("grade:"),

    GRADE_REDIS_ZSET_KEY("grades:list"),

    GRADE_REDIS_CACHE_EXPIRE("60"),

    //    不需要拦截的接口
    EXCLUDE_ADMIN("/v1/Admin/**"),

    EXCLUDE_SLIDE("/v1/slide-captcha/**"),

    //    需要拦截的接口
    INTERCEPT_STUDENT("/v1/Stu/**"),

    INTERCEPT_GRADE("/v1/Grade/**"),

    INTERCEPT_CLASS("/v1/Class/**"),

    INTERCEPT_TEACHER("/v1/teacher/**");

    private final String stringValue;


    SystemConstEnum(String stringValue) {
        this.stringValue = stringValue;
    }
}
