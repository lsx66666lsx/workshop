package com.mjoys.workshop.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import org.apache.ibatis.annotations.Param;

/**
* @author EDY
* @description 针对表【t_bank_info(银行信息表)】的数据库操作Mapper
* @createDate 2025-07-29 14:19:22
* @Entity com.mjoys.workshop.core.entity.BankInfo
*/
public interface BankInfoMapper extends BaseMapper<BankInfoEntity> {

    BankInfoEntity getBankInfo(@Param("entity") BankInfoEntity entity);
}




