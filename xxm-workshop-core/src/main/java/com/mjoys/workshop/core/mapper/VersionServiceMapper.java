package com.mjoys.workshop.core.mapper;

import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/**
* @author EDY
* @description 针对表【t_version_service(版本服务表)】的数据库操作Mapper
* @createDate 2025-07-09 16:19:50
* @Entity generator.domain.VersionService
*/
public interface VersionServiceMapper extends BaseMapper<VersionServiceEntity> {

    void addBatchVersionServiceInfo(@Param("entity")VersionServiceEntity versionServiceEntity);

    List<VersionServiceEntity> getServiceList(@Param("releaseVersionModule") Integer releaseVersionModule);

    Boolean batchUpdateVersionServiceInfo(@Param("list") List<VersionServiceEntity> versionServiceEntityList);
}




