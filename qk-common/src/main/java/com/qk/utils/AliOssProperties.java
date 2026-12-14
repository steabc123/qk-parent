package com.qk.utils;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "aliyun.oss")
@Data
@Component
public class AliOssProperties {
    private String endpoint; //aliyun.oss.endpoint
    private String bucketName;//aliyun.oss.bucketName
    private String region;//aliyun.oss.region
}
