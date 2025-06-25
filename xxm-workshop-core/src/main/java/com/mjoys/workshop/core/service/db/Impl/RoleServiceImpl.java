package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.mjoys.workshop.core.service.db.IRoleService;
import com.mjoys.workshop.core.mapper.RoleMapper;
import org.springframework.stereotype.Service;

/**
* @author EDY
* @description 针对表【t_role(角色表)】的数据库操作Service实现
* @createDate 2025-06-24 17:57:45
*/
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, RoleEntity>
    implements IRoleService {

    @Override
    public RoleEntity getRoleInfo(String roleName) {
        QueryWrapper<RoleEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role_name", roleName);
        return this.getOne(queryWrapper);
    }
}




