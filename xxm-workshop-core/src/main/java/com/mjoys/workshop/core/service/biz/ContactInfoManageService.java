package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.ContactInfoDto;
import com.mjoys.workshop.core.entity.ContactInfoEntity;
import com.mjoys.workshop.core.entity.WorkOrderDynamic;
import com.mjoys.workshop.core.mapper.BankInfoMapper;
import com.mjoys.workshop.core.mapper.BankMapper;
import com.mjoys.workshop.core.service.db.IContactInfoService;
import com.mjoys.workshop.core.service.db.IWorkOrderDynamicService;
import com.mjoys.workshop.core.vo.BankDetailVo;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ContactInfoManageService {
    @Resource
    private IContactInfoService contactInfoService;
    @Autowired
    private BankMapper bankMapper;
    @Autowired
    private BankInfoMapper bankInfoMapper;
    @Autowired
    private IWorkOrderDynamicService dynamicService;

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
        ContactInfoEntity oldEntity = contactInfoService.getById(contactInfoDto.getId());
        return contactInfoService.updateById(contactInfoDto.toEntity());
    }

    public Boolean delContactInfo(Integer id) {
        return contactInfoService.updateById(new ContactInfoEntity().setId( id).setStatus(BusinessConstants.ContactInfo.DISABLED));
    }

    public String generateUpdateLog(String userName, ContactInfoDto newContactInfo, ContactInfoEntity oldContactInfo) {
        StringBuilder logBuilder = new StringBuilder();
        logBuilder.append(userName).append("编辑了银行").append(newContactInfo.getBankId()).append(bankInfoMapper.selectById(newContactInfo.getBankId()).getBankName()).append("；")
                .append("联系人信息");
        int fieldCount = 1;
        //比较联系人名称
        if(!equals(newContactInfo.getContact(), oldContactInfo.getContact())){
            logBuilder.append("字段").append(fieldCount).append("联系人名称，从").append(oldContactInfo.getContact()).append("修改为").append(newContactInfo.getContact());
            fieldCount++;
        }
        //比较联系人电话
        if(!equals(newContactInfo.getPhone(), oldContactInfo.getPhone())){
            logBuilder.append("字段").append(fieldCount).append("联系人电话，从").append(oldContactInfo.getPhone()).append("修改为").append(newContactInfo.getPhone());
            fieldCount++;
        }
        //比较联系人地址
        if(!equals(newContactInfo.getAddress(), oldContactInfo.getAddress())){
            logBuilder.append("字段").append(fieldCount).append("联系人地址，从").append(oldContactInfo.getAddress()).append("修改为").append(newContactInfo.getAddress());
            fieldCount++;
        }
        //比较联系人说明
        if(!equals(newContactInfo.getComment(), oldContactInfo.getComment())){
            logBuilder.append("字段").append(fieldCount).append("联系人说明，从").append(oldContactInfo.getComment()).append("修改为").append(newContactInfo.getComment());
        }
        return logBuilder.toString();
    }

    /**
     * 比较两个对象是否相等，处理null值情况
     */
    private boolean equals(Object obj1, Object obj2) {
        if (obj1 == null && obj2 == null) {
            return true;
        }
        if (obj1 == null || obj2 == null) {
            return false;
        }
        return obj1.equals(obj2);
    }
}
