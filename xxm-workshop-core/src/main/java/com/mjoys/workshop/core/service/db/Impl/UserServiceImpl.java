package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.mapper.UserMapper;
import com.mjoys.workshop.core.service.db.IUserService;
import com.mjoys.workshop.utils.PageUtils;
import com.mjoys.workshop.core.vo.UserVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserEntity> implements IUserService {
    @Resource
    private UserMapper userMapper;
    @Override
    public List<UserVo> getUserList(UserDto userDto) {
        Page<UserVo> page = new Page<>(userDto.getPage(), userDto.getPageSize());
        if(StringUtils.isNotBlank(userDto.getOrderBy())){
            String[] orderByParts = userDto.getOrderBy().split("\\+");
            OrderItem orderItem = PageUtils.getOrderItem(orderByParts);
            page.addOrder(orderItem);
        }else {
            page.addOrder(OrderItem.desc("created_time"));
        }

        return userMapper.getUserList(page, userDto.toEntity()).getRecords();
    }
    @Override
    public UserVo getUserRoleInfo(UserDto userDto){
        return userMapper.getUserRoleInfo(userDto.toEntity());
    }

    @Override
    public UserEntity getUserInfo(UserDto userDto) {
        return userMapper.getUserInfo(userDto.toEntity());
    }

    @Override
    public void delUserInfo(Integer id) {
        this.update(new LambdaUpdateWrapper<UserEntity>()
                .eq(UserEntity::getId, id)
                .set(UserEntity::getStatus, BusinessConstants.UserStatus.DELETED));
    }

    @Override
    public List<UserEntity> getUserInfoByIdList(List<Integer> userIdList) {
        List<UserEntity> userInfoList = userMapper.getUserInfoByIdList(userIdList);
        return userInfoList;
    }
}
