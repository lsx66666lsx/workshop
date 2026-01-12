package com.mjoys.workshop.core.mapper;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.annotation.DataSource;
import com.mjoys.workshop.core.entity.ManageBankVO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface BankMapper {
    @DataSource(BusinessConstants.DataSorce.DATASOURCE_NAME_SECOND)
    @Select("select id,contact from t_uac_account where status in(1,2)")
    List<ManageBankVO> getBankList();
}
