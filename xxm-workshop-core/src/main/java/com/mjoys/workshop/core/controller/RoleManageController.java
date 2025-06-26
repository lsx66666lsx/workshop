package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.dto.RoleDto;
import com.mjoys.workshop.core.service.biz.RoleManageService;
import com.mjoys.workshop.core.vo.RoleVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RequestMapping("/v1/role")
@RestController
@Slf4j
public class RoleManageController {

    @Resource
    private RoleManageService roleManageService;

    /**
     * 查询所有的角色名称列表
     * @return
     */
    @GetMapping("/getRoleNameList")
    public MessageBeanT<List<String>> getRoleNameList() {
        List<String> list = roleManageService.getRoleNameList();
        return MessageBeanT.success(list);
    }
    /**
     * 查询所有的角色列表
     * @return
     */
    @PostMapping("/getRoleList")
    public MessageBeanT<List<RoleVo>> getRoleList(@RequestBody RoleDto roleDto) {
        List<RoleVo> roleList=roleManageService.getRoleList(roleDto);
        return MessageBeanT.success(roleList);
    }
    //TODO查询角色的页面权限
}
