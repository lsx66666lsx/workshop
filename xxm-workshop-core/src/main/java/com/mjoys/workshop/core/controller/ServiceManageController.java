package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/service/manage")
public class ServiceManageController {

    /*@PostMapping("/getServiceList")
    public MessageBeanT getServiceList(@RequestBody ServiceDto serviceDto,
                                       @AuthenticationPrincipal MjoysUser mjoysUser) {

        return MessageBeanT.success();
    }*/
}
