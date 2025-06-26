package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.entity.RolePageFunctionEntity;
import com.mjoys.workshop.core.service.db.IRolePageFunctionService;
import com.mjoys.workshop.core.vo.RolePageFunctionVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RolePageFunctionManageService {
    @Resource
    private IRolePageFunctionService rolePageFunctionService;
    public List<RolePageFunctionVo> getRolePageFunctions(Integer roleId) {
        List<RolePageFunctionEntity> rolePageFunctionEntities=rolePageFunctionService.getRolePageFunctions(roleId);
        return rolePageFunctionEntities.stream().map(RolePageFunctionEntity::toVo).collect(Collectors.toList());
    }
}
