package com.qk.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.common.PageResult;
import com.qk.entity.OperateLog;

public interface LogService extends IService<OperateLog> {
    PageResult<OperateLog> getLogList(String operateUserName, Integer page, Integer pageSize);
}
