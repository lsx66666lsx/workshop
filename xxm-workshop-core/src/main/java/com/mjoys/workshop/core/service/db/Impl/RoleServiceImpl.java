package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.dto.RoleDto;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.mjoys.workshop.core.service.db.IRoleService;
import com.mjoys.workshop.core.mapper.RoleMapper;
import com.mjoys.workshop.core.utils.PageUtils;
import com.mjoys.workshop.core.vo.RoleVo;
import com.mjoys.workshop.core.vo.UserVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
* @author EDY
* @description 针对表【t_role(角色表)】的数据库操作Service实现
* @createDate 2025-06-24 17:57:45
*/
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, RoleEntity>
    implements IRoleService {
    @Resource
    private RoleMapper roleMapper;

    @Override
    public RoleEntity getRoleInfo(RoleDto roleDto) {
        return roleMapper.getRoleInfo(roleDto.toEntity());
    }

    @Override
    public List<String> getRoleNameList() {
        return roleMapper.getRoleNameList();
    }

    @Override
    public List<RoleVo> getRoleList(RoleDto roleDto) {
        Page<RoleVo> page = new Page<>(roleDto.getOffset(), roleDto.getLimit());
        if(StringUtils.isNotBlank(roleDto.getOrderBy())){
            String[] orderByParts = roleDto.getOrderBy().split("\\+");
            OrderItem orderItem = PageUtils.getOrderItem(orderByParts);
            page.addOrder(orderItem);
        }else {
            page.addOrder(OrderItem.desc("created_time"));
        }
        return roleMapper.getRoleList(page, roleDto.toEntity()).getRecords();
    }
}




