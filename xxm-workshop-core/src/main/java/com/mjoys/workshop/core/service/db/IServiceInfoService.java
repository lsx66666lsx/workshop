package com.mjoys.workshop.core.service.db;

import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.entity.ServiceEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.mjoys.workshop.core.vo.ServiceVo;

import java.util.List;
import java.util.Map;

/**
* @author EDY
* @description 针对表【t_service_info(服务信息表)】的数据库操作Service
* @createDate 2025-07-08 16:42:12
*/
public interface IServiceInfoService extends IService<ServiceEntity> {

    List<ServiceVo> getServiceList(ServiceDto serviceDto);

    ServiceVo getServiceInfo(ServiceDto serviceDto);

    ServiceVo addServiceInfo(ServiceEntity entity);

    List<String> getServiceType();

    ServiceVo ServiceVo(ServiceEntity entity);

    List<ServiceVo> batchGetServiceInfo(Map<String, String> map);

    Boolean batchUpdateServiceInfo(String releaseVersion, List<VersionServiceEntity> versionServiceEntityList);
}
