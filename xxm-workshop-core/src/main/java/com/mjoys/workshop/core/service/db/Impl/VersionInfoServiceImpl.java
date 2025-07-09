package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.VersionInfoEntity;
import com.mjoys.workshop.core.service.db.VersionInfoService;
import com.mjoys.workshop.core.mapper.VersionInfoMapper;
import org.springframework.stereotype.Service;

/**
* @author EDY
* @description 针对表【t_version_info(版本管理表)】的数据库操作Service实现
* @createDate 2025-07-09 14:49:25
*/
@Service
public class VersionInfoServiceImpl extends ServiceImpl<VersionInfoMapper, VersionInfoEntity>
    implements VersionInfoService{

}




