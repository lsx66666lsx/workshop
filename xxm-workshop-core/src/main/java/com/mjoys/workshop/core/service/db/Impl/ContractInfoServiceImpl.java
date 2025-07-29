package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.ContractInfoEntity;
import com.mjoys.workshop.core.mapper.ContractInfoMapper;
import com.mjoys.workshop.core.service.db.IContractInfoService;
import org.springframework.stereotype.Service;

/**
* @author EDY
* @description 针对表【t_contract_info(合同信息表)】的数据库操作Service实现
* @createDate 2025-07-29 14:19:46
*/
@Service
public class ContractInfoServiceImpl extends ServiceImpl<ContractInfoMapper, ContractInfoEntity>
    implements IContractInfoService {

}




