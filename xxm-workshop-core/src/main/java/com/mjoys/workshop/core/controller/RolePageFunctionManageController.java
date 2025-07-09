package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.service.biz.RolePageFunctionManageService;
import com.mjoys.workshop.core.vo.RolePageFunctionVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/v1/rolePageFunction")
public class RolePageFunctionManageController {
    @Resource
    private RolePageFunctionManageService rolePageFunctionManageService;
    /**
     * 获取角色页面功能关系列表
     * @return
     */
    @GetMapping("/getRolePageFunctions")
    public MessageBeanT getRolePageFunctions(@RequestParam Integer roleId) {
        if (roleId==null){
            log.info("参数roleId不能为空");
            return MessageBeanT.fail("参数roleId不能为空");
        }
        List<RolePageFunctionVo> RolePageFunctionVoList =rolePageFunctionManageService.getRolePageFunctions(roleId);
        if (RolePageFunctionVoList == null||RolePageFunctionVoList.size()==0){
            return MessageBeanT.noData();
        }
        return MessageBeanT.success(RolePageFunctionVoList);
    }
}
