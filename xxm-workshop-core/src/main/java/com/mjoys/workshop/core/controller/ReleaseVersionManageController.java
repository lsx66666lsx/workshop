package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.common.exception.BusinessException;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.AcceptCreateDTO;
import com.mjoys.workshop.core.dto.ReleaseVersionAcceptDTO;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import com.mjoys.workshop.core.entity.ReleaseVersionEntity;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.entity.WorkOrder;
import com.mjoys.workshop.core.mapper.UserRoleMapper;
import com.mjoys.workshop.core.service.async.AsyncWecomService;
import com.mjoys.workshop.core.service.biz.ReleaseVersionManageService;
import com.mjoys.workshop.core.service.biz.UserRoleManageService;
import com.mjoys.workshop.core.service.biz.WecomService;
import com.mjoys.workshop.core.service.db.IBankInfoService;
import com.mjoys.workshop.core.service.db.IReleaseVersionService;
import com.mjoys.workshop.core.service.db.IUserRoleService;
import com.mjoys.workshop.core.service.db.IUserService;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import com.sun.org.apache.bcel.internal.generic.SWITCH;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/release/manage")
public class ReleaseVersionManageController {
    @Resource
    private ReleaseVersionManageService releaseVersionManageService;
    @Resource
    private IBankInfoService bankInfoService;
    @Autowired
    private AsyncWecomService asyncWecomService;
    @Autowired
    private IUserService userService;
    @Autowired
    private IUserRoleService userRoleService;
    @Autowired
    private IReleaseVersionService releaseVersionService;

    /**
     * 查询所有的版本名称
     *
     * @return
     */
    @GetMapping("/getReleaseVersion")
    public MessageBeanT getReleaseVersion(@RequestParam(value = "releaseVersionModule", required = false) Integer releaseVersionModule) {
        List<String> versionList = releaseVersionManageService.getReleaseVersion(releaseVersionModule);
        return MessageBeanT.success(versionList);
    }

    @GetMapping("/getReleaseVersionInfo")
    public MessageBeanT getReleaseVersionInfo() {
        List<ReleaseVersionVo> vo = releaseVersionManageService.getReleaseVersionInfo();
        return MessageBeanT.success(vo);
    }

    /**
     * 获取单个版本信息
     */
    @GetMapping("/getReleaseInfo")
    public MessageBeanT getReleaseInfo(@RequestParam("id") Integer id) {
        ReleaseVersionVo vo = releaseVersionManageService.getReleaseInfo(new ReleaseVersionDto().setId(id));
        return MessageBeanT.success(vo);
    }

    /**
     * 获取发布版本列表
     */
    @PostMapping("/getReleaseVersionList")
    public MessageBeanT getReleaseVersionList(@RequestBody ReleaseVersionDto releaseVersionDto,
                                              @AuthenticationPrincipal MjoysUser mjoysUser) {
        List<ReleaseVersionVo> voList = releaseVersionManageService.getReleaseVersionList(releaseVersionDto);
        return MessageBeanT.successWithCount(voList,releaseVersionManageService.releaseVersionCount(releaseVersionDto));
    }

    /**
     * 添加发布版本
     */
    @PostMapping("/addReleaseVersion")
    @Transactional
    public MessageBeanT addReleaseVersion(@RequestBody ReleaseVersionDto releaseVersionDto,
                                          @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (StringUtils.isAnyBlank(releaseVersionDto.getReleaseVersion(), releaseVersionDto.getVersionInfo(), releaseVersionDto.getPackageAddr())
                || releaseVersionDto.getReleaseVersionModule() == null) {
            log.error("添加发布版本失败，参数为空");
            return MessageBeanT.fail("添加发布版本失败，参数为空");
        }
        ReleaseVersionVo releaseInfoVo = releaseVersionManageService.getReleaseInfo(new ReleaseVersionDto().setReleaseVersion(releaseVersionDto.getReleaseVersion()));
        if (releaseInfoVo != null) {
            log.error("添加发布版本失败，该版本已存在");
            return MessageBeanT.fail("添加发布版本失败，该版本已存在");
        }
        releaseVersionDto.setCreatedBy(mjoysUser.getUsername()).setUpdateBy(mjoysUser.getUsername());
        ReleaseVersionVo versionInfoVo = releaseVersionManageService.addReleaseVersion(releaseVersionDto);
        log.info("用户：{} 添加发布版本：{}", mjoysUser.getUsername(), versionInfoVo.getReleaseVersion());
        //发送企微消息
        asyncWecomService.sendTextMessageAsync(generateWxUserIdStr(releaseVersionDto.getReleaseVersionModule()),
                generateWxInfo(releaseVersionDto.getReleaseVersionModule(),releaseVersionDto.getReleaseVersion()));
        return MessageBeanT.success(versionInfoVo);
    }

    private String generateWxInfo(Integer releaseModule, String releaseVersion){
        String module = null;
        if(releaseModule == 1){
            module = "象小秘";
        }else if(releaseModule == 2){
            module = "QA模型";
        }else if(releaseModule == 3){
            module = "TTS模型";
        }else if(releaseModule == 4){
            module = "ASR模型";
        }else {
            throw new BusinessException("没有对应的发版模块");
        }
        return "系统已创建" + module + "新版本“" + releaseVersion + "”，请及时维护版本服务信息！\n" +
                "\n" +
                "操作步骤说明：\n" +
                "\n" +
                "1、在【服务版本管理】中添加自己的新增服务模块，填写更新的内容；\n" +
                "\n" +
                "2、在【系统版本管理】找到" + module + releaseModule + "详情中，找到自己负责的服务，选择对应的服务版本！";
    }

    private String generateWxUserIdStr(Integer module) {
        List<Integer> userIds = new ArrayList<>();
        switch (module){
            case 1 :
                userIds = Arrays.asList(12);
                break;
            case 2 :
                userIds = Arrays.asList(15,16);
                break;
            case 3 :
                userIds = Arrays.asList(15,16);
                break;
            case 4 :
                userIds = Arrays.asList(2,10,11,14,16,17,41);
                break;
            default : return "";
        }
        List<String> userList = new ArrayList<>();
        if(!userIds.isEmpty()){
            List<UserEntity> userEntities = userService.getBaseMapper().selectBatchIds(userIds);
            userList = userEntities.stream().map(UserEntity::getWxUserId).collect(Collectors.toList());
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < userList.size(); i++) {
            sb.append(userList.get(i));
            if (i < userList.size() - 1) {
                sb.append("|");
            }
        }
        return sb.toString();
    }

    @PostMapping("/updateReleaseVersionStatus")
    public MessageBeanT updateReleaseVersionStatus(@RequestBody ReleaseVersionDto releaseVersionDto,
                                             @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (releaseVersionDto.getId() == null || releaseVersionDto.getStatus() == null) {
            log.error("更新发布版本失败，参数为空");
            return MessageBeanT.fail("更新发布版本失败，参数为空");
        }
        ReleaseVersionDto dto = new ReleaseVersionDto().setId(releaseVersionDto.getId());
        ReleaseVersionVo releaseInfoVo = releaseVersionManageService.getReleaseInfo(dto);
        if (releaseInfoVo == null) {
            log.error("更新发布版本失败，该版本不存在");
            return MessageBeanT.fail("更新发布版本失败，该版本不存在");
        }
        releaseVersionDto.setUpdateBy(mjoysUser.getUsername());
        Boolean result = releaseVersionManageService.updateReleaseVersion(releaseVersionDto);
        List<Integer> userIds = userRoleService.getUserIds(releaseVersionDto.getStatus());
        List<UserEntity> userEntities = userService.listByIds(userIds);
        if(!userEntities.isEmpty()){
            ReleaseVersionEntity byId = releaseVersionService.getById(releaseVersionDto.getId());
            List<String> userList = userEntities.stream().map(UserEntity::getWxUserId).collect(Collectors.toList());
            asyncWecomService.sendTextMessageAsync(String.join("|", userList), generateWxUserIdStrByStatus(new ReleaseVersionDto().setReleaseVersion(byId.getReleaseVersion()).setReleaseVersionModule(byId.getReleaseVersionModule()).setStatus(releaseVersionDto.getStatus())));
        }
        log.info("用户：{} 更新发布版本：{}", mjoysUser.getUsername(), releaseInfoVo.getReleaseVersion());
        return result ? MessageBeanT.success() : MessageBeanT.fail();
    }

    /**
     * 更新发布版本信息
     */
    @PostMapping("/updateReleaseVersion")
    public MessageBeanT updateReleaseVersion(@RequestBody ReleaseVersionDto releaseVersionDto,
                                             @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (StringUtils.isAnyBlank(releaseVersionDto.getReleaseVersion(), releaseVersionDto.getVersionInfo())|| releaseVersionDto.getId() == null) {
            log.error("更新发布版本失败，参数为空");
            return MessageBeanT.fail("更新发布版本失败，参数为空");
        }
        ReleaseVersionDto dto = new ReleaseVersionDto().setId(releaseVersionDto.getId());
        ReleaseVersionVo releaseInfoVo = releaseVersionManageService.getReleaseInfo(dto);
        if (releaseInfoVo == null) {
            log.error("更新发布版本失败，该版本不存在");
            return MessageBeanT.fail("更新发布版本失败，该版本不存在");
        } else if (!Objects.equals(releaseInfoVo.getReleaseVersion(), releaseVersionDto.getReleaseVersion())) {
            log.error("禁止修改发布版本的版本号");
            return MessageBeanT.fail("禁止修改发布版本的版本号");
        }
        releaseVersionDto.setUpdateBy(mjoysUser.getUsername());
        Boolean result = releaseVersionManageService.updateReleaseVersion(releaseVersionDto);
        log.info("用户：{} 更新发布版本：{}", mjoysUser.getUsername(), releaseInfoVo.getReleaseVersion());
        return result ? MessageBeanT.success() : MessageBeanT.fail();
    }

    private String generateWxUserIdStrByStatus(ReleaseVersionDto releaseVersionDto) {
        Integer releaseVersionModule = releaseVersionDto.getReleaseVersionModule();
        String module = releaseVersionModule == 1 ? "象小秘" : releaseVersionModule == 2 ? "QA模型" : releaseVersionModule == 3 ? "TTS模型" : releaseVersionModule == 4 ? "ASR模型" : "";
        switch (releaseVersionDto.getStatus()){
            case 1 :
                return module + releaseVersionDto.getReleaseVersion() + "版本开发打包完毕，请进行沙箱环境部署";
            case 2 :
                return module + releaseVersionDto.getReleaseVersion() + "版本沙箱环境部署完成，请进行验收";
            case 3 :
                return module + releaseVersionDto.getReleaseVersion() + "版本沙箱环境验收不通过，请重新部署";
            case 4 :
                return module + releaseVersionDto.getReleaseVersion() + "版本发布成功！";
            default : return "";
        }
    }

    /**
     * 验收
     */
    @PostMapping("/accept")
    public MessageBeanT accept(@Valid @RequestBody ReleaseVersionAcceptDTO acceptDTO,
                               @AuthenticationPrincipal MjoysUser user){
        if(acceptDTO == null || acceptDTO.getItemList() == null || acceptDTO.getItemList().isEmpty()){
            log.error("参数错误");
            return MessageBeanT.fail("验收参数或验收项列表不能为空");
        }
        int status = releaseVersionManageService.accept(acceptDTO, user.getUsername());
        List<Integer> userIds = userRoleService.getUserIds(status);
        List<UserEntity> userEntities = userService.listByIds(userIds);
        if(!userEntities.isEmpty()){
            ReleaseVersionEntity byId = releaseVersionService.getById(acceptDTO.getReleaseVersionId());
            List<String> userList = userEntities.stream().map(UserEntity::getWxUserId).collect(Collectors.toList());
            asyncWecomService.sendTextMessageAsync(String.join("|", userList), generateWxUserIdStrByStatus(new ReleaseVersionDto().setReleaseVersion(byId.getReleaseVersion()).setReleaseVersionModule(byId.getReleaseVersionModule()).setStatus(status)));
        }
        return MessageBeanT.success();
    }

    /**
     * 删除发布版本
     */
    @GetMapping("/delReleaseVersion")
    public MessageBeanT delReleaseVersion(@RequestParam("id") Integer id,
                                         @AuthenticationPrincipal MjoysUser mjoysUser) {
        ReleaseVersionVo releaseInfo = releaseVersionManageService.getReleaseInfo(new ReleaseVersionDto().setId(id));
        if ( releaseInfo== null){
            log.error("用户{}该版本不存在", mjoysUser.getUsername());
            return MessageBeanT.fail("该版本不存在");
        }
        //判断银行当前发布版本是否包含该版本
        boolean exists = bankInfoService.lambdaQuery()
                .eq(BankInfoEntity::getReleaseVersion, releaseInfo.getReleaseVersion())
                .eq(BankInfoEntity::getUseStatus, BusinessConstants.BankInfo.ENABLED)
                .exists();
        if (exists) {
            log.error("银行的“当前系统版本”包含该版本时，不允许删除");
            return MessageBeanT.fail("银行的“当前系统版本”包含该版本时，不允许删除");
        }
        Boolean result = releaseVersionManageService.delReleaseVersion(id);
        log.info("用户：{} 删除发布版本：{}", mjoysUser.getUsername(), releaseInfo.getReleaseVersion());
        return result ? MessageBeanT.success() : MessageBeanT.fail();
    }
}
