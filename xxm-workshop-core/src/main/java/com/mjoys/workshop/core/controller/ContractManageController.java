package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ContractInfoDto;
import com.mjoys.workshop.core.service.biz.ContractInfoManageService;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import com.mjoys.workshop.core.vo.ContractInfoVo;
import com.sun.org.apache.xpath.internal.operations.Bool;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/contract/manage")
public class ContractManageController {
    @Resource
    private ContractInfoManageService contractInfoManageService;
    /**
     * 获取合同列表
     * @return
     */
    @PostMapping("/getContractList")
    public MessageBeanT<List<ContractInfoVo>> getContractList(@RequestBody ContractInfoDto contractInfoDto) {
        List<ContractInfoVo>  voList= contractInfoManageService.getContractList(contractInfoDto);
        return MessageBeanT.success(voList);
    }
    /**
     * 添加合同信息
     * @param contractInfoDto
     * @return
     */
    @PostMapping("/addContractInfo")
    public MessageBeanT addContractInfo(@RequestBody ContractInfoDto contractInfoDto,
                                        @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (!JudgeParam(contractInfoDto)){
            log.info("参数中存在null值");
            return MessageBeanT.fail("参数中存在null值");
        }
        if (contractInfoDto.getContractStartDate().after(contractInfoDto.getContractEndDate())){
            log.info("合同开始和结束时间不规范");
            return MessageBeanT.fail("合同开始和结束时间不规范");
        }
        ContractInfoVo contractInfo = contractInfoManageService.getContractInfo(new ContractInfoDto().setContractNumber(contractInfoDto.getContractNumber()).setStatus(BusinessConstants.ContractInfo.ENABLED));
        if (contractInfo != null){
            log.info("该合同已存在");
            return MessageBeanT.fail("该合同已存在");
        }
        contractInfoDto.setCreatedBy(mjoysUser.getUsername()).setUpdateBy(mjoysUser.getUsername()).setStatus(BusinessConstants.ContractInfo.ENABLED);
        Boolean result = contractInfoManageService.addContractInfo(contractInfoDto);
        log.info("用户{}添加合同{}成功", mjoysUser.getUsername(), contractInfoDto.getContractNumber());
        return result?MessageBeanT.success():MessageBeanT.fail();
    }

    /**
     * 更新合同信息
     * @param contractInfoDto
     * @return
     */
    @PostMapping("/updateContractInfo")
    public MessageBeanT updateContractInfo(@RequestBody ContractInfoDto contractInfoDto,
                                           @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (!JudgeParam(contractInfoDto)){
            log.info("参数中存在null值");
            return MessageBeanT.fail("参数中存在null值");
        }
        ContractInfoVo contractInfo = contractInfoManageService.getContractInfo(new ContractInfoDto().setContractNumber(contractInfoDto.getContractNumber()).setStatus(BusinessConstants.ContractInfo.ENABLED));
        if (contractInfo == null){
            log.info("该合同不存在");
            return MessageBeanT.fail("该合同不存在");
        }
        contractInfoDto.setUpdateBy(mjoysUser.getUsername());
        Boolean result =contractInfoManageService.updateContractInfo(contractInfoDto);
        log.info("用户{}修改合同{}成功", mjoysUser.getUsername(), contractInfo.getContractNumber());
        return result?MessageBeanT.success():MessageBeanT.fail();
    }
    /**
     * 删除合同信息（逻辑删除）
     * @param contractInfoDto
     * @return
     */
    @PostMapping("/delContractInfo")
    public MessageBeanT delContractInfo(@RequestBody ContractInfoDto contractInfoDto,
                                        @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (contractInfoDto.getId() == null) {
            log.error("参数中存在null值");
            return MessageBeanT.fail("参数中存在null值");
        }
        ContractInfoVo contractInfo = contractInfoManageService.getContractInfo(new ContractInfoDto().setId(contractInfoDto.getId()).setStatus(BusinessConstants.ContractInfo.ENABLED));
        if (contractInfo == null) {
            log.error("该合同不存在");
            return MessageBeanT.fail("该合同不存在");
        }
        contractInfoDto.setStatus(BusinessConstants.ContractInfo.DISABLED).setUpdateBy(mjoysUser.getUsername());
        Boolean result=contractInfoManageService.delContractInfo(contractInfoDto);
        log.info("用户{}删除合同{}成功",mjoysUser.getUsername(),contractInfo.getContractNumber());
        return result?MessageBeanT.success():MessageBeanT.fail();
    }
    public Boolean JudgeParam(ContractInfoDto contractInfoDto){
        //对合同的参数进行校验
        if (contractInfoDto.getBankId()==null|| StringUtils.isAnyBlank(contractInfoDto.getContractNumber(),contractInfoDto.getContractName(),contractInfoDto.getContractParty())||
        contractInfoDto.getContractSignDate()==null||StringUtils.isAnyBlank(contractInfoDto.getSettlementMode(),contractInfoDto.getAmountMode(),contractInfoDto.getSettlementFrequency(),contractInfoDto.getBusinessTerms(),contractInfoDto.getWarrantyInfo())||
        contractInfoDto.getActualAmount()==null||contractInfoDto.getSignTarget()==null||contractInfoDto.getServiceStartDate()==null||contractInfoDto.getContractStartDate()==null||contractInfoDto.getContractEndDate()==null||contractInfoDto.getRobotCount()==null||contractInfoDto.getIsArchived()==null)
            return false;
        return true;
    }
}
