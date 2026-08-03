package com.sxy.studentmanage.config;

import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.interceptor.JwtTokenAdminInterceptor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@Slf4j
@RequiredArgsConstructor
public class WebMvcConfiguration implements WebMvcConfigurer {

    private final JwtTokenAdminInterceptor jwtTokenAdminInterceptor;

    /**
     * 注册自定义拦截器
     *
     * @param registry
     */
    public void addInterceptors(InterceptorRegistry registry) {
        log.info("开始注册拦截器......");
        // 排除的拦截的接口
        String[] excludePath = new String[]{SystemConstEnum.EXCLUDE_ADMIN.getStringValue(), SystemConstEnum.EXCLUDE_SLIDE.getStringValue()};
        // 添加拦截的接口
        String[] addPath = new String[]{
                SystemConstEnum.INTERCEPT_STUDENT.getStringValue(),
                SystemConstEnum.INTERCEPT_GRADE.getStringValue(),
                SystemConstEnum.INTERCEPT_CLASS.getStringValue(),
                SystemConstEnum.INTERCEPT_TEACHER.getStringValue()
        };
        registry.addInterceptor(jwtTokenAdminInterceptor)
                .addPathPatterns(addPath)
                .excludePathPatterns(excludePath);
    }
}
