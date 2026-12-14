package com.qk.exception;

import com.qk.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHander {

    //解析e.getMessage()中重复的信息，展示到前端页面上
    //如果是特别严重的异常，还会在这里写代码发送发送通知消息【右键，短信，微信消息推送】 给相关人员

    //处理业务异常BusinessException
    @ExceptionHandler
    public Result ex(BusinessException e){
        log.info("业务异常",e);
        return Result.error(e.getMessage());
    }

    @ExceptionHandler
    public Result hander(DuplicateKeyException e){
        log.info("违反数据库表字段唯一约束：",e);
        return Result.error("数据重复了，请重新输入！");
    }

     @ExceptionHandler
    public Result exceptions(Exception e){
        log.info("服务器发生异常",e);
        return Result.error("操作失败，请联系管理员");
    }
}
