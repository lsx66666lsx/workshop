package com.mjoys.workshop.core.service.biz;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.dto.FileDto;
import com.mjoys.workshop.core.entity.*;
import com.mjoys.workshop.core.service.db.*;
import com.mjoys.workshop.core.vo.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BankInfoManageService {
    @Resource
    private IBankInfoService bankInfoService;

    @Resource
    private IUserService userService;
    @Resource
    private IFileService fileService;

    @Resource
    private IContactInfoService contactInfoService;
    @Resource
    private IContractInfoService contractInfoService;

    public BankResponse getBankBasicInfo(Integer id) {
        BankInfoVo bankInfo = bankInfoService.getBankInfo(new BankInfoDto().setId(id));
        List<FileEntity> fileList = fileService.getFileList(id);
        if (fileList == null) return new BankResponse().setBankInfoVo(bankInfo);
        List<FileVo> fileVoList = fileList.stream().map(FileEntity::toVo).collect(Collectors.toList());
        BankResponse bankResponse = new BankResponse().setBankInfoVo(bankInfo).setFileVoList(fileVoList);
        return bankResponse;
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
        //查询
        if (fileDtoList==null||fileDtoList.size()==0) return save;
        for (FileDto fileDto : fileDtoList){
            String extension = fileDto.getFileName().substring(fileDto.getFileName().lastIndexOf("."));
            fileDto.setBankId(bankInfoEntity.getId())
                    .setFileType( extension)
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
        if (fileDtoList==null|| fileDtoList.isEmpty()) return result;
        for (FileDto fileDto : fileDtoList){
            String extension = fileDto.getFileName().substring(fileDto.getFileName().lastIndexOf("."));
            fileDto.setBankId(bankInfoDto.getId())
                    .setFileType( extension)
                    .setStatus(BusinessConstants.File.ENABLED)
                    .setCreateBy(userName);
            boolean save1 = fileService.save(fileDto.toEntity());
            if (!save1) return false;
        }
        return result;
    }

    public List<BankDetailVo> getBankDetailList(BankInfoDto bankInfoDto) {
        List<BankDetailVo> voList =bankInfoService.getBankDetailList(bankInfoDto);
        for (BankDetailVo vo : voList){
            if (StringUtils.isBlank(vo.getContact())){
                ContactInfoEntity contactInfoEntity = contactInfoService.getOne(new QueryWrapper<ContactInfoEntity>()
                        .eq("bank_id",vo.getId())
                        .orderByDesc("created_time")
                        .last("LIMIT 1"));
                if (contactInfoEntity != null) {
                    vo.setContact(contactInfoEntity.getContact())
                            .setPhone(contactInfoEntity.getPhone())
                            .setAddress(contactInfoEntity.getAddress());
                }
            }
        }
        return voList;
    }

    @Transactional
    public void delBankInfo(Integer id) {
        bankInfoService.updateById(new BankInfoEntity().setId(id).setUseStatus(BusinessConstants.BankInfo.DISABLED));
        contactInfoService.update(new ContactInfoEntity().setStatus(BusinessConstants.ContactInfo.DISABLED),new QueryWrapper<ContactInfoEntity>().eq("bank_id",id));
        contractInfoService.update(new ContractInfoEntity().setStatus(BusinessConstants.ContractInfo.DISABLED),new QueryWrapper<ContractInfoEntity>().eq("bank_id",id));
        fileService.update(new FileEntity().setStatus(BusinessConstants.File.DISABLED),new QueryWrapper<FileEntity>().eq("bank_id",id));
    }

    public Long getBankCount(BankInfoDto bankInfoDto) {

        return bankInfoService.getBankCount(bankInfoDto);
    }

    public List<OrderBankVO> getBankIdAndNameList() {
        List<BankInfoEntity> bankList = bankInfoService.getBaseMapper().selectList(new QueryWrapper<BankInfoEntity>().select("id", "bank_name", "bank_number"));
        if(bankList == null){
            return Collections.emptyList();
        }
        return bankList.stream().map(bank -> new OrderBankVO().setBankId(bank.getId()).setBankName(bank.getBankName()).setBankNumber(bank.getBankNumber())).collect(Collectors.toList());
    }
}
