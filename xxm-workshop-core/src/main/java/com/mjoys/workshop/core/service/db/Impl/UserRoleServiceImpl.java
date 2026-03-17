package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.mapper.UserRoleMapper;
import com.mjoys.workshop.core.service.db.IUserRoleService;
import com.mjoys.workshop.core.entity.UserRoleEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author EDY
* @description 针对表【t_user_role(用户角色关系表)】的数据库操作Service实现
* @createDate 2025-06-24 17:40:48
*/
@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRoleEntity>
    implements IUserRoleService {

    @Resource
    private UserRoleMapper userRoleMapper;
    /**
     * 添加用户角色关系
     * @param entity
     * @param roleIds
     */
    @Override
    public void addUserRoleInfo(UserEntity entity, List<Integer> roleIds) {

        List<UserRoleEntity> userRoleList = roleIds.stream()
                .map(roleId -> new UserRoleEntity()
                        .setUserId(entity.getId())
                        .setRoleId(roleId)
                        .setStatus(1)) // 若有状态字段可设置默认值
                .collect(Collectors.toList());
        //批量插入
        if (!userRoleList.isEmpty()) {
            this.saveBatch(userRoleList);
        }
    }

    @Override
    public List<Integer> getUserIdListByRoleId(Integer roleId) {
        List<Integer> userIdList=userRoleMapper.getUserIdListByRoleId(roleId);
        return userIdList;
    }

    @Override
    public List<Integer> getUserIds(Integer status) {
        if(status == 1){
            return Arrays.asList(8,9,18);
        } else if (status == 2 || status == 3) {
            return Arrays.asList(13);
        } else if (status == 4) {
            return userRoleMapper.selectUserIds();
        }else{
            return Collections.emptyList();
        }
    }

    /**
     * 移除用户角色关系
     */
    @Override
    public void delUserRoleInfo(Integer userId) {
        // 移除原先用户角色关系（直接删除）
        this.remove(new QueryWrapper<UserRoleEntity>().eq("user_id", userId));
    }
}




