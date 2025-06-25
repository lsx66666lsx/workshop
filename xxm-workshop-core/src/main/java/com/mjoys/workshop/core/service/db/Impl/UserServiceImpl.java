package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.entity.UserRoleEntity;
import com.mjoys.workshop.core.mapper.UserMapper;
import com.mjoys.workshop.core.service.db.IUserService;
import com.mjoys.workshop.core.vo.UserVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserEntity> implements IUserService {
    @Resource
    private UserMapper userMapper;
    @Override
    public List<UserVo> getUserList(UserDto userDto) {
        Page<UserVo> page = new Page<>(userDto.getOffset(), userDto.getLimit());
        String[] orderByParts = userDto.getOrderBy().split("\\+");
        if(StringUtils.isNotBlank(userDto.getOrderBy()) && orderByParts.length>0&&!"asc".equals(orderByParts[0])&&!"desc".equals(orderByParts[0])){
            String column = orderByParts[0];
            boolean isAsc = false;
            if(orderByParts.length>1){
                isAsc = "asc".equalsIgnoreCase(orderByParts[1]);
            }

            page.addOrder(new OrderItem(column, isAsc));
        }else{
            page.addOrder(new OrderItem("created_time", false));
        }
        return userMapper.getUserList(page, userDto.toEntity()).getRecords();
    }

    @Override
    public UserEntity getUserInfo(UserDto userDto) {
        return userMapper.getUserInfo(userDto.toEntity());
    }

    @Override
    public void delUserInfo(Integer id) {
        this.update(new LambdaUpdateWrapper<UserEntity>()
                .eq(UserEntity::getId, id)
                .set(UserEntity::getStatus, -1));
    }
}
