package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.dto.FileDto;
import com.mjoys.workshop.core.entity.FileEntity;
import com.mjoys.workshop.core.service.db.IFileService;
import com.mjoys.workshop.core.vo.FileVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FileManageService {
    @Resource
    private IFileService fileService;
    /**
     * 获取某银行的文件名集合
     * @param bankId
     * @return
     */
    public List<FileVo> getFileList(Integer bankId) {
        List<FileEntity> fileList = fileService.getFileList(bankId);
        List<FileVo> collect = fileList.stream().map(FileEntity::toVo).collect(Collectors.toList());
        return collect;
    }

    /**
     * 获取某文件的信息
     * @param dto
     * @return
     */
    public FileVo getFileInfo(FileDto dto) {
        FileEntity fileEntity = fileService.getFileInfo(dto);
        if (fileEntity==null) return null;
        return fileEntity.toVo();
    }
}
