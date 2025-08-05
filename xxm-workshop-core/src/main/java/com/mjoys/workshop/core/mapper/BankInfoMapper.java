package com.mjoys.workshop.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import com.mjoys.workshop.core.vo.BankDetailVo;
import com.mjoys.workshop.core.vo.BankInfoVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_bank_info(银行信息表)】的数据库操作Mapper
* @createDate 2025-07-29 14:19:22
* @Entity com.mjoys.workshop.core.entity.BankInfo
*/
public interface BankInfoMapper extends BaseMapper<BankInfoEntity> {

    BankInfoEntity getBankInfo(@Param("entity") BankInfoEntity entity);

    List<BankDetailVo> getBankDetailList(@Param("page") Page page, @Param("entity") BankInfoEntity entity);

    Long getBankCount(@Param("entity")BankInfoEntity entity);
}




