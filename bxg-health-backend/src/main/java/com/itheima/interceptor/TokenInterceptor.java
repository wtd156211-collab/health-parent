package com.itheima.interceptor;

import com.itheima.common.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //1.获取请求路径
        String requestURI = request.getRequestURI();//login


        //2.判断请求路径是否为登录路径
        if(requestURI.equals("/login")){
            log.info("登录请求,直接放行");
            return true;// 放行
        }
        log.info("拦截到请求：{}",requestURI);

        //3.获取token
        String token = request.getHeader("token");

        //4.判断token是否存在
        if(token == null || token.isEmpty()){
            log.info("token不存在，401");
            response.setStatus(401);
            return false;
        }

        //5.解析token
        try {
//            Claims claims = JwtUtils.parseToken(token);
            JwtUtils.parseToken(token);
        } catch (Exception e) {
            log.info("token不存在，401");
            response.setStatus(401);
            return false;
        }

        log.info("token有效，放行");
        return true;
    }
}
