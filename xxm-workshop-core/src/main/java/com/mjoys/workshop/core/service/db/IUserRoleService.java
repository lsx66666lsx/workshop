package com.mjoys.workshop.core.service.db;

import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.entity.UserRoleEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_user_role(用户角色关系表)】的数据库操作Service
* @createDate 2025-06-24 17:40:48
*/
public interface IUserRoleService extends IService<UserRoleEntity> {

    void delUserRoleInfo(Integer userId);
    void addUserRoleInfo(UserEntity entity, List<Integer> roleIds);

    List<Integer> getUserIdListByRoleId(Integer roleId);

    List<Integer> getUserIds(Integer status);
}
