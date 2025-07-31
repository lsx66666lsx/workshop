package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.dto.FileDto;
import com.mjoys.workshop.core.entity.FileEntity;
import com.mjoys.workshop.core.mapper.FileMapper;
import com.mjoys.workshop.core.service.db.IFileService;
import com.mjoys.workshop.core.vo.FileVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
* @author EDY
* @description 针对表【t_file(文件管理表)】的数据库操作Service实现
* @createDate 2025-07-29 14:19:52
*/
@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, FileEntity>
    implements IFileService {

    @Resource
    private FileMapper fileMapper;
    @Override
    public void delByBankId(Integer bankId) {
        fileMapper.delByBankId(bankId);
    }

    @Override
    public List<FileEntity> getFileList(Integer bankId) {
        return fileMapper.getFileList(bankId);
    }

    @Override
    public FileEntity getFileInfo(FileDto dto) {
        return fileMapper.getFileInfo(dto);
    }
}




