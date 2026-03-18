package com.mjoys.workshop.core.controller;


import cn.hutool.core.bean.BeanUtil;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ContactInfoDto;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.entity.ContactInfoEntity;
import com.mjoys.workshop.core.entity.WorkOrderDynamic;
import com.mjoys.workshop.core.mapper.BankInfoMapper;
import com.mjoys.workshop.core.service.biz.ContactInfoManageService;
import com.mjoys.workshop.core.service.db.IWorkOrderDynamicService;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/contact/manage")
public class ContactManageController  {
    @Resource
    private ContactInfoManageService contactInfoManageService;
    @Autowired
    private IWorkOrderDynamicService dynamicService;
    @Autowired
    private BankInfoMapper bankInfoMapper;
    /**
     * 获取联系人列表
     * @return
     */
    @PostMapping("/getContactList")
    public MessageBeanT<List<ContactInfoVo>> getContactList(@RequestBody ContactInfoDto contactInfoDto) {
        List<ContactInfoVo>  voList=contactInfoManageService.getContactList(contactInfoDto);
        return MessageBeanT.success(voList);
    }

    /**
     * 添加联系人
     * @param contactInfoDto
     * @return
     */
    @PostMapping("/addContactInfo")
    public MessageBeanT addContactInfo(@RequestBody ContactInfoDto contactInfoDto,
                                       @AuthenticationPrincipal MjoysUser mjoysUser) {
        Integer bankId = contactInfoDto.getBankId();
        if(bankId==null|| StringUtils.isBlank(contactInfoDto.getContact()) ||StringUtils.isBlank(contactInfoDto.getPhone())||
                StringUtils.isBlank(contactInfoDto.getAddress())||StringUtils.isBlank(contactInfoDto.getAddressInfo())||StringUtils.isBlank(contactInfoDto.getDepartment())){
            log.error("参数中存在null值");
            return MessageBeanT.fail("参数中存在null值");
        }
        ContactInfoVo contactInfo = contactInfoManageService.getContactInfo(new ContactInfoDto()
                .setBankId(bankId)
                .setContact(contactInfoDto.getContact()));
        if (contactInfo != null){
            log.error("联系人已存在");
            return MessageBeanT.fail("联系人已存在");
        }
        contactInfoDto.setCreatedBy(mjoysUser.getUsername());
        contactInfoDto.setStatus(BusinessConstants.ContactInfo.ENABLED);
        Boolean result=contactInfoManageService.addContactInfo(contactInfoDto);
        log.info("用户{}添加联系人{}成功",mjoysUser.getUsername(),contactInfoDto.getContact());
        dynamicService.save(new WorkOrderDynamic()
                .setBankId(bankId)
                .setOperateInfo(mjoysUser.getUsername() + "创建了银行" + bankId + " " + bankInfoMapper.selectById(bankId).getBankName() + "的联系人" + contactInfoDto.getContact() + " " + contactInfoDto.getPhone()));
        return result?MessageBeanT.success():MessageBeanT.fail();
    }

    @PostMapping("/updateContactInfo")
    public MessageBeanT updateContactInfo(@RequestBody ContactInfoDto contactInfoDto,
                                          @AuthenticationPrincipal MjoysUser mjoysUser) {
        if(contactInfoDto.getBankId()==null|| StringUtils.isBlank(contactInfoDto.getContact()) ||StringUtils.isBlank(contactInfoDto.getPhone())||
                StringUtils.isBlank(contactInfoDto.getAddress())||StringUtils.isBlank(contactInfoDto.getAddressInfo())){
            log.error("参数中存在null值");
            return MessageBeanT.fail("参数中存在null值");
        }
        ContactInfoVo contactInfo = contactInfoManageService.getContactInfo(new ContactInfoDto()
                .setId(contactInfoDto.getId())
                .setBankId(contactInfoDto.getBankId()));
        if (contactInfo == null||contactInfo.getStatus()==BusinessConstants.ContactInfo.DISABLED){
            log.error("联系人不存在");
            return MessageBeanT.fail("联系人不存在");
        }
        Boolean result=contactInfoManageService.updateContactInfo(contactInfoDto);
        log.info("用户{}更新联系人{}成功",mjoysUser.getUsername(),contactInfoDto.getContact());
        dynamicService.save(new WorkOrderDynamic()
                .setBankId(contactInfoDto.getBankId())
                .setOperateInfo(contactInfoManageService.generateUpdateLog(mjoysUser.getUsername(), contactInfoDto, BeanUtil.toBean(contactInfo, ContactInfoEntity.class))));
        return result?MessageBeanT.success():MessageBeanT.fail();
    }
    @GetMapping("/delContactInfo")
    public MessageBeanT deleteContactInfo(@RequestParam("id") Integer id,
                                         @AuthenticationPrincipal MjoysUser mjoysUser) {
        if(id==null){
            log.error("id为null");
            return MessageBeanT.fail("id为null");
        }
        ContactInfoVo contactInfo = contactInfoManageService.getContactInfo(new ContactInfoDto().setId(id));
        if (contactInfo == null){
            log.error("联系人不存在");
            return MessageBeanT.fail("联系人不存在");
        }
        Boolean result=contactInfoManageService.delContactInfo(id);
        log.info("用户{}删除联系人{}成功",mjoysUser.getUsername(),contactInfo.getContact());
        dynamicService.save(new WorkOrderDynamic()
                .setBankId(contactInfo.getBankId())
                .setOperateInfo(mjoysUser.getUsername() + "删除了银行" + contactInfo.getBankId() + " " + bankInfoMapper.selectById(contactInfo.getBankId()).getBankName() + "的联系人" + contactInfo.getContact()));
        return result?MessageBeanT.success():MessageBeanT.fail();
    }
    @PostMapping("/defaultContact")
    public MessageBeanT<ContactInfoVo> getContactInfo(@RequestBody ContactInfoDto contactInfoDto,
                                                      @AuthenticationPrincipal MjoysUser mjoysUser) {
        if(contactInfoDto.getId()==null||contactInfoDto.getBankId()==null){
            log.error("参数中存在null值");
            return MessageBeanT.fail("参数中存在null值");
        }
        ContactInfoVo contactInfo = contactInfoManageService.getContactInfo(new ContactInfoDto().setBankId(contactInfoDto.getBankId())
                .setStatus(BusinessConstants.ContactInfo.DEFAULT));
        if (contactInfo != null){
            contactInfoManageService.updateContactInfo(new ContactInfoDto().setId(contactInfo.getId()).
                    setStatus(BusinessConstants.ContactInfo.ENABLED));
        }
        Boolean result = contactInfoManageService.updateContactInfo(new ContactInfoDto().setId(contactInfoDto.getId()).
                setStatus(BusinessConstants.ContactInfo.DEFAULT));
        log.info("用户{}设置联系人{}为默认联系人成功",mjoysUser.getUsername(),contactInfoDto.getContact());
        dynamicService.save(new WorkOrderDynamic()
                .setBankId(contactInfoDto.getBankId())
                .setOperateInfo(mjoysUser.getUsername() + "编辑了银行" + contactInfoDto.getBankId() + " " + bankInfoMapper.selectById(contactInfoDto.getBankId()).getBankName() + "默认联系人" + contactInfoDto.getContact()));
        return result?MessageBeanT.success():MessageBeanT.fail();
    }
}
