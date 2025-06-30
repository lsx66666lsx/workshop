package com.mjoys.workshop.core.service.db;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.entity.RolePageFunctionEntity;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_role_page_function(角色页面功能关系表)】的数据库操作Service
* @createDate 2025-06-26 14:01:57
*/
public interface IRolePageFunctionService extends IService<RolePageFunctionEntity> {

    List<RolePageFunctionEntity> getRolePageFunctions(Integer roleId);

}
