package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.Constants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.service.biz.FileManageService;
import com.mjoys.workshop.core.util.MinioUtils;
import io.minio.MinioClient;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.util.Map;
@Slf4j
@RestController
@RequestMapping("/file")
public class FileController {
    @Resource
    private MinioClient minioClient;

    @Value("${minio_robot_sound_bucket}")
    private String bucketName;

    @Value("${minio_url}")
    private String endpoint;

    @Resource
    private MinioUtils minioUtils;

    @Resource
    private FileManageService fileManageService;

    /*
     * 上传文件
     * */
    @PostMapping("/upload")
    public MessageBeanT upload(MultipartFile file,
                               @AuthenticationPrincipal MjoysUser mjoysUser) {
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
        log.info("用户{}上传文件{}成功",mjoysUser.getUsername(),file.getOriginalFilename());
        return MessageBeanT.success(map);
    }

    /**
     * 查询某银行中所有的文件名称
     */
    @GetMapping("/getFileNames")
    public MessageBeanT getFileNames(@RequestParam("bankId") Integer bankId) {
        if (bankId == null){
            log.error("id不能为空");
            return MessageBeanT.fail("id不能为空");
        }
        return MessageBeanT.success(fileManageService.getFileNames(bankId));
    }
    @GetMapping("/del")
    public MessageBeanT delete(@RequestParam("fileName") String fileName,
                               @RequestParam("filePath") String filePath,
                               @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (StringUtils.isBlank(fileName) || StringUtils.isBlank(filePath)){
            log.error("参数存在空值");
            return MessageBeanT.fail("参数存在空值");
        }
        minioUtils.deleteFile(filePath);
        log.info("用户{}删除文件{}成功",mjoysUser.getUsername(),fileName);
        return MessageBeanT.success("删除成功");
    }
}
