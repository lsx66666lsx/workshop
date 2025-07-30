package com.mjoys.workshop.core.util;

import com.mjoys.workshop.core.vo.FileVo;
import io.minio.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Component
public class MinioUtils {
    @Resource
    private MinioClient minioClient;

    @Value("${minio_robot_sound_bucket}")
    private String bucketName;

    @Value("${minio_url}")
    private String endpoint;


    public Map<String, Object> uploadFile(MultipartFile file){
        try (InputStream inputStream = file.getInputStream()){
            String originalFilename =file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String fileName = UUID.randomUUID().toString() + "_" + originalFilename;
            //加一个/表示创建一个文件夹
            minioClient.putObject(PutObjectArgs.builder().
                    bucket(bucketName).
                    object(fileName).
                    stream(inputStream, file.getSize(), -1).
                    //文件上传的类型，如果不指定，那么每次访问时都要先下载文件
                    contentType(file.getContentType()).
                    build());
            Map<String, Object> result = new HashMap<>();
            result.put("fileName", originalFilename);
            result.put("filePath", fileName);
            result.put("fileType", extension);
            return result;
        } catch (Exception e) {
            log.error("文件上传失败", e);
            throw new RuntimeException("文件上传失败");
        }
    }

    public Map<String, Object> uploadLargeFile(MultipartFile file) {
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String fileName = UUID.randomUUID().toString() + "_" + originalFilename;

            // 先保存到临时文件
            File tempFile = File.createTempFile("upload_", extension);
            file.transferTo(tempFile);

            // 使用 uploadObject 自动分片上传
            minioClient.uploadObject(
                    UploadObjectArgs.builder()
                            .bucket(bucketName)
                            .object(fileName)
                            .filename(tempFile.getAbsolutePath())
                            .build()
            );

            // 删除临时文件
            tempFile.delete();

            Map<String, Object> result = new HashMap<>();
            result.put("fileName", originalFilename);
            result.put("filePath", fileName);
            result.put("fileType", extension);


            return result;

        } catch (Exception e) {
            log.error("大文件上传失败", e);
            throw new RuntimeException("大文件上传失败");
        }
    }

    /*
     * 根据url删除文件
     * */
    public void deleteFile(String url) {
        //将传递的url 进行切割，获取到相对于桶的文件名
//        String objectUrl = url.split(bucketName+"/")[1];
        try {
            minioClient.removeObject(RemoveObjectArgs.builder()
                    .bucket(bucketName)
                    .object(url)
                    .build());

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(url+"文件删除失败");
        }
    }

    /**
     * 查看存储bucket是否存在
     * @return boolean
     */
    public Boolean bucketExists(String bucketName) {
        Boolean bucketExists;
        try {
            bucketExists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        } catch (Exception e) {
            log.error("检查桶是否存在执行失败：{}", e.getMessage());
            return false;
        }
        return bucketExists;
    }

    /**
     * 创建存储bucket
     */
    public void makeBucket(String bucketName) {
        try {
            minioClient.makeBucket(MakeBucketArgs.builder()
                    .bucket(bucketName)
                    .build());
        } catch (Exception e) {
            log.error("创建桶是否存在执行失败：{}", e.getMessage());
        }
    }

    /*
     * 根据url 下载文件
     * */
    public String downloadFile(HttpServletRequest request, HttpServletResponse response, FileVo fileInfo){
        String FileUrl = fileInfo.getFilePath();
        String fileName = fileInfo.getFileName();
        // 设置响应的内容类型为文件类型
        response.setContentType("application/octet-stream");
        // 设置响应头，指定文件名
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
        // 缓冲区大小
        byte[] buffer = new byte[1024];
        int bytesRead;
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try{
            inputStream = minioClient.getObject(GetObjectArgs.builder()
                    .bucket(bucketName)
                    .object(FileUrl)
                    .build());
            // 获取输出流
            outputStream = response.getOutputStream();
            // 将输入流中的数据写入输出流
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            inputStream.close();
            outputStream.close();

        }catch (Exception e){
            e.printStackTrace();
        }
        return "文件下载失败";
    }
}
