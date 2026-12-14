package com.qk.filter;

import com.qk.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;

import java.io.IOException;
@Slf4j
//@WebFilter(urlPatterns = "/*")//设置拦截规则
public class LoginFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        //1、获取拦截到请求的url的地址：ServletRequest ===> HttpServletRequest
        //servletRequest对象的类implements HttpServletRequest extends ServletRequest;
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        //url和uri的区别，uri：/login
        String requestURI = request.getRequestURI();

        //2、判断这个地址是否是登录请求：“/login”,是，直接放行,并返回
        if ("/login".equals(requestURI)){
            filterChain.doFilter(servletRequest,servletResponse);
            return;
        }

        //3、获取请求头中的token
        String token = request.getHeader("token");

        //4、判断是否为空，为空，设置http协议响应的401状态码，Response
        //ServletResponse ===> HttpServletResponse
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        if (token == null){
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return;
        }
        //5、JwtUtils校验令牌，报错则说明登录失败。返回401状态码
        try{
            Claims claims = JwtUtils.parseToken(token);
            log.info("令牌校验成功，载荷的信息",claims);
            //6、登录成功，放行
            filterChain.doFilter(servletRequest,servletResponse);

        }catch (Exception e){
            e.printStackTrace();
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
        }

    }
}
