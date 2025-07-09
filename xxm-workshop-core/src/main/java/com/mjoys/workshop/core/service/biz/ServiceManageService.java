package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.vo.ServiceVo;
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
}
