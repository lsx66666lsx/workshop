package com.mjoys.workshop.core.service.biz;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.dto.FileDto;
import com.mjoys.workshop.core.entity.*;
import com.mjoys.workshop.core.service.db.*;
import com.mjoys.workshop.core.vo.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class BankInfoManageService {
    private static final Logger log = LoggerFactory.getLogger(BankInfoManageService.class);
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
    @Autowired
    private IWorkOrderDynamicService dynamicService;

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
        dynamicService.save(new WorkOrderDynamic().setBankId(bankInfoEntity.getId()).setOperateInfo(userName + "创建了银行" + bankInfoEntity.getId() + " " + bankInfoEntity.getBankName()));
        return save;
    }

    @Transactional
    public Boolean updateBankInfo(BankInfoDto bankInfoDto, List<FileDto> fileDtoList, String userName) {
        // 获取原银行信息
        BankInfoEntity oldEntity = bankInfoService.getById(bankInfoDto.getId());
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
        // 生成并记录日志
        dynamicService.save(new WorkOrderDynamic().setBankId(bankInfoDto.getId()).setOperateInfo(generateUpdateLog(userName, bankInfoDto, oldEntity)));
        return result;
    }
    
    /**
     * 生成银行信息更新日志
     */
    private String generateUpdateLog(String userName, BankInfoDto newBankInfo, BankInfoEntity oldBankInfo) {
        StringBuilder logBuilder = new StringBuilder();
        logBuilder.append(userName).append("编辑了银行").append(newBankInfo.getId()).append(" ").append(newBankInfo.getBankName());
        
        int fieldCount = 0;

        // 比较银行名称
        if (!equals(newBankInfo.getBankName(), oldBankInfo.getBankName())) {
            fieldCount++;
            logBuilder.append(";编辑字段").append(fieldCount).append("银行名称，从").append(oldBankInfo.getBankName()).append("修改为").append(newBankInfo.getBankName());
        }
        //人员id
        Set<Integer> userIdSet = new HashSet<>();

        userIdSet.add(Integer.valueOf(newBankInfo.getAreaDirectorId()));
        userIdSet.add(Integer.valueOf(newBankInfo.getOperationManagerId()));
        userIdSet.add(Integer.valueOf(oldBankInfo.getAreaDirectorId()));
        userIdSet.add(Integer.valueOf(oldBankInfo.getOperationManagerId()));

        List<UserEntity> userEntities = userService.listByIds(userIdSet);
        Map<Integer, String> userEntityMap = userEntities.stream().collect(Collectors.toMap(UserEntity::getId, UserEntity::getName));
        // 比较大区负责人ID
        if (!equals(newBankInfo.getAreaDirectorId(), oldBankInfo.getAreaDirectorId())) {
            fieldCount++;
            logBuilder.append(";编辑字段")
                    .append(fieldCount).append("大区负责人从")
                    .append(userEntityMap.getOrDefault(Integer.valueOf(oldBankInfo.getAreaDirectorId()), ""))
                    .append("修改为").append(userEntityMap.getOrDefault(Integer.valueOf(newBankInfo.getAreaDirectorId()), ""));
        }
        
        // 比较运营经理ID
        if (!equals(newBankInfo.getOperationManagerId(), oldBankInfo.getOperationManagerId())) {
            fieldCount++;
            logBuilder.append(";编辑字段")
                    .append(fieldCount).append("运营经理，从")
                    .append(userEntityMap.getOrDefault(Integer.valueOf(oldBankInfo.getOperationManagerId()), ""))
                    .append("修改为").append(userEntityMap.getOrDefault(Integer.valueOf(newBankInfo.getOperationManagerId()), ""));
        }
        
        // 比较备注信息
        if (!equals(newBankInfo.getComment(), oldBankInfo.getComment())) {
            fieldCount++;
            logBuilder.append(";编辑字段").append(fieldCount).append("备注信息，从").append(oldBankInfo.getComment()).append("修改为").append(newBankInfo.getComment());
        }

        // 比较发布版本
        if (!equals(newBankInfo.getReleaseVersion(), oldBankInfo.getReleaseVersion())) {
            fieldCount++;
            logBuilder.append(";编辑字段").append(fieldCount).append("发布版本，从").append(oldBankInfo.getReleaseVersion()).append("修改为").append(newBankInfo.getReleaseVersion());
        }
        
        // 比较是否部署智能质检
        if (!equals(newBankInfo.getIsDeploySmart(), oldBankInfo.getIsDeploySmart())) {
            fieldCount++;
            logBuilder.append(";编辑字段").append(fieldCount).append("是否部署智能质检，从").append(oldBankInfo.getIsDeploySmart() == 1 ? "是" : "否").append("修改为").append(newBankInfo.getIsDeploySmart() == 1 ? "是" : "否");
        }
        
        return logBuilder.toString();
    }
    
    /**
     * 比较两个对象是否相等，处理null值情况
     */
    private boolean equals(Object obj1, Object obj2) {
        if (obj1 == null && obj2 == null) {
            return true;
        }
        if (obj1 == null || obj2 == null) {
            return false;
        }
        return obj1.equals(obj2);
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
