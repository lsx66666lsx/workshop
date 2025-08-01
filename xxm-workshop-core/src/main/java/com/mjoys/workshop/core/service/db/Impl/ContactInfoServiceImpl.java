package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.dto.ContactInfoDto;
import com.mjoys.workshop.core.entity.ContactInfoEntity;
import com.mjoys.workshop.core.mapper.ContactInfoMapper;
import com.mjoys.workshop.core.service.db.IContactInfoService;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import com.mjoys.workshop.utils.PageUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author EDY
* @description 针对表【t_contact_info(联系人管理表)】的数据库操作Service实现
* @createDate 2025-07-29 14:19:33
*/
@Service
public class ContactInfoServiceImpl extends ServiceImpl<ContactInfoMapper, ContactInfoEntity>
    implements IContactInfoService {

    @Resource
    private ContactInfoMapper contactInfoMapper;
    @Override
    public List<ContactInfoVo> getContactList(ContactInfoDto contactInfoDto) {
        QueryWrapper<ContactInfoEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("bank_id", contactInfoDto.getBankId());
        queryWrapper.ne("status", 0);
        Page<ContactInfoEntity> page = new Page<>(contactInfoDto.getPage(), contactInfoDto.getPageSize());
        List<ContactInfoEntity> records = contactInfoMapper.selectPage(page, queryWrapper).getRecords();
        List<ContactInfoVo> contactInfoVos = records.stream().map(ContactInfoEntity::toVo).collect(Collectors.toList());
        return contactInfoVos;
    }

    @Override
    public ContactInfoEntity getContactInfo(ContactInfoEntity contactInfoEntity) {
        return contactInfoMapper.getContactInfo(contactInfoEntity);
    }
}




