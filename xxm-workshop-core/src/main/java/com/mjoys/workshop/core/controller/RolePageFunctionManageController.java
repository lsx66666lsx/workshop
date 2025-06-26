package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.service.biz.RolePageFunctionManageService;
import com.mjoys.workshop.core.vo.RolePageFunctionVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @GetMapping("/getRolePageFunctions/{role_id}")
    public MessageBeanT getRolePageFunctions(@PathVariable Integer role_id) {
        if (role_id==null){
            return MessageBeanT.fail("参数role_id不能为空");
        }
        List<RolePageFunctionVo> RolePageFunctionVoList =rolePageFunctionManageService.getRolePageFunctions(role_id);
        if (RolePageFunctionVoList == null||RolePageFunctionVoList.size()==0){
            return MessageBeanT.noData();
        }
        return MessageBeanT.success();
    }
}
