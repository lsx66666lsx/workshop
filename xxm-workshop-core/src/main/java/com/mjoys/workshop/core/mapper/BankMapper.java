package com.mjoys.workshop.core.mapper;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.annotation.DataSource;
import com.mjoys.workshop.core.entity.ManageBankVO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface BankMapper {
    @Select("select id as bankNumber,contact as bankName from t_uac_account where status in(1,2)")
    List<ManageBankVO> getBankList();
}
