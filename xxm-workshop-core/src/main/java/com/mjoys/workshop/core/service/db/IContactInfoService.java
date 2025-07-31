package com.mjoys.workshop.core.service.db;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.dto.ContactInfoDto;
import com.mjoys.workshop.core.entity.ContactInfoEntity;
import com.mjoys.workshop.core.vo.BankDetailVo;
import com.mjoys.workshop.core.vo.ContactInfoVo;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_contact_info(联系人管理表)】的数据库操作Service
* @createDate 2025-07-29 14:19:34
*/
public interface IContactInfoService extends IService<ContactInfoEntity> {

    List<ContactInfoVo> getContactList(ContactInfoDto contactInfoDto);

    ContactInfoEntity getContactInfo(ContactInfoEntity contactInfoEntity);
}
