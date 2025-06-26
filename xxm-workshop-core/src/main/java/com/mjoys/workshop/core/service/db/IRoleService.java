package com.mjoys.workshop.core.service.db;

import com.mjoys.workshop.core.dto.RoleDto;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.vo.RoleVo;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_role(角色表)】的数据库操作Service
* @createDate 2025-06-24 17:57:46
*/
public interface IRoleService extends IService<RoleEntity> {

    RoleEntity getRoleInfo(RoleDto roleDto);

    List<String> getRoleNameList();

    List<RoleVo> getRoleList(RoleDto roleDto);
}
