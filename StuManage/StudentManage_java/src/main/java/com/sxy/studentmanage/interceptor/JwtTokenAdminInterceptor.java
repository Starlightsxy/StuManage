package com.sxy.studentmanage.interceptor;

import com.sxy.studentmanage.constant.SystemConstEnum;

import com.sxy.studentmanage.properties.JwtProperties;

import com.sxy.studentmanage.utils.BaseContext;
import com.sxy.studentmanage.utils.JwtUtil;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtTokenAdminInterceptor implements HandlerInterceptor {
    private final JwtProperties jwtProperties;
    private final JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("拦截到请求{}", request.getRequestURI());
        //判断当前拦截到的是Controller的方法还是其他资源
        if (!(handler instanceof HandlerMethod)) {
            //当前拦截到的不是动态方法，直接放行
            System.out.println("放行");
            return true;
        }
        // 1、从请求头中获取令牌
        String token = request.getHeader(jwtProperties.getTokenName());
        System.out.println(token);
        // ✅ 2. 检查Token是否为空
        if (token == null) {
            log.warn("请求头中缺少Token: {}", request.getRequestURI());
            return sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, SystemConstEnum.TOKEN_MISSING.getStringValue());
        }
        // 2、校验令牌
        try {
            log.info("jwt校验:{}", token);
            jwtUtil.validateToken(token);
            return true;
        } catch (ExpiredJwtException e) {
            // Token过期 → 前端可以用Refresh Token刷新
            log.debug("Access Token已过期: {}", e.getMessage());
            return sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, SystemConstEnum.TOKEN_EXPIRED.getStringValue());
        } catch (JwtException e) {
            // Token无效/篡改/签名错误 → 必须重新登录
            log.warn("Token无效: {}", e.getMessage());
            return sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, SystemConstEnum.TOKEN_INVALID.getStringValue());
        } catch (Exception e) {
            log.error("jwt校验发生未知异常", e);
            return sendErrorResponse(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, SystemConstEnum.SYSTEM_ERROR.getStringValue());
        }
    }

    /**
     * 统一错误响应
     */
    private boolean sendErrorResponse(HttpServletResponse response, int status, String message) throws Exception {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(status);

        try (PrintWriter writer = response.getWriter()) {
            // 构建JSON格式的响应（让前端能解析）
            String json = String.format("{\"code\":%d,\"message\":\"%s\"}", status, message);
            writer.write(json);
            writer.flush();
        }
        return false;
    }

    /**
     * 手动remove thredlocal
     *
     * @param request
     * @param response
     * @param handler
     * @param ex
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // ✅ 清理ThreadLocal（防止内存泄漏）
        BaseContext.removeCurrentId();
        log.debug("清理ThreadLocal完成");
    }
}