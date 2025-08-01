package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.dto.ContractInfoDto;
import com.mjoys.workshop.core.entity.ContactInfoEntity;
import com.mjoys.workshop.core.entity.ContractInfoEntity;
import com.mjoys.workshop.core.mapper.ContractInfoMapper;
import com.mjoys.workshop.core.service.db.IContractInfoService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
* @author EDY
* @description 针对表【t_contract_info(合同信息表)】的数据库操作Service实现
* @createDate 2025-07-29 14:19:46
*/
@Service
public class ContractInfoServiceImpl extends ServiceImpl<ContractInfoMapper, ContractInfoEntity>
    implements IContractInfoService {
    @Resource
    private ContractInfoMapper contractInfoMapper;

    @Override
    public List<ContractInfoEntity> getContractList(ContractInfoDto contractInfoDto) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("bank_id", contractInfoDto.getBankId());
        queryWrapper.eq("status", 1);
        Page<ContractInfoEntity> page = new Page<>(contractInfoDto.getPage(), contractInfoDto.getPageSize());
        return contractInfoMapper.selectPage(page, queryWrapper).getRecords();
    }

    @Override
    public ContractInfoEntity getContractInfo(ContractInfoDto contractInfoDto) {
        return contractInfoMapper.getContractInfo(contractInfoDto.toEntity());
    }
}




