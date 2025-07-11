package com.mjoys.workshop.core.service.db;

import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/**
* @author EDY
* @description 针对表【t_version_service(版本服务表)】的数据库操作Service
* @createDate 2025-07-09 16:19:50
*/
public interface IVersionServiceInfoService extends IService<VersionServiceEntity> {

    void addBatchVersionServiceInfo(VersionServiceDto versionServiceDto);

    Boolean delVersionService(Integer id);

    Map<String, List<String>> getServiceList();
}
