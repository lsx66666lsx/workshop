package com.mjoys.workshop.core.mapper;

import com.mjoys.workshop.core.entity.UserRoleEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface UserRoleMapper extends BaseMapper<UserRoleEntity> {

    List<Integer> getUserIdListByRoleId(@Param("roleId")Integer roleId);
}




