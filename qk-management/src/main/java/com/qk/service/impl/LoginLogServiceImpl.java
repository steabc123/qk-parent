package com.qk.service.impl;

/*
 * 预留：独立登录日志Service实现类。
 * 当前登录日志已改为写入 operate_log，方便复用现有日志管理页面。
 * 后续如果前端新增独立登录日志接口，可以放开下面代码，并配合 login_log 表使用。
 */

/*
import com.qk.entity.LoginLog;
import com.qk.mapper.LoginLogMapper;
import com.qk.service.LoginLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginLogServiceImpl implements LoginLogService {
    @Autowired
    private LoginLogMapper loginLogMapper;

    @Override
    public void saveLoginLog(LoginLog loginLog) {
        loginLogMapper.insert(loginLog);
    }
}
*/
