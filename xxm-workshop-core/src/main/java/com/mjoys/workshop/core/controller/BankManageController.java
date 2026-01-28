package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.dto.request.BankRequest;
import com.mjoys.workshop.core.entity.WorkOrderDynamic;
import com.mjoys.workshop.core.service.biz.BankInfoManageService;
import com.mjoys.workshop.core.service.db.IWorkOrderDynamicService;
import com.mjoys.workshop.core.vo.BankDetailVo;
import com.mjoys.workshop.core.vo.BankInfoVo;
import com.mjoys.workshop.core.vo.BankResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/bank/manage")
public class BankManageController {
    @Resource
    private BankInfoManageService bankInfoManageService;
    @Autowired
    private IWorkOrderDynamicService dynamicService;

    @PostMapping("/getBankDetailList")
    public MessageBeanT<List<BankDetailVo>> getBankDetailList(@RequestBody BankInfoDto bankInfoDto) {
        List<BankDetailVo> vos = bankInfoManageService.getBankDetailList(bankInfoDto);
        Long count=bankInfoManageService.getBankCount(bankInfoDto);
        return MessageBeanT.successWithCount(vos,count);
    }
    /**
     * 获取银行id和名称列表
     */
    @GetMapping("/getBankIdAndNameList")
    public MessageBeanT getBankIdAndNameList() {
        return MessageBeanT.success(bankInfoManageService.getBankIdAndNameList());
    }

    /**
     * 添加银行信息以及对应的多个文件信息（因为没有确认时，数据库中没有存储对应文件的信息，所以可以有定时任务去扫描清除文件）
     * @param bankRequest
     * @param mjoysUser
     * @return
     */
    @PostMapping("/addBankInfo")
    public MessageBeanT addBankInfo(@RequestBody BankRequest bankRequest,
                                    @AuthenticationPrincipal MjoysUser mjoysUser) {
        BankInfoDto bankInfoDto = bankRequest.getBankInfoDto();
        if(bankInfoDto.getBankNumber()==null||StringUtils.isBlank(bankInfoDto.getBankName())||
                bankInfoDto.getAreaDirectorId()==null||bankInfoDto.getOperationManagerId()==null||
                bankInfoDto.getOperationStatus()== null || StringUtils.isBlank(bankInfoDto.getReleaseVersion())){
            log.error("参数中存在null值");
            return MessageBeanT.fail("参数中存在null值");
        }
        BankInfoVo bankInfoVo1=bankInfoManageService.getBankInfo(new BankInfoDto().
                setBankNumber(bankInfoDto.getBankNumber()).
                setUseStatus(BusinessConstants.ContactInfo.ENABLED));
        if (bankInfoVo1!=null){
            log.error("银行编号重复");
            return MessageBeanT.fail("银行编号重复");
        }
        BankInfoVo bankInfoVo2 = bankInfoManageService.getBankInfo(new BankInfoDto().
                setBankName(bankInfoDto.getBankName()).
                setUseStatus(BusinessConstants.ContactInfo.ENABLED));
        if (bankInfoVo2!=null){
            log.error("银行名称重复");
            return MessageBeanT.fail("银行名称重复");
        }
        Boolean result = bankInfoManageService.addBankInfo(bankInfoDto.setUseStatus(BusinessConstants.ContactInfo.ENABLED).
                setCreatedBy(mjoysUser.getUsername()).
                setUpdateBy(mjoysUser.getUsername()), bankRequest.getFileDtoList(),mjoysUser.getUsername());
        log.info("用户{}添加银行信息成功{}", mjoysUser.getUsername(), bankInfoDto.getBankName());
        return result?MessageBeanT.success():MessageBeanT.fail();
    }

    /**
     * 编辑银行信息
     */
    @PostMapping("/updateBankInfo")
    public MessageBeanT updateBankInfo(@RequestBody BankRequest bankRequest,
                                    @AuthenticationPrincipal MjoysUser mjoysUser) {
        BankInfoDto bankInfoDto = bankRequest.getBankInfoDto();
        if(bankInfoDto.getBankNumber()==null||StringUtils.isBlank(bankInfoDto.getBankName())||
                bankInfoDto.getAreaDirectorId()==null||bankInfoDto.getOperationManagerId()==null||
                bankInfoDto.getOperationStatus()== null || StringUtils.isBlank(bankInfoDto.getReleaseVersion())||
                bankInfoDto.getId()==null){
            log.error("参数中存在null值");
            return MessageBeanT.fail("参数中存在null值");
        }
        BankInfoVo bankInfo = bankInfoManageService.getBankInfo(new BankInfoDto().setId(bankInfoDto.getId()));
        if (bankInfo == null){
            log.error("该银行不存在");
            return MessageBeanT.fail("该银行不存在");
        }
        Boolean result =bankInfoManageService.updateBankInfo(bankRequest.getBankInfoDto().setUpdateBy(mjoysUser.getUsername())
                , bankRequest.getFileDtoList(), mjoysUser.getUsername());
        log.info("用户{}修改银行{}成功", mjoysUser.getUsername(), bankInfoDto.getBankName());
        return result?MessageBeanT.success():MessageBeanT.fail();
    }

    /**
     * 删除银行信息
     */
    @GetMapping("/delBankInfo")
    public MessageBeanT delBankInfo(@RequestParam("id") Integer id,
                                    @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (id == null) {
            log.error("存在null值");
            return MessageBeanT.fail("存在null值");
        }
        BankInfoVo bankInfo = bankInfoManageService.getBankInfo(new BankInfoDto().setId(id));
        if (bankInfo == null){
            log.error("该银行不存在");
            return MessageBeanT.fail("该银行不存在");
        }
        //删除银行、联系人、合同信息、文件信息以及存储的文件（等功能实现,逻辑删除）
        bankInfoManageService.delBankInfo(id);
        log.info("用户{}删除银行信息成功{}", mjoysUser.getUsername(), bankInfo.getBankName());
        dynamicService.save(new WorkOrderDynamic().
                setBankId(id)
                .setOperateInfo(mjoysUser.getUsername() + "删除了银行" + id + " " + bankInfo.getBankName())
        );
        return MessageBeanT.success();
    }

    /**
     * 获取银行基本信息
     */
    @GetMapping("/getBankBasicInfo")
    public MessageBeanT getBankBasicInfo(@RequestParam("id") Integer id) {
        if (id == null) {
            log.error("存在null值");
            return MessageBeanT.fail("存在null值");
        }
        BankResponse bankBasicInfoResponse = bankInfoManageService.getBankBasicInfo(id);
        return MessageBeanT.success(bankBasicInfoResponse);
    }
}
