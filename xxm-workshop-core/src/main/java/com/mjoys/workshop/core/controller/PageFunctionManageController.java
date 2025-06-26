package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.service.biz.PageFunctionManageService;
import com.mjoys.workshop.core.vo.PageFunctionVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/v1/pageFunction")
public class PageFunctionManageController {
    @Resource
    private PageFunctionManageService pageFunctionManageService;
    /**
     * 获取所有页面功能
     * @return
     */
    @GetMapping("/GetPageFunctions")
    public MessageBeanT getPageFunctions() {
        List<PageFunctionVo> FunctionList =pageFunctionManageService.getPageFunctions();
        if (FunctionList == null||FunctionList.size()==0){
            return MessageBeanT.noData();
        }
        return MessageBeanT.success(FunctionList);
    }
}
