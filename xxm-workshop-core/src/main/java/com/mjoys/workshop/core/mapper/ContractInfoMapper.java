package com.mjoys.workshop.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mjoys.workshop.core.entity.ContractInfoEntity;
import org.apache.ibatis.annotations.Param;

/**
* @author EDY
* @description 针对表【t_contract_info(合同信息表)】的数据库操作Mapper
* @createDate 2025-07-29 14:19:46
* @Entity com.mjoys.workshop.core.entity.ContractInfo
*/
public interface ContractInfoMapper extends BaseMapper<ContractInfoEntity> {

    ContractInfoEntity getContractInfo(@Param("entity") ContractInfoEntity entity);
}




