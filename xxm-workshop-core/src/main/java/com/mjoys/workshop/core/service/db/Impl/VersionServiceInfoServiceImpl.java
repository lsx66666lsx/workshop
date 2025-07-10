package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.mjoys.workshop.core.service.db.IVersionServiceInfoService;
import com.mjoys.workshop.core.mapper.VersionServiceMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author EDY
* @description 针对表【t_version_service(版本服务表)】的数据库操作Service实现
* @createDate 2025-07-09 16:19:50
*/
@Service
public class VersionServiceInfoServiceImpl extends ServiceImpl<VersionServiceMapper, VersionServiceEntity>
    implements IVersionServiceInfoService {

    @Resource
    private VersionServiceMapper versionServiceMapper;
    @Override
    public void addBatchVersionServiceInfo(VersionServiceDto versionServiceDto) {
        versionServiceMapper.addBatchVersionServiceInfo(versionServiceDto);
    }

    @Override
    public Boolean delVersionService(Integer id) {
        QueryWrapper<VersionServiceEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("release_version_id", id);
        int result = versionServiceMapper.delete(queryWrapper);
        return result > 0;
    }
}




