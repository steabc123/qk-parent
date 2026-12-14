package com.qk.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

//@WebFilter(urlPatterns = "/*")
public class DemoFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("初始化方法，只执行一次，对象创建时使用");
    }

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        System.out.println("过滤器过滤的方法，每次请求都会经过该方法。起到拦截的作用。。。");
        //拦截两个选择：放行，不放行
        filterChain.doFilter(servletRequest,servletResponse);//执行改方法即放行，不执行则不放行
    }

    @Override
    public void destroy() {
        System.out.println("销毁方法，只执行一次，对象销毁时执行。。。");//关闭程序的时候会执行
    }
}
