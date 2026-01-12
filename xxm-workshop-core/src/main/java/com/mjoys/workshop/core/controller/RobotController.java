package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.annotation.DataSource;
import com.mjoys.workshop.core.config.mysql.DynamicDataSource;
import com.mjoys.workshop.core.service.biz.RobotManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/robot")
public class RobotController {
    @Autowired
    private RobotManageService robotManageService;
    @GetMapping("/getBankList")
    @DataSource(BusinessConstants.DataSorce.DATASOURCE_NAME_SECOND)
    public MessageBeanT getBankList(){
        return MessageBeanT.success(robotManageService.getBankList());
    }

    @GetMapping("/getBusiness")
    @DataSource(BusinessConstants.DataSorce.DATASOURCE_NAME_SECOND)
    public MessageBeanT getBusiness(@RequestParam("id")Integer id){
        if(id == null){
            return MessageBeanT.fail("参数不能为空");
        }
        return MessageBeanT.success(robotManageService.getBusiness(id));
    }
}
