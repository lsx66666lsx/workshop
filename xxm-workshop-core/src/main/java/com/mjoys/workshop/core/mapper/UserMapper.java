package com.mjoys.workshop.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.vo.UserVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper extends BaseMapper<UserEntity> {
    Page<UserVo> getUserList(@Param("page") Page<UserVo> page, @Param("userEntity") UserEntity userEntity);

    UserEntity getUserInfo(@Param("userEntity")UserEntity userEntity);

    UserVo getUserRoleInfo(@Param("userEntity")UserEntity userEntity);

    List<UserEntity> getUserInfoByIdList(@Param("list")List<Integer> userIdList);
}
