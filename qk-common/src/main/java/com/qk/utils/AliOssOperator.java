package com.qk.utils;
import com.aliyun.oss.*;
import com.aliyun.oss.common.auth.*;
import com.aliyun.oss.common.comm.SignVersion;
import com.aliyun.oss.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;

@Component
public class AliOssOperator {
    @Autowired
    private AliOssProperties aliOssProperties;

   /* //springboot 读取配置的方式一：@Value注解
    @Value("${aliyun.oss.endpoint}")
    private String endpoint;//aliyun.oss.endpoint
    @Value("${aliyun.oss.bucketName}")
    private String bucketName;
    @Value("${aliyun.oss.region}")
    private String region;*/
    //以字节数组的形式来传递

    /**
     * 文件阿里云OSS的上传
     * @param objectName 上传阿里云的文件路径+文件名，例如aa/bb/123.jpg
     * @param content 上传的文件的字节数组
     * @return 上传文件的阿里云的访问地址，例如http://qk-chechen.oss-cn-shanghai.aliyuncs.com/aa/bb/123.png
     * @throws com.aliyuncs.exceptions.ClientException
     */
    //这里返回一个地址，自己拼接的
    public String upload (String objectName,byte[] content) throws com.aliyuncs.exceptions.ClientException {

      /*  // Endpoint以华东1（杭州）为例，其它Region请按实际情况填写。
        String endpoint = "oss-cn-shanghai.aliyuncs.com";*/

        // 从环境变量中获取访问凭证。运行本代码示例之前，请确保已设置环境变量OSS_ACCESS_KEY_ID和OSS_ACCESS_KEY_SECRET。
        EnvironmentVariableCredentialsProvider credentialsProvider = CredentialsProviderFactory.newEnvironmentVariableCredentialsProvider();

      /*  // 填写Bucket名称，例如examplebucket。
        String bucketName = "qk-chechen";*/

        // 填写Object完整路径，完整路径中不能包含Bucket名称，例如exampledir/exampleobject.txt。
        //String objectName = "exampledir/exampleobject.txt";

      /*  // 填写Bucket所在地域。以华东1（杭州）为例，Region填写为cn-hangzhou。
        String region = "cn-shanghai";*/

        // 创建OSSClient实例。
        // 当OSSClient实例不再使用时，调用shutdown方法以释放资源。
        ClientBuilderConfiguration clientBuilderConfiguration = new ClientBuilderConfiguration();
        clientBuilderConfiguration.setSignatureVersion(SignVersion.V4);
        OSS ossClient = OSSClientBuilder.create()
                //.endpoint(endpoint)
                .endpoint(aliOssProperties.getEndpoint())
                .credentialsProvider(credentialsProvider)
                .clientConfiguration(clientBuilderConfiguration)
                //.region(region)
                .region(aliOssProperties.getRegion())
                .build();

        try {
            // 填写Byte数组。上传的文件的内容
            //byte[] content = "Hello OSS, 你好世界".getBytes();

            // 创建PutObjectRequest对象。
            PutObjectRequest putObjectRequest = new PutObjectRequest(/*bucketName*/aliOssProperties.getBucketName(), objectName, new ByteArrayInputStream(content));

            // 创建PutObject请求。
            PutObjectResult result = ossClient.putObject(putObjectRequest);

            //返回阿里云文件的访问地址，自己拼接
            return "http://"+/*bucketName*/aliOssProperties.getBucketName()+"."+/*endpoint*/aliOssProperties.getEndpoint()+"/"+objectName;

        } catch (OSSException oe) {
            System.out.println("Caught an OSSException, which means your request made it to OSS, "
                    + "but was rejected with an error response for some reason.");
            System.out.println("Error Message:" + oe.getErrorMessage());
            System.out.println("Error Code:" + oe.getErrorCode());
            System.out.println("Request ID:" + oe.getRequestId());
            System.out.println("Host ID:" + oe.getHostId());
        } catch (ClientException ce) {
            System.out.println("Caught an ClientException, which means the client encountered "
                    + "a serious internal problem while trying to communicate with OSS, "
                    + "such as not being able to access the network.");
            System.out.println("Error Message:" + ce.getMessage());
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
        //走到这里就代表出错了，返回一个null
        return null;
    }
}
