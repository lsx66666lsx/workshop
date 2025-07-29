package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.dto.FileDto;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import com.mjoys.workshop.core.service.db.IBankInfoService;
import com.mjoys.workshop.core.service.db.IFileService;
import com.mjoys.workshop.core.vo.BankInfoVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Service
public class BankInfoManageService {
    @Resource
    private IBankInfoService bankInfoService;

    @Resource
    private IFileService fileService;


    public BankInfoVo getBankInfo(BankInfoDto bankInfoDto) {
        return bankInfoService.getBankInfo(bankInfoDto);
    }

    @Transactional
    public Boolean addBankInfo(BankInfoDto bankInfoDto, FileDto fileDto) {
        BankInfoEntity bankInfoEntity = bankInfoDto.toEntity();
        boolean save = bankInfoService.save(bankInfoEntity);
        fileDto.setBankId(bankInfoEntity.getId())
                .setStatus(BusinessConstants.File.ENABLED);
        boolean save1 = fileService.save(fileDto.toEntity());
        return save&&save1;
    }
}
