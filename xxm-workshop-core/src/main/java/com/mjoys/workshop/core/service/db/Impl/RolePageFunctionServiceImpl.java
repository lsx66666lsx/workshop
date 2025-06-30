package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.RolePageFunctionEntity;
import com.mjoys.workshop.core.mapper.RolePageFunctionMapper;
import com.mjoys.workshop.core.service.db.IRolePageFunctionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
* @author EDY
* @description 针对表【t_role_page_function(角色页面功能关系表)】的数据库操作Service实现
* @createDate 2025-06-26 14:01:57
*/
@Service
public class RolePageFunctionServiceImpl extends ServiceImpl<RolePageFunctionMapper, RolePageFunctionEntity>
    implements IRolePageFunctionService {
    @Resource
    private RolePageFunctionMapper rolePageFunctionMapper;
    @Override
    public List<RolePageFunctionEntity> getRolePageFunctions(Integer roleId) {
        return this.query().eq("role_id", roleId).list();
    }
}




