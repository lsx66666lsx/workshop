package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.ContactInfoEntity;
import com.mjoys.workshop.core.mapper.ContactInfoMapper;
import com.mjoys.workshop.core.service.db.IContactInfoService;
import org.springframework.stereotype.Service;

/**
* @author EDY
* @description 针对表【t_contact_info(联系人管理表)】的数据库操作Service实现
* @createDate 2025-07-29 14:19:33
*/
@Service
public class ContactInfoServiceImpl extends ServiceImpl<ContactInfoMapper, ContactInfoEntity>
    implements IContactInfoService {

}




