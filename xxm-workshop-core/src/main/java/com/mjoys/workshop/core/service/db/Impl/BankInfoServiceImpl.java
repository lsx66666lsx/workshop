package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import com.mjoys.workshop.core.mapper.BankInfoMapper;
import com.mjoys.workshop.core.service.db.IBankInfoService;
import org.springframework.stereotype.Service;

/**
* @author EDY
* @description 针对表【t_bank_info(银行信息表)】的数据库操作Service实现
* @createDate 2025-07-29 14:19:22
*/
@Service
public class BankInfoServiceImpl extends ServiceImpl<BankInfoMapper, BankInfoEntity>
    implements IBankInfoService {

}




