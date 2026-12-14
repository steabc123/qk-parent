package com.qk.config;

import com.qk.interceptor.DemoInterceptor;
import com.qk.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration//配置类注解，标识当前类是一个配置类。当前配置类的作用：配置拦截器
public class WebConfig implements WebMvcConfigurer {
    /*@Autowired
    private DemoInterceptor demoInterceptor;*/
    @Autowired
    private LoginInterceptor loginInterceptor;
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
       /* registry
                .addInterceptor(demoInterceptor)//配置拦截器对象
                .addPathPatterns("/**");*/

        registry
                .addInterceptor(loginInterceptor)//配置拦截器对象
                .addPathPatterns("/**")
                .excludePathPatterns("/login");//配置不需要拦截的资源的规则
    }
}
