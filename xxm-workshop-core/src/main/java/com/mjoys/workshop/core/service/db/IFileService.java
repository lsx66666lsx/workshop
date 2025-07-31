package com.mjoys.workshop.core.service.db;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.dto.FileDto;
import com.mjoys.workshop.core.entity.FileEntity;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_file(文件管理表)】的数据库操作Service
* @createDate 2025-07-29 14:19:52
*/
public interface IFileService extends IService<FileEntity> {

    void delByBankId(Integer bankId);

    List<FileEntity> getFileList(Integer bankId);

    FileEntity getFileInfo(FileDto dto);
}
