package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.RoleDto;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.mjoys.workshop.core.service.biz.RoleManageService;
import com.mjoys.workshop.core.vo.RoleVo;
import com.mjoys.workshop.core.vo.UserVo;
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
    public MessageBeanT<List<UserVo>> getRoleUserList(@RequestParam("roleId") Integer roleId) {
        if(roleId==null){
            log.error("id不能为空");
            return MessageBeanT.fail("id不能为空");
        }
        RoleVo roleInfo = roleManageService.getRoleInfo(new RoleDto().setId(roleId));
        if (roleInfo == null){
            log.error("角色不存在");
            return MessageBeanT.fail("角色不存在");
        }
        List<UserVo> roleUserList = roleManageService.getRoleUserList(roleInfo.getId());
        return MessageBeanT.success(roleUserList);
    }
}
