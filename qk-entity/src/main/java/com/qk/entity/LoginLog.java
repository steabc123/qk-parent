package com.qk.entity;

/*
 * 预留：独立登录日志实体。
 * 当前登录日志已改为写入 operate_log，方便复用现有日志管理页面。
 * 后续如果前端新增独立登录日志接口，可以放开下面代码，并配合 login_log 表使用。
 */

/*
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LoginLog {
    private Integer id; //ID
    private Integer userId; //登录用户ID
    private String username; //登录账号
    private String name; //登录人姓名
    private String ipAddress; //IP地址
    private String browserName; //浏览器名称
    private LocalDateTime loginTime; //登录时间
    private Integer success; //是否成功：1成功，0失败
    private String loginInfo; //登录信息JSON
}
*/
