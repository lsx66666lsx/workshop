package com.mjoys.workshop.core.controller;


import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ContactInfoDto;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.service.biz.ContactInfoManageService;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/contact/manage")
public class ContactManageController  {
    @Resource
    private ContactInfoManageService contactInfoManageService;
    @PostMapping("/getContactList")
    public MessageBeanT<List<ContactInfoVo>> getContactList() {
        List<ContactInfoVo>  voList=contactInfoManageService.getContactList();

        return MessageBeanT.success(voList);
    }
}
