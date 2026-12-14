package com.qk.filter;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
/*
 * 原独立登录日志写入 login_log 时使用的实体。
 * 当前登录日志改为写入 operate_log，所以先注释保留。
 * 后续如果前端单独接入登录日志接口，并重新启用 login_log 表，可放开。
 */
//import com.qk.entity.LoginLog;
import com.qk.entity.OperateLog;
/*
 * 原独立登录日志写入 login_log 时使用的 Service。
 * 当前登录日志改为写入 operate_log，所以先注释保留。
 * 后续如果前端单独接入登录日志接口，并重新启用 login_log 表，可放开。
 */
//import com.qk.service.LoginLogService;
import com.qk.mapper.OperateLogMapper;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
@Slf4j
public class LoginLogFilter implements Filter {
    /*
     * 原独立登录日志保存服务。
     * 作用：把登录日志保存到 login_log 表。
     * 当前为了让现有日志管理页面直接看到登录日志，已改为保存到 operate_log 表。
     * 后续如果前端新增独立登录日志页面，可放开此注入，并把下面 saveLoginLog 中的 LoginLog 保存逻辑放开。
     */
//    @Autowired
//    private LoginLogService loginLogService;

    //@Autowired
    private OperateLogMapper operateLogMapper;

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //如果不是login的请求直接放行
        if (!isLoginRequest(request)) {
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        long startTime = System.currentTimeMillis();
        ContentCachingRequestWrapper requestWrapper = new ContentCachingRequestWrapper(request);
        ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(response);

        try {
            filterChain.doFilter(requestWrapper, responseWrapper);
        } finally {
            try {
                saveLoginLog(requestWrapper, responseWrapper, System.currentTimeMillis() - startTime);
            } catch (Exception e) {
                log.error("保存登录日志失败", e);
            }
            responseWrapper.copyBodyToResponse();
        }
    }

    private boolean isLoginRequest(HttpServletRequest request) {
        //判断是不是Post/Login请求
        return "/login".equals(request.getRequestURI()) && "POST".equalsIgnoreCase(request.getMethod());
    }

    private void saveLoginLog(ContentCachingRequestWrapper request, ContentCachingResponseWrapper response, Long costTime) {
        String requestBody = getRequestBody(request);
        String responseBody = getResponseBody(response);
        JSONObject requestJson = JSONUtil.isTypeJSON(requestBody) ? JSONUtil.parseObj(requestBody) : new JSONObject();
        JSONObject responseJson = JSONUtil.isTypeJSON(responseBody) ? JSONUtil.parseObj(responseBody) : new JSONObject();
        JSONObject dataJson = responseJson.getJSONObject("data");

        Integer code = responseJson.getInt("code", 0);
        boolean success = code != null && code == 1;
        String username = requestJson.getStr("username");
        String name = null;
        Integer userId = null;
        String message = responseJson.getStr("msg", success ? "success" : "登录失败");
        String userAgent = request.getHeader("User-Agent");
        String ipAddress = getIpAddress(request);
        String browserName = getBrowserName(userAgent);
        LocalDateTime loginTime = LocalDateTime.now();

        if (success && dataJson != null) {
            userId = dataJson.getInt("id");
            username = dataJson.getStr("username", username);
            name = dataJson.getStr("name");
        }

        String loginTimeText = loginTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String loginParams = "登录人：" + (name == null ? "未知" : name)
                + "，登录账号：" + username
                + "，IP地址：" + ipAddress
                + "，浏览器名称：" + browserName
                + "，登录时间：" + loginTimeText
                + "，登录结果：" + (success ? "成功" : "失败")
                + "，提示信息：" + message;

        /*
         * 预留：JSON格式请求参数。
         * 作用：如果后续前端想按字段解析展示登录日志，可以重新放开这段 Map 代码，
         * 并把下面 operateLog.setMethodParams(loginParams) 改回 JSONUtil.toJsonStr(loginParamsMap)。
         * 当前为了让日志页面直接展示中文内容，已改为上面的普通字符串 loginParams。
         */
//        Map<String, Object> loginParamsMap = new LinkedHashMap<>();
//        loginParamsMap.put("登录人", name);
//        loginParamsMap.put("登录账号", username);
//        loginParamsMap.put("IP地址", ipAddress);
//        loginParamsMap.put("浏览器名称", browserName);
//        loginParamsMap.put("User-Agent", userAgent);
//        loginParamsMap.put("登录时间", loginTimeText);
//        loginParamsMap.put("登录结果", success ? "成功" : "失败");
//        loginParamsMap.put("提示信息", message);

        /*
         * 原独立登录日志对象。
         * 作用：把登录信息保存到 login_log 表，字段更适合后续单独做“登录日志管理”页面。
         * 当前已改为写入 operate_log，所以先注释保留。
         * 注意：这里不会保存 password；登录信息统一通过 JSONUtil 转成 JSON 展示。
         * 后续如果前端接入独立登录日志接口，可放开这段代码，并注释下面 OperateLog 写入逻辑。
         */
//        LoginLog loginLog = new LoginLog();
//        loginLog.setUsername(username);
//        loginLog.setIpAddress(ipAddress);
//        loginLog.setBrowserName(browserName);
//        loginLog.setLoginTime(loginTime);
//        loginLog.setSuccess(success ? 1 : 0);
//        if (success && dataJson != null) {
//            loginLog.setUserId(userId);
//            loginLog.setUsername(username);
//            loginLog.setName(name);
//        }
//        loginLog.setLoginInfo(JSONUtil.toJsonStr(loginParamsMap));
//        loginLogService.saveLoginLog(loginLog);

        OperateLog operateLog = new OperateLog();
        operateLog.setOperateUserId(userId);
        operateLog.setOperateTime(loginTime);
        operateLog.setClassName("com.qk.controller.LoginController");
        operateLog.setMethodName("login");
        operateLog.setMethodParams(loginParams);
        // 如果后续前端需要按字段解析请求参数，可改回：operateLog.setMethodParams(JSONUtil.toJsonStr(loginParamsMap));
        operateLog.setReturnValue(JSONUtil.toJsonStr(responseJson));
        operateLog.setCostTime(costTime);

        operateLogMapper.insert(operateLog);
    }

    private String getRequestBody(ContentCachingRequestWrapper request) {
        byte[] content = request.getContentAsByteArray();
        if (content.length == 0) {
            return "";
        }
        return new String(content, StandardCharsets.UTF_8);
    }

    private String getResponseBody(ContentCachingResponseWrapper response) {
        byte[] content = response.getContentAsByteArray();
        if (content.length == 0) {
            return "";
        }
        return new String(content, StandardCharsets.UTF_8);
    }

    private String getIpAddress(HttpServletRequest request) {
        String ipAddress = getHeaderIp(request, "X-Forwarded-For");
        if (isUnknown(ipAddress)) {
            ipAddress = getHeaderIp(request, "X-Real-IP");
        }
        if (isUnknown(ipAddress)) {
            ipAddress = getHeaderIp(request, "Proxy-Client-IP");
        }
        if (isUnknown(ipAddress)) {
            ipAddress = getHeaderIp(request, "WL-Proxy-Client-IP");
        }
        if (isUnknown(ipAddress)) {
            ipAddress = request.getRemoteAddr();
        }
        return normalizeToIpv4(ipAddress);
    }

    private String normalizeToIpv4(String ipAddress) {
        if (isUnknown(ipAddress)) {
            return ipAddress;
        }
        if ("0:0:0:0:0:0:0:1".equals(ipAddress) || "::1".equals(ipAddress)) {
            return "127.0.0.1";
        }
        if (ipAddress.startsWith("::ffff:")) {
            return ipAddress.substring(7);
        }
        return ipAddress;
    }

    private String getHeaderIp(HttpServletRequest request, String headerName) {
        String ipAddress = request.getHeader(headerName);
        if (!isUnknown(ipAddress) && ipAddress.contains(",")) {
            ipAddress = ipAddress.split(",")[0].trim();
        }
        return ipAddress;
    }

    private boolean isUnknown(String value) {
        return value == null || value.isBlank() || "unknown".equalsIgnoreCase(value);
    }

    private String getBrowserName(String userAgent) {
        if (userAgent == null || userAgent.isBlank()) {
            return "Unknown";
        }
        if (userAgent.contains("Edg")) {
            return "Edge";
        }
        if (userAgent.contains("Chrome")) {
            return "Chrome";
        }
        if (userAgent.contains("Firefox")) {
            return "Firefox";
        }
        if (userAgent.contains("Safari")) {
            return "Safari";
        }
        if (userAgent.contains("MSIE") || userAgent.contains("Trident")) {
            return "Internet Explorer";
        }
        return "Unknown";
    }
}
