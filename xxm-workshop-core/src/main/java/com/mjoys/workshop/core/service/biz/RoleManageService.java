package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.dto.RoleDto;
import com.mjoys.workshop.core.service.db.IRoleService;
import com.mjoys.workshop.core.vo.RoleVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
@Service
@Slf4j
public class RoleManageService {
    @Resource
    private IRoleService roleService;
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
}
