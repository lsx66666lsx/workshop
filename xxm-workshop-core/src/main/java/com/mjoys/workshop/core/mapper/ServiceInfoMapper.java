package com.mjoys.workshop.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mjoys.workshop.core.entity.ServiceEntity;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.mjoys.workshop.core.vo.ServiceVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface ServiceInfoMapper extends BaseMapper<ServiceEntity> {

    IPage<ServiceVo> getServiceList(@Param("page")Page<ServiceVo> page,@Param("serviceEntity") ServiceEntity entity);

    ServiceEntity getServiceInfo(@Param("serviceEntity")ServiceEntity entity);

    List<String> getServiceType();

    Boolean batchUpdateServiceInfo(@Param("releaseVersion") String releaseVersion,
                                   @Param("list") List<VersionServiceEntity> versionServiceEntityList);
}




