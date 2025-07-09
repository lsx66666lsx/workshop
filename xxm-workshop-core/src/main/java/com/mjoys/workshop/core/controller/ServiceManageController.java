package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.service.biz.ServiceManageService;
import com.mjoys.workshop.core.vo.ServiceVo;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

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
}
