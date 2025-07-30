package com.mjoys.workshop.core.service.db;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.dto.ContractInfoDto;
import com.mjoys.workshop.core.entity.ContractInfoEntity;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_contract_info(合同信息表)】的数据库操作Service
* @createDate 2025-07-29 14:19:46
*/
public interface IContractInfoService extends IService<ContractInfoEntity> {

    List<ContractInfoEntity> getContractList(ContractInfoDto contractInfoDto);

    ContractInfoEntity getContractInfo(ContractInfoDto contractInfoDto);
}
