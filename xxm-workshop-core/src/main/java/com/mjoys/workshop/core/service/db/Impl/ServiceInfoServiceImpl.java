package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.entity.ServiceEntity;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.mjoys.workshop.core.mapper.ServiceInfoMapper;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.utils.PageUtils;
import com.mjoys.workshop.core.vo.ServiceVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
* @author EDY
* @description 针对表【t_service_info(服务信息表)】的数据库操作Service实现
* @createDate 2025-07-08 16:42:12
*/
@Service
public class ServiceInfoServiceImpl extends ServiceImpl<ServiceInfoMapper, ServiceEntity>
    implements IServiceInfoService {

    @Resource
    private ServiceInfoMapper serviceInfoMapper;
    /**
     * 根据条件获取服务列表
     * @param serviceDto
     * @return
     */
    @Override
    public List<ServiceVo> getServiceList(ServiceDto serviceDto) {
        Page<ServiceVo> page = new Page<>(serviceDto.getOffset(), serviceDto.getLimit());
        if(StringUtils.isNotBlank(serviceDto.getOrderBy())){
            String[] orderByParts = serviceDto.getOrderBy().split("\\+");
            OrderItem orderItem = PageUtils.getOrderItem(orderByParts);
            page.addOrder(orderItem);
        }else {
            page.addOrder(OrderItem.desc("created_time"));
        }
        return serviceInfoMapper.getServiceList(page,serviceDto.toEntity()).getRecords();
    }
    /**
     * 获取单个服务信息
     * @param serviceDto
     * @return
     */
    @Override
    public ServiceVo getServiceInfo(ServiceDto serviceDto) {
        ServiceEntity serviceEntity=serviceInfoMapper.getServiceInfo(serviceDto.toEntity());
        if(serviceEntity==null){
            return null;
        }
        return serviceEntity.toVo();
    }

    /**
     * 添加服务信息
     * @param entity
     * @return
     */
    @Override
    public ServiceVo addServiceInfo(ServiceEntity entity) {
        this.save(entity);
        return entity.toVo();
    }
    /**
     * 获取所有的服务类型
     * @return
     */
    @Override
    public List<String> getServiceType() {
        List<String> list = serviceInfoMapper.getServiceType();
        return list;
    }

    @Override
    public ServiceVo ServiceVo(ServiceEntity entity) {
        this.updateById(entity);
        return entity.toVo();
    }
    @Override
    public List<ServiceVo> batchGetServiceInfo(Map<String, String> map) {
        /*List<ServiceEntity>  list= serviceInfoMapper.batchGetServiceInfo(map);
        return list.stream().map(ServiceEntity::toVo).collect(Collectors.toList());*/
        return null;
    }

    @Override
    public Boolean batchUpdateServiceInfo(String releaseVersion, List<VersionServiceEntity> versionServiceEntityList) {
        return serviceInfoMapper.batchUpdateServiceInfo(releaseVersion,versionServiceEntityList);
    }
}




