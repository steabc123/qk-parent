package com.qk.interceptor;

import com.qk.utils.CurrentUserHoler;
import com.qk.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
       /* //1、获取拦截到请求的url的地址：ServletRequest ===> HttpServletRequest
        //servletRequest对象的类implements HttpServletRequest extends ServletRequest;
        //url和uri的区别，uri：/login
        String requestURI = request.getRequestURI();

        //2、判断这个地址是否是登录请求：“/login”,是，直接放行,并返回
        if ("/login".equals(requestURI)){
            return true;
        }*/

        //3、获取请求头中的token
        String token = request.getHeader("token");

        //4、判断是否为空，为空，设置http协议响应的401状态码，Response
        //ServletResponse ===> HttpServletResponse
        if (token == null){
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return false;
        }
        //5、JwtUtils校验令牌，报错则说明登录失败。返回401状态码
        try{
            Claims claims = JwtUtils.parseToken(token);
            //获取到当前用户id
            Integer id = (Integer) claims.get("id");
            CurrentUserHoler.setCurrentUser(id);
            log.info("令牌校验成功，载荷的信息",claims);
            //6、登录成功，放行
            return true;

        }catch (Exception e){
            e.printStackTrace();
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return false;
        }

    }

    //方法一
   /* @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        CurrentUserHoler.removeCurrentUser();
    */

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        CurrentUserHoler.removeCurrentUser();;
    }
}
