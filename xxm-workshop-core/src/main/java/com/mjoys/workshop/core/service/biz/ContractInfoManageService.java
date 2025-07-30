package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.dto.ContractInfoDto;
import com.mjoys.workshop.core.entity.ContractInfoEntity;
import com.mjoys.workshop.core.service.db.IContractInfoService;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import com.mjoys.workshop.core.vo.ContractInfoVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContractInfoManageService {
    @Resource
    private IContractInfoService contractInfoService;

    public List<ContractInfoVo> getContractList(ContractInfoDto contractInfoDto) {
        List<ContractInfoEntity> list=contractInfoService.getContractList(contractInfoDto);
        if (list == null) return null;
        List<ContractInfoVo> voList = list.stream().map(ContractInfoEntity::toVo).collect(Collectors.toList());
        return voList;
    }

    public ContractInfoVo getContractInfo(ContractInfoDto contractInfoDto) {
        ContractInfoEntity  entity=contractInfoService.getContractInfo(contractInfoDto);
        if (entity == null) return null;
        return entity.toVo();
    }

    public Boolean addContractInfo(ContractInfoDto contractInfoDto) {
        return contractInfoService.save(contractInfoDto.toEntity());
    }

    public Boolean updateContractInfo(ContractInfoDto contractInfoDto) {
        return contractInfoService.updateById(contractInfoDto.toEntity());
    }

    public Boolean delContractInfo(ContractInfoDto contractInfoDto) {
        return contractInfoService.updateById(contractInfoDto.toEntity());
    }
}
