package com.mjoys.workshop.core.service.db;

import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.vo.VersionServiceVo;

import java.util.List;
import java.util.Map;
import java.util.TreeSet;


public interface IVersionServiceInfoService extends IService<VersionServiceEntity> {

    void addBatchVersionServiceInfo(VersionServiceDto versionServiceDto);

    Boolean delVersionService(Integer id);

    Map<String, List<String>> getServiceList(Integer releaseVersionModule);

    Boolean batchUpdateVersionServiceInfo(List<VersionServiceEntity> versionServiceEntityList);

    List<VersionServiceVo> getVersionServiceInfo(Integer releaseVersionId);

    Boolean addBatchVersionServiceInfoList(List<VersionServiceEntity> list);

}
