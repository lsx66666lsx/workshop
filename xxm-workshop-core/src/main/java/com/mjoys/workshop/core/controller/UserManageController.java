package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.common.enums.CodeEnum;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.service.biz.UserManageService;
import com.mjoys.workshop.core.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RequestMapping("/v1/user")
@RestController
@Slf4j
public class UserManageController {
    @Resource
    private UserManageService userManageService;
    /**
     * 获取用户列表
     * @param userDto
     * @return
     */
    @PostMapping("/getUserList")
    public MessageBeanT<List<UserVo>> getUserList(@RequestBody UserDto userDto){

        List<UserVo> userList = userManageService.getUserList(userDto);
        return MessageBeanT.success(userList);
    }
    /**
     * 新增用户信息
     * @param userDto
     * @return
     */
    @PostMapping("/addUserInfo")
    public MessageBeanT addUserInfo(@RequestBody UserDto userDto){
        if(StringUtils.isAnyBlank(userDto.getUser(),userDto.getPassword(),userDto.getName())
                ||userDto.getRoleIds()==null){
            return MessageBeanT.fail(CodeEnum.NODATA.getCode(),"参数存在空值");
        }
        UserVo userInfo = userManageService.getUserInfo(new UserDto().setUser(userDto.getUser()));
        if(userInfo!=null){
            return MessageBeanT.fail(CodeEnum.DUPLICATE_NAME.getCode(),CodeEnum.DUPLICATE_NAME.getDesc());
        }
        userDto.setStatus(1);
        //添加用户信息
        UserVo save = userManageService.save(userDto);
        //TODO:待登录模块弄完，添加操作人的信息
        log.info("用户：{} 新增用户：{} ", userDto.getUser(),userDto.getUser());
        return MessageBeanT.success(save);
    }
    /**
     * 修改用户信息
     * UserDto.user 不能修改
     * @param userDto
     * @return
     */
    @PostMapping("/updateUserInfo")
    public MessageBeanT updateUserInfo(@RequestBody UserDto userDto){
        if(StringUtils.isAnyBlank(userDto.getUser(),userDto.getPassword(),userDto.getName())
                ||userDto.getRoleIds()==null){
            return MessageBeanT.fail(CodeEnum.NODATA.getCode(),"参数存在空值");
        }
        UserVo uservo = userManageService.getUserInfo(new UserDto().setUser(userDto.getUser()));
        if (uservo == null){
            return MessageBeanT.fail(CodeEnum.DUPLICATE_NAME.getCode(),"用户不存在");
        }
        userDto.setId(uservo.getId());
        userDto.setCreatedTime(uservo.getCreatedTime());
        UserVo vo = userManageService.updateUserInfo(userDto);
        //TODO:待登录模块弄完，添加操作人的信息
        log.info("用户：{} 修改用户：{} ", userDto.getUser(),userDto.getUser());
        return MessageBeanT.success(vo);
    }

    @GetMapping("/delUser/{id}")
    public MessageBeanT delUser(@PathVariable Integer id){
        UserVo uservo = userManageService.getUserInfo(new UserDto().setId(id));
        if(id== null&&uservo==null){
            return MessageBeanT.fail(CodeEnum.NODATA.getCode(),"参数存在空值");
        }
        userManageService.delUserInfo(id);
        //TODO:待登录模块弄完，添加操作人的信息
        log.info("用户：{} 删除用户：{} ", id,uservo.getUser());
        return MessageBeanT.success();
    }
}
