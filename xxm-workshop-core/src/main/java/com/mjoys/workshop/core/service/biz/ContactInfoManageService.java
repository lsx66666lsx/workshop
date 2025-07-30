package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.dto.ContactInfoDto;
import com.mjoys.workshop.core.service.db.IContactInfoService;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ContactInfoManageService {
    @Resource
    private IContactInfoService contactInfoService;
    public List<ContactInfoVo> getContactList() {
        return contactInfoService.getContactList();
    }
}
