package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.FileEntity;
import com.mjoys.workshop.core.service.db.IFileService;
import com.mjoys.workshop.core.mapper.TFileMapper;
import org.springframework.stereotype.Service;

/**
* @author EDY
* @description 针对表【t_file(文件管理表)】的数据库操作Service实现
* @createDate 2025-07-29 14:19:52
*/
@Service
public class FileServiceImpl extends ServiceImpl<TFileMapper, FileEntity>
    implements IFileService {

}




