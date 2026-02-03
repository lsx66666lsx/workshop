package com.mjoys.workshop.core.service.biz;

import cn.hutool.core.bean.BeanUtil;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.ContractInfoDto;
import com.mjoys.workshop.core.entity.ContractInfoEntity;
import com.mjoys.workshop.core.entity.WorkOrderAttachment;
import com.mjoys.workshop.core.entity.WorkOrderDynamic;
import com.mjoys.workshop.core.mapper.BankInfoMapper;
import com.mjoys.workshop.core.service.db.IContractInfoService;
import com.mjoys.workshop.core.service.db.IWorkOrderAttachmentService;
import com.mjoys.workshop.core.service.db.IWorkOrderDynamicService;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import com.mjoys.workshop.core.vo.ContractInfoVo;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ContractInfoManageService {
    @Resource
    private IContractInfoService contractInfoService;
    @Autowired
    private IWorkOrderAttachmentService attachmentService;
    @Autowired
    private IWorkOrderDynamicService dynamicService;
    @Autowired
    private BankInfoMapper bankInfoMapper;

    public List<ContractInfoVo> getContractList(ContractInfoDto contractInfoDto) {
        List<ContractInfoEntity> list=contractInfoService.getContractList(contractInfoDto);
        if (list.isEmpty()) return new ArrayList<>();

        Map<Integer, String> collect = attachmentService.listByIds(list.stream()
                .map(ContractInfoEntity::getAttachmentId)
                .collect(Collectors.toList()))
                .stream()
                .collect(Collectors.toMap(WorkOrderAttachment::getId, WorkOrderAttachment::getFileName));
        return list.stream().map(contractInfoEntity ->{
            ContractInfoVo vo = BeanUtil.toBean(contractInfoEntity, ContractInfoVo.class);
            vo.setAttachmentName(collect.getOrDefault(vo.getAttachmentId(), ""));
            return vo;
        }).collect(Collectors.toList());
    }

    public ContractInfoVo getContractInfo(ContractInfoDto contractInfoDto) {
        ContractInfoEntity  entity=contractInfoService.getContractInfo(contractInfoDto);
        if (entity == null) return null;
        return entity.toVo();
    }

    @Transactional(rollbackFor = Exception.class)
    public Boolean addContractInfo(ContractInfoDto contractInfoDto) {
        if (contractInfoDto.getAttachmentId() != null){
            attachmentService.updateById(new WorkOrderAttachment().setId(contractInfoDto.getAttachmentId()).setStatus(BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE));
        }
        return contractInfoService.save(contractInfoDto.toEntity());
    }

    public Boolean updateContractInfo(ContractInfoDto contractInfoDto) {
        if (contractInfoDto.getAttachmentId() != null){
            attachmentService.updateById(new WorkOrderAttachment().setId(contractInfoDto.getAttachmentId()).setStatus(BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE));
        }
        return contractInfoService.updateById(contractInfoDto.toEntity());
    }

    public Boolean delContractInfo(ContractInfoDto contractInfoDto) {
        return contractInfoService.updateById(contractInfoDto.toEntity());
    }

    public int saveContractFileInfo(String username, String originalFileName, String targetFilePath, Integer bankId, int type) {
        WorkOrderAttachment attachment = new WorkOrderAttachment();
        attachmentService.save(attachment
                .setFileName(originalFileName)
                .setFilePath(targetFilePath)
                .setBankId(bankId)
                .setAttachmentType(type)
                .setStatus(BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_NOT_USE));

        dynamicService.save(new WorkOrderDynamic()
                .setBankId(bankId)
                .setAttachmentId(attachment.getId())
                .setOperateInfo(username + "上传了银行" + bankId + bankInfoMapper.selectById(bankId).getBankName() +"的合同附件" + originalFileName)
        );
        return attachment.getId();
    }
}
