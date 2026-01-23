package com.mjoys.workshop.core.mapper;


import com.mjoys.workshop.core.entity.BusinessVO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface BusinessMapper {
    @Select("select id,business_name from t_company_business where company_user_id = #{id} and status = 1")
    List<BusinessVO> getBusiness(@Param("id") Integer id);

    @Select("select business_name from t_company_business where id = #{bizId}")
    String getBizName(Integer bizId);
}
