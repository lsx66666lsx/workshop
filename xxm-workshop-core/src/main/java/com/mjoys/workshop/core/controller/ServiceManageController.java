package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.service.biz.ServiceManageService;
import com.mjoys.workshop.core.vo.ServiceVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("/service/manage")
public class ServiceManageController {
    @Resource
    private ServiceManageService serviceManageService;


    @PostMapping("/getServiceList")
    public MessageBeanT getServiceList(@RequestBody ServiceDto serviceDto,
                                       @AuthenticationPrincipal MjoysUser mjoysUser) {
        List<ServiceVo> volist =serviceManageService.getServiceList(serviceDto);
        return MessageBeanT.success(volist);
    }

    @PostMapping("/addServiceInfo")
    public MessageBeanT addServiceInfo(@RequestBody ServiceDto serviceDto,
                                       @AuthenticationPrincipal MjoysUser mjoysUser) {
        //1、判断参数是否为空
        if(StringUtils.isAnyBlank(serviceDto.getServiceVersion(),serviceDto.getServiceType(),serviceDto.getServiceDescription())){
            log.error("服务版本、服务类型、服务描述不能为空");
            return MessageBeanT.fail("服务版本、服务类型、服务描述不能为空");
        }
        //2、判断服务版本、服务类型是否存在，保证数据的唯一性
        ServiceVo serviceInfo = serviceManageService.getServiceInfo(serviceDto);
        if (serviceInfo != null){
            log.error("该服务已存在");
            return MessageBeanT.fail("该服务已存在");
        }
        serviceDto.setCreatedBy(mjoysUser.getUsername());
        ServiceVo serviceVo =serviceManageService.addServiceInfo(serviceDto);
        log.info("用户：{} 添加服务：{} 服务类型:{}", mjoysUser.getUsername(),serviceDto.getServiceVersion(),serviceDto.getServiceType());
        return MessageBeanT.success(serviceVo);
    }

    /**
     * 获取所有服务类型
     * @return
     */
    @PostMapping("/getServiceType")
    public MessageBeanT getServiceType() {
        List<String> serviceTypeList =serviceManageService.getServiceType();
        return MessageBeanT.success(serviceTypeList);
    }

    /**
     * 更新服务信息
     */
    @PostMapping("/updateServiceInfo")
    public MessageBeanT updateServiceInfo(@RequestBody ServiceDto serviceDto,
                                          @AuthenticationPrincipal MjoysUser mjoysUser) {
        //1、判断参数是否为空
        if(StringUtils.isAnyBlank(serviceDto.getServiceVersion(),serviceDto.getServiceType(),serviceDto.getServiceDescription())||serviceDto.getId()==null){
            log.error("服务版本、服务类型、服务描述、Id不能为空");
            return MessageBeanT.fail("服务版本、服务类型、服务描述、Id不能为空");
        }
        ServiceVo serviceInfo = serviceManageService.getServiceById(serviceDto.getId());
        if (serviceInfo == null){
            log.error("该服务不存在");
            return MessageBeanT.fail("该服务不存在");
        }
        if (!Objects.equals(serviceInfo.getServiceVersion(), serviceDto.getServiceVersion()) ||
                !Objects.equals(serviceInfo.getServiceType(), serviceDto.getServiceType())) {
            return MessageBeanT.fail("服务版本、服务类型不能修改");
        }
        ServiceVo vo=serviceManageService.updateServiceInfo(serviceDto);
        vo.setCreateBy(serviceInfo.getCreateBy());
        vo.setCreatedTime(serviceInfo.getCreatedTime());
        log.info("用户：{} 更新服务：{} 服务类型:{}", mjoysUser.getUsername(),serviceDto.getServiceVersion(),serviceDto.getServiceType());
        return MessageBeanT.success(vo);
    }
}
