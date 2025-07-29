package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.RoleDto;
import com.mjoys.workshop.core.service.biz.RoleManageService;
import com.mjoys.workshop.core.vo.RoleVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
    public MessageBeanT<List<String>> getRoleNameList(@AuthenticationPrincipal MjoysUser mjoysUser) {
        List<String> list = roleManageService.getRoleNameList();
        return MessageBeanT.success(list);
    }
    /**
     * 查询角色列表
     * @return
     */
    @PostMapping("/getRoleList")
    public MessageBeanT<List<RoleVo>> getRoleList(@RequestBody RoleDto roleDto) {
        List<RoleVo> roleList=roleManageService.getRoleList(roleDto);
        return MessageBeanT.success(roleList);
    }

    /**
     * 查询指定角色对应的用户列表
     */
    @GetMapping("/getRoleUserList")
    public MessageBeanT<List<String>> getRoleUserList(@RequestParam("roleName") String roleName) {
        if(StringUtils.isBlank(roleName)){
            log.error("角色名称不能为空");
            return MessageBeanT.fail("角色名称不能为空");
        }
        RoleVo roleInfo = roleManageService.getRoleInfo(new RoleDto().setRoleName(roleName));
        if (roleInfo == null){
            log.error("角色不存在");
            return MessageBeanT.fail("角色不存在");
        }
        List<String> roleList=roleManageService.getRoleUserList(roleInfo.getId());
        return MessageBeanT.success(roleList);
    }
}
