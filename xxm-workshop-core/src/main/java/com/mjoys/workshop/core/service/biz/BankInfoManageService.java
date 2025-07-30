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
import java.util.List;

@Service
public class BankInfoManageService {
    @Resource
    private IBankInfoService bankInfoService;

    @Resource
    private IFileService fileService;

    public BankInfoVo getBankDetailInfo(Integer id) {
        BankInfoVo bankInfo = bankInfoService.getBankInfo(new BankInfoDto().setId(id));
        List<String> fileNames = fileService.getFileNames(id);
        return bankInfo.setFileNameList(fileNames);
    }

    /**
     * 获取单条银行信息
     * @param bankInfoDto
     * @return
     */
    public BankInfoVo getBankInfo(BankInfoDto bankInfoDto) {
        return bankInfoService.getBankInfo(bankInfoDto);
    }

    @Transactional
    public Boolean addBankInfo(BankInfoDto bankInfoDto, List<FileDto> fileDtoList, String userName) {
        BankInfoEntity bankInfoEntity = bankInfoDto.toEntity();
        boolean save = bankInfoService.save(bankInfoEntity);
        for (FileDto fileDto : fileDtoList){
            fileDto.setBankId(bankInfoEntity.getId())
                    .setStatus(BusinessConstants.File.ENABLED)
                    .setCreateBy(userName);
            boolean save1 = fileService.save(fileDto.toEntity());
            if (!save1) return false;
        }
        return save;
    }

    @Transactional
    public Boolean updateBankInfo(BankInfoDto bankInfoDto, List<FileDto> fileDtoList, String userName) {
        boolean result = bankInfoService.updateById(bankInfoDto.toEntity());
        fileService.delByBankId(bankInfoDto.getId());
        for (FileDto fileDto : fileDtoList){
            fileDto.setBankId(bankInfoDto.getId())
                    .setStatus(BusinessConstants.File.ENABLED)
                    .setCreateBy(userName);
            boolean save1 = fileService.save(fileDto.toEntity());
            if (!save1) return false;
        }
        return result;
    }
}
