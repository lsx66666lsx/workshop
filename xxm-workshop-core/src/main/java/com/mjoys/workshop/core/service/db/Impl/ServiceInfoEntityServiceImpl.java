package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.ServiceEntity;
import com.mjoys.workshop.core.mapper.ServiceInfoMapper;
import com.mjoys.workshop.core.service.db.ServiceInfoEntityService;
import org.springframework.stereotype.Service;

/**
* @author EDY
* @description 针对表【t_service_info(服务信息表)】的数据库操作Service实现
* @createDate 2025-07-08 16:42:12
*/
@Service
public class ServiceInfoEntityServiceImpl extends ServiceImpl<ServiceInfoMapper, ServiceEntity>
    implements ServiceInfoEntityService{

}




