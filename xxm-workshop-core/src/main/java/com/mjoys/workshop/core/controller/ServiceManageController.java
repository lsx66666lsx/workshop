package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.entity.ServiceEntity;
import com.mjoys.workshop.core.service.biz.ServiceManageService;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.util.HarborClient;
import com.mjoys.workshop.core.vo.ServiceVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/service/manage")
public class ServiceManageController {
    @Resource
    private ServiceManageService serviceManageService;
    @Resource
    private IServiceInfoService serviceInfoService;

    @Resource
    private HarborClient harborClient;

    @PostMapping("/getServiceList")
    public MessageBeanT getServiceList(@RequestBody ServiceDto serviceDto,
                                       @AuthenticationPrincipal MjoysUser mjoysUser) {
        List<ServiceVo> volist =serviceManageService.getServiceList(serviceDto);
        return MessageBeanT.successWithCount(volist,serviceManageService.serviceCount());
    }

    @PostMapping("/addServiceInfo")
    public MessageBeanT addServiceInfo(@RequestBody ServiceDto serviceDto,
                                       @AuthenticationPrincipal MjoysUser mjoysUser) {
        //1、判断参数是否为空
        if(StringUtils.isAnyBlank(serviceDto.getServiceVersion(),serviceDto.getServiceType(),serviceDto.getServiceDescription())||serviceDto.getIsDbChanged()==null){
            log.error("参数不能为空");
            return MessageBeanT.fail("参数不能为空");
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
     * 删除服务信息
     * @param id
     * @param mjoysUser
     * @return
     */
    @GetMapping("/deleteServiceInfo")
    public MessageBeanT deleteServiceInfo(@RequestParam("id") Integer id,
                                         @AuthenticationPrincipal MjoysUser mjoysUser) {
        ServiceEntity serviceInfo = serviceInfoService.getById(id);
        if (serviceInfo == null){
            log.error("该服务不存在");
            return MessageBeanT.fail("该服务不存在");
        }
        if(StringUtils.isNotBlank(serviceInfo.getReferenceVersion())){
            log.error("该服务有引用版本，不能删除");
            return MessageBeanT.fail("该服务有引用版本，不能删除");
        }
        try {
            serviceInfoService.removeById(id);
            return MessageBeanT.success();
        }
        catch (Exception e) {
            log.error("删除服务失败", e);
            return MessageBeanT.fail("删除服务失败");
        }
    }

    /**
     * 获取所有服务类型
     * @return
     */
    @GetMapping("/getServiceType")
    public MessageBeanT getServiceType(@RequestParam(value = "projectName",defaultValue = "release") String projectName,
                                       @RequestParam(value = "pageSize",defaultValue = "100")   Integer pageSize,
                                       @RequestParam(value = "page",defaultValue = "1")        Integer page) {
        List<Map<String, String>> serviceType =
                harborClient.getServiceType(projectName, pageSize, page);
        List<String> name = serviceType.stream().map(service -> service.get("name"))
                .filter(Objects::nonNull)  // 过滤掉null值
                .map(ServiceName -> {
                    String[] parts = ServiceName.split("/");
                    return parts.length >= 2 ? parts[1] : parts[0];
                }).collect(Collectors.toList());
        return MessageBeanT.success(name);
    }

    /**
     * 更新服务信息
     */
    @PostMapping("/updateServiceInfo")
    public MessageBeanT updateServiceInfo(@RequestBody ServiceDto serviceDto,
                                          @AuthenticationPrincipal MjoysUser mjoysUser) {
        //1、判断参数是否为空
        if(StringUtils.isAnyBlank(serviceDto.getServiceVersion(),serviceDto.getServiceType(),serviceDto.getServiceDescription())
                ||serviceDto.getId()==null
                ||serviceDto.getIsDbChanged()==null){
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
        vo.setCreatedBy(serviceInfo.getCreatedBy());
        vo.setCreatedTime(serviceInfo.getCreatedTime());
        log.info("用户：{} 更新服务：{} 服务类型:{}", mjoysUser.getUsername(),serviceDto.getServiceVersion(),serviceDto.getServiceType());
        return MessageBeanT.success(vo);
    }
}
