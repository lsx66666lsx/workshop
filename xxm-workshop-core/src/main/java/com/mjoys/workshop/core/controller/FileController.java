package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.Constants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.FileDto;
import com.mjoys.workshop.core.service.biz.FileManageService;
import com.mjoys.workshop.core.util.MinioUtils;
import com.mjoys.workshop.core.vo.FileVo;
import io.minio.MinioClient;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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
        log.info("用户{}开始上传文件{}", file.getOriginalFilename());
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
     * 查询某银行中所有的文件信息列表
     */
    @GetMapping("/getFileList")
    public MessageBeanT getFileList(@RequestParam("bankId") Integer bankId) {
        if (bankId == null){
            log.error("id不能为空");
            return MessageBeanT.fail("id不能为空");
        }
        return MessageBeanT.success(fileManageService.getFileList(bankId));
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

    @GetMapping("/download")
    public void downloadFile(@RequestParam("bankId") Integer bankId,
                                     @RequestParam("id") Integer id,
                                     @RequestParam("fileName") String fileName,
                                     @AuthenticationPrincipal MjoysUser mjoysUser,
                                     HttpServletRequest request,
                                     HttpServletResponse response) {
        if (id==null||bankId == null || StringUtils.isBlank(fileName)){
            log.error("参数存在空值");
            throw new RuntimeException("参数存在空值");
        }
        FileVo fileInfo = fileManageService.getFileInfo(new FileDto()
                        .setId(id)
                .setBankId(bankId)
                .setFileName(fileName)
                .setStatus(BusinessConstants.File.ENABLED));
        if (fileInfo==null){
            log.error("文件不存在");
            throw new RuntimeException("文件不存在");
        }
        minioUtils.downloadFile(request,response,fileInfo);
        log.info("用户{}下载文件{}成功",mjoysUser.getUsername(),fileName);
    }
}
