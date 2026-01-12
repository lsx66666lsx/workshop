package com.mjoys.workshop.core.mapper;


import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.annotation.DataSource;
import com.mjoys.workshop.core.entity.BusinessVO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface BusinessMapper {

    @DataSource(BusinessConstants.DataSorce.DATASOURCE_NAME_SECOND)
    @Select("select id,business_name from t_company_business where company_user_id = #{id} and status = 1")
    List<BusinessVO> getBusiness(@Param("id") Integer id);
}
