package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.dto.RoleDto;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.service.db.IRoleService;
import com.mjoys.workshop.core.service.db.IUserRoleService;
import com.mjoys.workshop.core.service.db.IUserService;
import com.mjoys.workshop.core.vo.RoleVo;
import com.mjoys.workshop.core.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class RoleManageService {
    @Resource
    private IRoleService roleService;
    @Resource
    private IUserRoleService userRoleService;
    @Resource
    private IUserService userService;
    public List<String> getRoleNameList(){
        return roleService.getRoleNameList();
    }

    public List<RoleVo> getRoleList(RoleDto roleDto) {
        List<RoleVo> roleList = roleService.getRoleList(roleDto);
        if (roleList.isEmpty()) {
            return Collections.emptyList();
        }
        return roleList;

    }
    public RoleVo getRoleInfo(RoleDto roleDto) {
        RoleVo roleInfo = roleService.getRoleInfo(roleDto).toVo();
        if (roleInfo == null) {
            return null;
        }
        return roleInfo;
}

    public List<UserVo> getRoleUserList(Integer roleId) {
        List<Integer> userIdList=userRoleService.getUserIdListByRoleId(roleId);
        if (userIdList.isEmpty()) {
            return Collections.emptyList();
        }
        List<UserEntity> list =userService.getUserInfoByIdList(userIdList);
        List<UserVo> voList = list.stream().map(userEntity -> userEntity.toVo()).collect(Collectors.toList());
        return voList;
    }
}
