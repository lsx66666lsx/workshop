package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.service.db.IFileService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class FileManageService {
    @Resource
    private IFileService fileService;
    /**
     * 获取文件名
     * @param bankId
     * @return
     */
    public List<String> getFileNames(Integer bankId) {
        return fileService.getFileNames(bankId);
    }
}
