package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.common.enums.WorkOrderEnum;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ContractInfoDto;
import com.mjoys.workshop.core.entity.WorkOrderDynamic;
import com.mjoys.workshop.core.mapper.BankInfoMapper;
import com.mjoys.workshop.core.service.biz.ContractInfoManageService;
import com.mjoys.workshop.core.service.db.IWorkOrderDynamicService;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import com.mjoys.workshop.core.vo.ContractInfoVo;
import com.mjoys.workshop.utils.FileUtil;
import com.sun.org.apache.xpath.internal.operations.Bool;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/contract/manage")
public class ContractManageController {
    @Resource
    private ContractInfoManageService contractInfoManageService;
    @Autowired
    private IWorkOrderDynamicService dynamicService;
    @Autowired
    private BankInfoMapper bankInfoMapper;
    @Autowired
    private ContractInfoManageService workOrderManageService;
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
        dynamicService.save(new WorkOrderDynamic()
                .setBankId(contractInfoDto.getBankId())
                .setOperateInfo(mjoysUser.getUsername() + "创建了银行" + contractInfoDto.getBankId() + " " +bankInfoMapper.selectById(contractInfoDto.getBankId()).getBankName()  + "的合同" + contractInfoDto.getContractNumber())
        );
        return result?MessageBeanT.success():MessageBeanT.fail();
    }

    /**
     * 上传合同附件
     */
    @PostMapping("/uploadContractFile")
    public MessageBeanT uploadContractFile(@RequestParam("file") MultipartFile file,
                                           @RequestParam("bankId") Integer bankId,
                                           @RequestParam("fileType") Integer fileType,
                                           @AuthenticationPrincipal MjoysUser mjoysUser){
        try {
            if(file == null || file.isEmpty() || bankId == null){
                return MessageBeanT.fail("参数不正确");
            }
            WorkOrderEnum.AttachmentType type = WorkOrderEnum.AttachmentType.getByCode(fileType);
            if(type == null){
                return MessageBeanT.fail("附件类型不正确");
            }
            //生成目标文件夹
            String targetDirPath = FileUtil.getProjectRootPath() + "/file" + type.getPath();
            Path targetDir = Paths.get(targetDirPath);
            if (!Files.exists(targetDir)) {
                Files.createDirectories(targetDir);
            }
            //获取原始文件名
            String originalFileName = file.getOriginalFilename();
            //生成目标文件路径
            String targetFilePath = targetDirPath +"/" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
            //保存文件
            File targetFile = new File(targetFilePath);
            file.transferTo(targetFile);
            //保存信息到数据库
            int attachmentId = workOrderManageService.saveContractFileInfo(mjoysUser.getUsername(), originalFileName, targetFilePath,bankId, type.getCode());
            return MessageBeanT.success(attachmentId);
        } catch (IOException e) {
            return MessageBeanT.fail("文件上传失败" + e.getMessage());
        }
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
        dynamicService.save(new WorkOrderDynamic()
                .setBankId(contractInfoDto.getBankId())
                .setAttachmentId(contractInfoDto.getAttachmentId())
                .setOperateInfo(mjoysUser.getUsername() + "修改了银行" + contractInfoDto.getBankId() + " " +bankInfoMapper.selectById(contractInfoDto.getBankId()).getBankName()  + "的合同" + contractInfoDto.getContractNumber() + "的附件")
        );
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
        dynamicService.save(new WorkOrderDynamic()
                .setBankId(contractInfoDto.getBankId())
                .setOperateInfo(mjoysUser.getUsername() + "删除了银行" + contractInfoDto.getBankId() + " " +bankInfoMapper.selectById(contractInfoDto.getBankId()).getBankName()  + "的合同" + contractInfoDto.getContractNumber())
        );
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
