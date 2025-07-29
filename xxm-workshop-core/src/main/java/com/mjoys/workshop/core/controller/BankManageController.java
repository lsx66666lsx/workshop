package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.dto.BankRequest;
import com.mjoys.workshop.core.dto.FileDto;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import com.mjoys.workshop.core.service.biz.BankInfoManageService;
import com.mjoys.workshop.core.vo.BankInfoVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Slf4j
@RestController
@RequestMapping("/bank/manage")
public class BankManageController {

    @Resource
    private BankInfoManageService bankInfoManageService;

    @PostMapping("/addBankInfo")
    public MessageBeanT addBankInfo(@RequestBody BankRequest bankRequest,
                                    @AuthenticationPrincipal MjoysUser mjoysUser) {
        BankInfoDto bankInfoDto = bankRequest.getBankInfoDto();
        if(StringUtils.isBlank(bankInfoDto.getBankNumber())||StringUtils.isBlank(bankInfoDto.getBankName())||
                StringUtils.isBlank(bankInfoDto.getAreaDirector())||StringUtils.isBlank(bankInfoDto.getOperationManager())||
                bankInfoDto.getOperationStatus()== null || StringUtils.isBlank(bankInfoDto.getReleaseVersion())){
            log.error("参数中存在null值");
            return MessageBeanT.fail("参数中存在null值");
        }
        BankInfoVo bankInfoVo=bankInfoManageService.getBankInfo(new BankInfoDto().
                setBankNumber(bankInfoDto.getBankNumber()).
                setUseStatus(BusinessConstants.BankInfo.ENABLED));
        if (bankInfoVo!=null){
            log.error("该银行已存在");
            return MessageBeanT.fail("该银行已存在");
        }
        Boolean result = bankInfoManageService.addBankInfo(bankInfoDto.setUseStatus(BusinessConstants.BankInfo.ENABLED).
                setCreatedBy(mjoysUser.getUsername()).
                setUpdateBy(mjoysUser.getUsername()), bankRequest.getFileDto().setCreateBy(mjoysUser.getUsername()));
        log.info("用户{}添加银行信息成功{}", mjoysUser.getUsername(), bankInfoDto.getBankName());
        return result?MessageBeanT.success():MessageBeanT.fail();
    }
}
