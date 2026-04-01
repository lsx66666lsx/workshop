package com.mjoys.workshop.core.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mjoys.workshop.core.entity.ReleaseVersionEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_version_info(版本管理表)】的数据库操作Mapper
* @createDate 2025-07-09 14:49:25
* @Entity generator.domain.VersionInfo
*/
public interface VersionInfoMapper extends BaseMapper<ReleaseVersionEntity> {

    IPage<ReleaseVersionVo> getReleaseVersionList(@Param("page") Page<ReleaseVersionVo> page, @Param("entity") ReleaseVersionEntity entity);

    ReleaseVersionEntity getReleaseInfoByVersion(@Param("entity")ReleaseVersionEntity entity);

    List<String> getReleaseVersion(@Param("status") Integer status, @Param("releaseVersionModule") Integer releaseVersionModule);
}




