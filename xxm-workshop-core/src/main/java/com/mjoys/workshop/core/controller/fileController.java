package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.Constants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.util.MinioUtils;
import io.minio.MinioClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.util.Map;
@RestController
@RequestMapping("/file")
public class fileController {
    @Resource
    private MinioClient minioClient;

    @Value("${minio_robot_sound_bucket}")
    private String bucketName;

    @Value("${minio_url}")
    private String endpoint;

    @Resource
    private MinioUtils minioUtils;


    /*
     * 上传文件
     * */
    @PostMapping("/upload")
    public MessageBeanT upload(@RequestParam("file") MultipartFile file) {
        //判断桶是否存在
        boolean bucketExists = minioUtils.bucketExists(bucketName);
        if (!bucketExists) {
            //如果不存在，就创建桶
            minioUtils.makeBucket((bucketName));
        }
        Map<String, Object> map;
        if(file.getSize()> Constants.hundredMB){
            map=minioUtils.uploadLargeFile(file);
        }else{
            map=minioUtils.uploadFile(file);
        }
        return MessageBeanT.success(map);
    }
}
