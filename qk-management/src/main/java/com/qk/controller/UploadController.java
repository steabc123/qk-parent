package com.qk.controller;

import com.aliyuncs.exceptions.ClientException;
import com.qk.common.Result;
import com.qk.utils.AliOssOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/upload")
public class UploadController {
    @Autowired
    private AliOssOperator aliOssOperator;

    @PostMapping
    public Result upload(MultipartFile image) throws IOException, ClientException {
        log.info("{上传的文件 ：{}}",image);
        /*String originalFilename = image.getOriginalFilename();//文件名
        InputStream inputStream = image.getInputStream();//获取文件的输入流
        long size = image.getSize();//获取文件大小
        String name = image.getName();//获取参数名
        byte[] bytes = image.getBytes();//文件内容的字节数组*/
        //将用户上传的文件存储到程序所在服务器磁盘目录中E:\study\test文件夹\image
        String originalFilename = image.getOriginalFilename();
        String uuidString = UUID.randomUUID().toString();
        //得到的是 .png，包括点号
        String substring = originalFilename.substring(originalFilename.lastIndexOf("."));

      /*  //originalFilename不能写死且为了避免用户上传文件名冲突(需要唯一)，可以加上时间戳(也有重名的风险)
        image.transferTo(new File("E:\\study\\test文件夹\\image\\"+uuidString+substring));*/
        String fileName = uuidString+substring;
        String url = aliOssOperator.upload(fileName, image.getBytes());
        return Result.success(url);

    }

}
