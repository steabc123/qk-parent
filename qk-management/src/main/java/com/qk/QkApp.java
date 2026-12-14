package com.qk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

/*
@SpringBootApplication
    @SpringBootConfiguration ==>@Configuration 启动类也是一个配置类
    @ComponentScan 包扫描，默认扫描启动类所在的包及其子包下的所有类。
    @EnableAutoConfiguration 开启自动配置功能
    @Import({AutoconfigurationImportSelector.class})
        AutoconfigurationImportSelector.class implements ImportSelector
        重写selectImports方法，该方法的返回值是String[]==>类的全限定名
 */


@ServletComponentScan //spring提供的，用于整合JavaWeb的servlet技术的，扫描web filter
@SpringBootApplication
public class QkApp {
    public static void main(String[] args) {
        SpringApplication.run(QkApp.class,args);
    }
}
