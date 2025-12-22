package com.mjoys.workshop.utils;

import cn.hutool.core.io.file.FileNameUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.system.ApplicationHome;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 文件处理工具类
 * 功能：1.根据临时文件绝对路径获取文件名 2.移动文件到正式目录 3.获取项目根路径 4.生成正式文件路径
 *
 * @author Java Developer
 * @version 1.0
 */
@Slf4j
@Component
public final class FileUtil {
    // 常量定义
    private static final String ORDER_LIST_FILE_DIR = "orderListFile";
    private static final String TIMESTAMP_FORMAT = "yyyyMMddHHmmssSSS";

    /**
     * 根据传入的临时文件绝对路径获取文件名
     * @param tempFilePath 临时文件的绝对路径
     * @return 文件名（包含扩展名）
     * @throws IllegalArgumentException 如果文件路径为null或空
     */
    public static String getFileNameFromPath(String tempFilePath) {
        if (tempFilePath == null || tempFilePath.trim().isEmpty()) {
            throw new IllegalArgumentException("文件路径不能为null或空");
        }
        // 使用java.nio.file.Paths类获取文件名
        try {
            Path path = Paths.get(tempFilePath);
            return path.getFileName().toString();
        } catch (Exception e) {
            // 回退到传统File类方式
            File file = new File(tempFilePath);
            return file.getName();
        }
    }
    /**
     * 移动文件到正式目录
     * @param sourceFilePath 源文件路径
     * @param targetFilePath 目标文件路径
     * @param overwrite 是否覆盖已存在的文件
     * @return 移动是否成功
     */
    public static boolean moveFileToFormalDir(String sourceFilePath, String targetFilePath, boolean overwrite) {
        if (sourceFilePath == null || targetFilePath == null) {
            log.error("源文件路径和目标文件路径不能为null");
            return false;
        }

        try {
            Path sourcePath = Paths.get(sourceFilePath);
            Path targetPath = Paths.get(targetFilePath);

            // 检查源文件是否存在
            if (!Files.exists(sourcePath)) {
                System.err.println("源文件不存在: " + sourceFilePath);
                return false;
            }

            // 创建目标目录（如果不存在）
            Files.createDirectories(targetPath.getParent());

            // 设置移动选项
            if (overwrite) {
                Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
            } else {
                Files.move(sourcePath, targetPath);
            }
            return true;

        } catch (IOException e) {
            log.error("文件移动失败: " + e.getMessage());
            return false;
        }
    }

    /**
     * 获取项目根路径
     * @return 项目根路径
     */
    public static String getProjectRootPath() {
        ApplicationHome applicationHome = new ApplicationHome(FileUtil.class);
        return applicationHome.getSource().getParentFile().getParent();
    }

    /**
     * 生成正式文件路径
     * @param tempFilePath 临时文件路径
     * @return 正式文件路径
     */
    public static String generateFormalFilePath(String tempFilePath) {
        if (tempFilePath == null || tempFilePath.trim().isEmpty()) {
            throw new IllegalArgumentException("临时文件路径不能为null或空");
        }

        try {
            // 获取项目根路径
            String projectRoot = getProjectRootPath();
            if (projectRoot.isEmpty()) {
                throw new IllegalStateException("无法获取项目根路径");
            }

            // 获取文件名
            String fileName = getFileNameFromPath(tempFilePath);

            // 构建正式文件路径
            String formalFileDir = projectRoot + "/file/formal/" + new SimpleDateFormat("yyyyMM").format(new Date());
            Path formalDir = Paths.get(formalFileDir);

            // 创建目录（如果不存在）
            if (!Files.exists(formalDir)) {
                Files.createDirectories(formalDir);
            }

            return formalFileDir + "/" + fileName;

        } catch (Exception e) {
            throw new RuntimeException("生成正式文件路径失败: " + e.getMessage(), e);
        }
    }

    /**
     * 获取文件名（不包含扩展名）[8](@ref)
     * @param filePath 文件路径
     * @return 文件名（不包含扩展名）
     */
    public static String getFileNameWithoutExtension(String filePath) {
        String fileName = getFileNameFromPath(filePath);
        int dotIndex = fileName.lastIndexOf('.');
        return (dotIndex > 0) ? fileName.substring(0, dotIndex) : fileName;
    }

    /**
     * 获取文件扩展名[8](@ref)
     *
     * @param filePath 文件路径
     * @return 文件扩展名
     */
    public static String getFileExtension(String filePath) {
        String fileName = getFileNameFromPath(filePath);
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            return fileName.substring(dotIndex + 1);
        }
        return "";
    }

    /**
     * 检查路径是否存在
     *
     * @param filePath 文件路径
     * @return 是否存在
     */
    public static boolean isPathExists(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return false;
        }
        return Files.exists(Paths.get(filePath));
    }

    /**
     * 创建目录（如果不存在）
     *
     * @param dirPath 目录路径
     * @return 创建是否成功
     */
    public static boolean createDirectoryIfNotExists(String dirPath) {
        try {
            Files.createDirectories(Paths.get(dirPath));
            return true;
        } catch (IOException e) {
            log.error("创建目录失败: " + e.getMessage());
            return false;
        }
    }

    /**
     * 根据文件扩展名确定Content-Type
     * @param filename
     * @return
     */
    public static String determineContentType(String filename) {
        String extension = getFileExtensionByName(filename);

        switch (extension) {
            case "pdf":
                return "application/pdf";
            case "doc":
            case "docx":
                return "application/msword";
            case "xls":
            case "xlsx":
                return "application/vnd.ms-excel";
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "txt":
                return "text/plain";
            case "zip":
                return "application/zip";
            default:
                return "application/octet-stream"; // 默认二进制流
        }
    }

    /**
     * 根据文件名获取扩展名
     * @param fileName 文件名
     * @return 扩展名
     */
    public static String getFileExtensionByName(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return "";
        }

        int lastDotIndex = fileName.lastIndexOf('.');
        // 检查点是否存在，且不在文件名开头或结尾
        if (lastDotIndex == -1 || lastDotIndex == 0 || lastDotIndex == fileName.length() - 1) {
            return "";
        }

        return fileName.substring(lastDotIndex + 1).toLowerCase();
    }
}