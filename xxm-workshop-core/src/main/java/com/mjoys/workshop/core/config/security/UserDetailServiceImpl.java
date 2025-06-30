package com.mjoys.workshop.core.config.security;



import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.mjoys.workshop.core.entity.RolePageFunctionEntity;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.entity.UserRoleEntity;
import com.mjoys.workshop.core.service.db.IRolePageFunctionService;
import com.mjoys.workshop.core.service.db.IRoleService;
import com.mjoys.workshop.core.service.db.IUserRoleService;
import com.mjoys.workshop.core.service.db.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.redisson.api.RAtomicLong;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;


@Slf4j
@Component
public class UserDetailServiceImpl implements UserDetailsService {

    private static final List<GrantedAuthority> AUTHORITIES;


    @Autowired
    private RedissonClient redissonClient;

    @Resource
    private IUserService userService;
    @Resource
    private IUserRoleService userRoleService;
    @Resource
    private IRolePageFunctionService rolePageFunctionService;

    public static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    static {
        AUTHORITIES =  new ArrayList<>();
        AUTHORITIES.add(new SimpleGrantedAuthority("USER"));
    }


    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        //1、通过mybatis-plus使用用户名查询用户信息
        UserEntity userEntity = userService.getUserInfo(new UserDto().setName(userName));
//        check_login_file_limit(userName);
        if (userEntity != null) {
            //2、通过user中的userId在user_role表中用户角色信息
            List<UserRoleEntity> userRoleEntities = userRoleService.list(new QueryWrapper<UserRoleEntity>().eq("user_id", userEntity.getId()));
            //3、使用Stream获取roleId的集合
            List<Integer> roleIds = userRoleEntities.stream().map(UserRoleEntity::getRoleId).collect(Collectors.toList());
            if (roleIds.size()==0){
                throw new UsernameNotFoundException("该用户不存在");
            }
            //4、通过roleId在t_role_page_function表中获取角色的权限信息Id，然后通过权限Id获取权限信息（api_patterns）
            List<RolePageFunctionEntity> rolePageFunctionEntities = rolePageFunctionService.list(new QueryWrapper<RolePageFunctionEntity>().in("role_id", roleIds));
            List<Integer> FunctionIdlist = rolePageFunctionEntities.stream().map(RolePageFunctionEntity::getPageFunctionId).collect(Collectors.toList());

            //5、添加默认路径（addDefaultUrl（(api_patterns)））

            //6.配置MjoysUser的账号、密码、id、用户状态、手机号、邮箱
            MjoysUser user = new MjoysUser(userEntity.getUser(), userEntity.getPassword(), AUTHORITIES,
                    userEntity.getId(), userEntity.getStatus());

            user.setRoles(roleIds);
            user.setFunctionIdList(FunctionIdlist);
            return user;
        } else {
            throw new UsernameNotFoundException("该用户不存在");
        }
    }


    private void check_login_file_limit(String user_name) {
        long attempt;
        LocalDateTime dateTime;
        try {
            RAtomicLong rAtomicLong = redissonClient.getAtomicLong(BusinessConstants.login.check_login_limit_attempt_redis_pre + user_name);
            RBucket<String> rBucket = redissonClient.getBucket(BusinessConstants.login.check_login_limit_time_redis_pre + user_name);
            attempt = rAtomicLong.get();
            String time = rBucket.get();
            if (Strings.isBlank(time)) return;
            dateTime = LocalDateTime.parse(time, dateTimeFormatter);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return;
        }
        //判断登录失败次数和在上次登录失败  是否在  当前时间的前一分钟内
        if (attempt == 5 && dateTime.isAfter(LocalDateTime.now().plusMinutes(-1))) {
            log.info("用户：{} 登录失败次数达到5次，请1分钟后重试", user_name);
            throw new UsernameNotFoundException("密码连续错误5次，请1分钟后重试");
//            throw OAuth2Exception.create(OAuth2Exception.ACCESS_DENIED, "密码连续错误5次，请1分钟后重试");
        }
        if (attempt == 6 && dateTime.isAfter(LocalDateTime.now().plusMinutes(-5))) {
            log.info("用户：{} 登录失败次数达到6次，请5分钟后重试", user_name);
            throw new UsernameNotFoundException("密码连续错误6次，请5分钟后重试");
//            throw OAuth2Exception.create(OAuth2Exception.ACCESS_DENIED, "密码连续错误6次，请5分钟后重试");
        }
        if (attempt == 7 && dateTime.isAfter(LocalDateTime.now().plusMinutes(-10))) {
            log.info("用户：{} 登录失败次数达到7次，请10分钟后重试", user_name);
            throw new UsernameNotFoundException("密码连续错误7次，请10分钟后重试");
//            throw OAuth2Exception.create(OAuth2Exception.ACCESS_DENIED, "密码连续错误7次，请10分钟后重试");
        }
        if (attempt == 8 && dateTime.isAfter(LocalDateTime.now().plusMinutes(-30))) {
            log.info("用户：{} 登录失败次数达到8次，请30分钟后重试", user_name);
            throw new UsernameNotFoundException("密码连续错误8次，请30分钟后重试");
//            throw OAuth2Exception.create(OAuth2Exception.ACCESS_DENIED, "密码连续错误8次，请30分钟后重试");
        }
        if (attempt == 9 && dateTime.isAfter(LocalDateTime.now().plusMinutes(-60))) {
            log.info("用户：{} 登录失败次数达到9次，请1小时后重试", user_name);
            throw new UsernameNotFoundException("密码连续错误9次，请1小时后重试");
//            throw OAuth2Exception.create(OAuth2Exception.ACCESS_DENIED, "密码连续错误9次，请1小时后重试");
        }
        if (attempt >= 10 && dateTime.isAfter(LocalDateTime.now().plusDays(-1))) {
            log.info("用户：{} 登录失败次数达到10次，请1天后重试", user_name);
            throw new UsernameNotFoundException("密码连续错误10次，请1天后重试");
//            throw OAuth2Exception.create(OAuth2Exception.ACCESS_DENIED, "密码连续错误" + attempt + "次，请1天后重试");
        }

    }
}
