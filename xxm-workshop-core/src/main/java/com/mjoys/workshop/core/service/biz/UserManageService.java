package com.mjoys.workshop.core.service.biz;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.service.db.IRoleService;
import com.mjoys.workshop.core.service.db.IUserRoleService;
import com.mjoys.workshop.core.service.db.IUserService;
import com.mjoys.workshop.core.vo.OrderUserVO;
import com.mjoys.workshop.core.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserManageService {
    @Resource
    private IUserService userService;
    @Resource
    private IUserRoleService userRoleService;
    @Resource
    private IRoleService roleService;
    /**
     * 获取用户列表
     * @param userDto
     * @return
     */
    public List<UserVo> getUserList(UserDto userDto) {
        List<UserVo> userList = userService.getUserList(userDto);
        if (userList.isEmpty()) {
            return Collections.emptyList();
        }
        return userList;
    }

    public List<OrderUserVO> getUserIdAndNameList(){
        List<UserEntity> userList = userService.getBaseMapper().selectList(new QueryWrapper<UserEntity>().eq("status", BusinessConstants.UserStatus.ENABLED).select("id","name"));
        if (userList.isEmpty()) {
            return Collections.emptyList();
        }
        return userList.stream().map(user -> new OrderUserVO().setUserId(user.getId()).setUsername(user.getName())).collect(Collectors.toList());
    }

    /**
     * 添加用户信息
     * @param userDto
     * @return
     */
    @Transactional
    public UserVo save(UserDto userDto) {
        //dto转换为 entity，并存储数据
        UserEntity entity = userDto.toEntity();
        userService.save(entity);
        //2、获取新增用户的角色id，并进行记录用户角色关联关系
        userRoleService.addUserRoleInfo(entity,userDto.getRoleIds());
        //4、组装UserVO
        UserVo userVo = entity.toVo().setCreatedTime(entity.getCreatedTime()).setModifiedTime(entity.getModifiedTime());
        return userVo;
    }

    /**
     * 获取正常的用户信息,传入的参数就是条件信息
     * @param userDto
     * @return
     */
    public UserVo getUserInfo(UserDto userDto) {
        UserEntity user = userService.getUserInfo(userDto);
        return user==null?null:user.toVo();
    }
    /**
     * 更新用户和用户角色关联信息
     * @param userDto
     * @return
     */
    @Transactional
    public UserVo updateUserInfo(UserDto userDto) {
        //更新用户信息
        UserEntity entity = userDto.toEntity();
        userService.saveOrUpdate(entity);
        //删除原先用户角色信息
        userRoleService.delUserRoleInfo(entity.getId());
        //新增用户角色信息
        userRoleService.addUserRoleInfo(entity,userDto.getRoleIds());
        return entity.toVo();
    }
    /**
     * 删除用户信息
     * @param id
     */
    @Transactional
    public void delUserInfo(Integer id) {
        userService.delUserInfo(id);
        userRoleService.delUserRoleInfo(id);
    }
}
