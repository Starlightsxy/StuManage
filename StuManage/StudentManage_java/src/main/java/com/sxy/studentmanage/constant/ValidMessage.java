package com.sxy.studentmanage.constant;

/**
 * 常量类（用于注解）
 *
 * @author 洁心未眠
 * @Package com.sxy.api.constant
 * @date 2026/7/12 21:38
 */
public class ValidMessage {
    private ValidMessage() {
    }

    //    USER 相关
    public static final String USER_EMPTY = "用户名不能为空";
    public static final String PASSWORD_EMPTY = "密码不能为空";
    public static final String PASSWORD_MAX = "密码长度大于或等于6";
    public static final String ROLE_EMPTY = "请选择角色";

    //    学生相关
    public static final String STU_NAME_EMPTY = "姓名不能为空";
    public static final String STU_SEX_EMPTY = "请选择性别";
    public static final String STU_AGE_EMPTY = "请输入年龄";
    public static final String STU_AGE_MAX = "年龄大于等于16";
    public static final String STU_GRADE_EMPTY = "请选择年级";
    public static final String STU_CLASS_EMPTY = "请选择班级";
    public static final String STU_SELECT_DATA_EMPTY = "请勾选需要操作的数据";

    //    实体类数据库
    public static final String ADMIN = "admin";
    public static final String CLASSES = "classes";
    public static final String GRADE = "grade";
    public static final String STUDENT = "student";
    public static final String TEACHER = "teacher";
    public static final String TEACHER_CLASS = "teacher_class";

    //    模块路径
    public static final String ADMIN_REQUEST_MAPPING = "/v1/Admin";
    public static final String CLASS_REQUEST_MAPPING = "/v1/Class";
    public static final String GRADE_REQUEST_MAPPING = "/v1/Grade";
    public static final String STU_REQUEST_MAPPING = "/v1/Stu";
    public static final String TEACHER_REQUEST_MAPPING = "/v1/teacher";
    public static final String SLIDE_REQUEST_MAPPING = "/v1/slide-captcha";
}
