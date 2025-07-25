package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.entity.ServiceEntity;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.vo.ServiceVo;
import com.mjoys.workshop.core.vo.UserVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ServiceManageService {
    @Resource
    private IServiceInfoService serviceInfoService;

    public List<ServiceVo> getServiceList(ServiceDto serviceDto) {
        return serviceInfoService.getServiceList(serviceDto);
    }

    /**
     * 添加服务信息
     * @param serviceDto
     * @return
     */
    public ServiceVo addServiceInfo(ServiceDto serviceDto) {
        ServiceVo serviceVo=serviceInfoService.addServiceInfo(serviceDto.toEntity());
        return serviceVo;
    }

    /**
     * 根据服务版本和类型是否唯一
     * @param serviceDto
     * @return
     */
    public ServiceVo getServiceInfo(ServiceDto serviceDto) {
        return serviceInfoService.getServiceInfo(new ServiceDto().setServiceVersion(serviceDto.getServiceVersion())
                .setServiceType(serviceDto.getServiceType()));
    }

    public List<String> getServiceType() {
        return serviceInfoService.getServiceType();
    }

    public ServiceVo getServiceById(Integer id) {
        ServiceEntity serviceEntity=serviceInfoService.getById(id);
        if (serviceEntity==null){
            return null;
        }
        return serviceEntity.toVo();
    }

    public ServiceVo updateServiceInfo(ServiceDto serviceDto) {
        return serviceInfoService.ServiceVo(serviceDto.toEntity());
    }

    public Long serviceCount(){
        return serviceInfoService.count();
    }
}
