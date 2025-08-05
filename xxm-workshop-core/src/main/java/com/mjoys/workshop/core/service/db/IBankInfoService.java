package com.mjoys.workshop.core.service.db;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import com.mjoys.workshop.core.vo.BankDetailVo;
import com.mjoys.workshop.core.vo.BankInfoVo;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_bank_info(银行信息表)】的数据库操作Service
* @createDate 2025-07-29 14:19:22
*/
public interface IBankInfoService extends IService<BankInfoEntity> {

    public BankInfoVo getBankInfo(BankInfoDto bankInfoDto);

    List<BankDetailVo> getBankDetailList(BankInfoDto bankInfoDto);

    Long getBankCount(BankInfoDto bankInfoDto);
}
