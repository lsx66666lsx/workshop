package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.ContactInfoDto;
import com.mjoys.workshop.core.entity.ContactInfoEntity;
import com.mjoys.workshop.core.service.db.IContactInfoService;
import com.mjoys.workshop.core.vo.BankDetailVo;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ContactInfoManageService {
    @Resource
    private IContactInfoService contactInfoService;
    public List<ContactInfoVo> getContactList(ContactInfoDto contactInfoDto) {
        return contactInfoService.getContactList(contactInfoDto);
    }

    public ContactInfoVo getContactInfo(ContactInfoDto contactInfoDto) {

        ContactInfoEntity contactInfoEntity =contactInfoService.getContactInfo(contactInfoDto.toEntity());
        if (contactInfoEntity == null) return null;
        return contactInfoEntity.toVo();
    }

    public Boolean addContactInfo(ContactInfoDto contactInfoDto) {
        return contactInfoService.save(contactInfoDto.toEntity());
    }

    public Boolean updateContactInfo(ContactInfoDto contactInfoDto) {
        return contactInfoService.updateById(contactInfoDto.toEntity());
    }

    public Boolean delContactInfo(Integer id) {
        return contactInfoService.updateById(new ContactInfoEntity().setId( id).setStatus(BusinessConstants.ContactInfo.DISABLED));
    }
}
