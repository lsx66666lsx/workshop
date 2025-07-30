package com.mjoys.workshop.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mjoys.workshop.core.entity.ContactInfoEntity;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_contact_info(联系人管理表)】的数据库操作Mapper
* @createDate 2025-07-29 14:19:34
* @Entity com.mjoys.workshop.core.entity.ContactInfo
*/
public interface ContactInfoMapper extends BaseMapper<ContactInfoEntity> {

    ContactInfoEntity getContactInfo(@Param("entity") ContactInfoEntity contactInfoEntity);
}




