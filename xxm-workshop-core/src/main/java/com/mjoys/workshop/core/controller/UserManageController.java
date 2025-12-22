package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.common.enums.CodeEnum;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.service.biz.UserManageService;
import com.mjoys.workshop.core.vo.OrderUserVO;
import com.mjoys.workshop.core.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/v1/user")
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
    public MessageBeanT addUserInfo(@RequestBody UserDto userDto,
                                    @AuthenticationPrincipal MjoysUser mjoysUser){
        if(StringUtils.isAnyBlank(userDto.getUser(),userDto.getPassword(),userDto.getName())
                || CollectionUtils.isEmpty(userDto.getRoleIds())){
            return MessageBeanT.fail(CodeEnum.NODATA.getCode(),"参数存在空值");
        }
        UserVo userInfo = userManageService.getUserInfo(new UserDto().setUser(userDto.getUser()));
        if(userInfo!=null){
            return MessageBeanT.fail(CodeEnum.DUPLICATE_NAME.getCode(),CodeEnum.DUPLICATE_NAME.getDesc());
        }
        userDto.setStatus(1);
        //添加用户信息
        UserVo save = userManageService.save(userDto);
        log.info("用户：{} 新增用户：{} ", mjoysUser.getUsername(),userDto.getUser());
        return MessageBeanT.success(save);
    }
    /**
     * 修改用户信息
     * UserDto.user 不能修改
     * @param userDto
     * @return
     */
    @PostMapping("/updateUserInfo")
    public MessageBeanT updateUserInfo(@RequestBody UserDto userDto,
                                       @AuthenticationPrincipal MjoysUser mjoysUser){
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
        log.info("用户：{} 修改用户：{} ", mjoysUser.getUsername(),userDto.getUser());
        return MessageBeanT.success(vo);
    }

    @GetMapping("/delUser")
    public MessageBeanT delUser(@RequestParam Integer id,
                                @AuthenticationPrincipal MjoysUser mjoysUser){
        UserVo uservo = userManageService.getUserInfo(new UserDto().setId(id));
        if(id== null&&uservo==null){
            return MessageBeanT.fail(CodeEnum.NODATA.getCode(),"参数存在空值");
        }
        userManageService.delUserInfo(id);
        log.info("用户：{} 删除用户：{} ", mjoysUser.getUsername(),uservo.getUser());
        return MessageBeanT.success();
    }

    /**
     * 查询用户id/名称集合
     */
    @GetMapping("/getUserIdAndName")
    public MessageBeanT getUserIdAndName(){
        return MessageBeanT.success(userManageService.getUserIdAndNameList());
    }
}
