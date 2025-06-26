package com.mjoys.workshop.core.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mjoys.workshop.core.entity.RoleEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mjoys.workshop.core.vo.RoleVo;
import com.mjoys.workshop.core.vo.UserVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_role(角色表)】的数据库操作Mapper
* @createDate 2025-06-24 17:57:46
* @Entity com.mjoys.workshop.core.entity.Role
*/
public interface RoleMapper extends BaseMapper<RoleEntity> {

    //获取角色名称列表
    List<String> getRoleNameList();
    //获取单个角色信息
    RoleEntity getRoleInfo(@Param("roleEntity") RoleEntity roleEntity);
    //获取角色列表（条件查询，并按条件排序、分页）
    Page<RoleVo> getRoleList(@Param("page")Page<RoleVo> page, @Param("roleEntity")RoleEntity entity);
}




