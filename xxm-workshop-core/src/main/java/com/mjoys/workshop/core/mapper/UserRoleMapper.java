package com.mjoys.workshop.core.mapper;

import com.mjoys.workshop.core.entity.UserRoleEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


public interface UserRoleMapper extends BaseMapper<UserRoleEntity> {

    List<Integer> getUserIdListByRoleId(@Param("roleId")Integer roleId);

    @Select("select user_id from t_user_role where role_id in (2,3,4,5)")
    List<Integer> selectUserIds();
}




