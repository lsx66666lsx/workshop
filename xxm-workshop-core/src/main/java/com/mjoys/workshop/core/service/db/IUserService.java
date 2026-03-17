package com.mjoys.workshop.core.service.db;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.vo.UserVo;

import java.util.List;

public interface IUserService extends IService<UserEntity> {

    List<UserVo> getUserList(UserDto userDto);

    UserVo getUserRoleInfo(UserDto userDto);

    UserEntity getUserInfo(UserDto userDto);

    void delUserInfo(Integer id);

    List<UserEntity> getUserInfoByIdList(List<Integer> userIdList);

}
