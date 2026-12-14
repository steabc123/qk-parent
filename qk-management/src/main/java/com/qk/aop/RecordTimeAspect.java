package com.qk.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

//@Component
//@Aspect
@Slf4j
public class RecordTimeAspect {
    @Pointcut("execution(* com.qk.service.impl.*.*(..))")
    public void pointcat(){}//这个方法的作用只是用来承接这个注解，方法名定义无所谓，方法的修饰符可以是private，也可以是public，如果仅在当前类就前者，反之后者


    @Around("pointcat()")
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();

        //执行原来的业务层方法
        Object result = pjp.proceed();


        long end = System.currentTimeMillis();
        log.info("执行耗时：{} ms", end - start);

        return null;
    }
    @Before("pointcat()")
    public void before(){
        log.info("before....");
    }

    @After("pointcat()")
    public void after(){
        log.info("after....");
    }

    @AfterReturning("pointcat()")
    public void afterReturning(){
        log.info("afterReturning....");
    }

    @AfterThrowing("pointcat()")
    public void afterThrowing(){
        log.info("afterThrowing....");
    }

    @Before("@annotation(com.qk.anno.MyAnno)")
    public void before2(){
        System.out.println("基于注解切点表达式的。。。");
    }

}
