package com.qk.aop;

import cn.hutool.json.JSONUtil;
import org.aspectj.lang.annotation.Around;
import com.qk.entity.OperateLog;
import com.qk.mapper.OperateLogMapper;
import com.qk.utils.CurrentUserHoler;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * 定义AOP记录日志的切面类
 */
@Component
@Aspect

public class LogAspect {
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.qk.anno.LogOperation)")
    public Object aroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        //记录请求参数
        Object[] methodParams = joinPoint.getArgs();
        //String methodParam = Arrays.toString(methodParams);

        //执行目标方法
        Object proceed = joinPoint.proceed();
        //计算耗时
        long costTime = System.currentTimeMillis() - startTime;

        //保存日志
        OperateLog log = new OperateLog();
        log.setOperateUserId(CurrentUserHoler.getCurrentUser());//id通过token获取
        log.setOperateTime(LocalDateTime.now());//操作时间
        log.setClassName(joinPoint.getTarget().getClass().getName());//获取到类名
        log.setMethodName(joinPoint.getSignature().getName());//获取目标方法名
        //log.setMethodParams(methodParam);//参数
        log.setMethodParams(JSONUtil.toJsonStr(methodParams));//参数
        //log.setReturnValue(proceed.toString());//返回值
        log.setReturnValue(JSONUtil.toJsonStr(proceed));//返回值
        log.setCostTime(costTime);//耗时

        operateLogMapper.insert(log);
        return proceed;
    }
}
