package com.qk.mapper;

/*
 * 预留：独立登录日志Mapper。
 * 当前登录日志已改为写入 operate_log，方便复用现有日志管理页面。
 * 后续如果前端新增独立登录日志接口，可以放开下面代码，并配合 login_log 表使用。
 */

/*
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qk.entity.LoginLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginLogMapper extends BaseMapper<LoginLog> {
}
*/
