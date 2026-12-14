package com.qk.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qk.common.PageResult;
import com.qk.entity.OperateLog;
import com.qk.mapper.OperateLogMapper;
import com.qk.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogServiceImpl extends ServiceImpl<OperateLogMapper, OperateLog> implements LogService {
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Override
    public PageResult<OperateLog> getLogList(String operateUserName, Integer page, Integer pageSize) {
        Page<OperateLog> logPage = operateLogMapper.selcetLogList(new Page<OperateLog>(page,pageSize),operateUserName,page,pageSize);
        return new PageResult<>(logPage.getTotal(),logPage.getRecords());
    }
}
