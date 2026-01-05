package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import com.mjoys.workshop.core.service.biz.ReleaseVersionManageService;
import com.mjoys.workshop.core.service.db.IBankInfoService;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("/release/manage")
public class ReleaseVersionManageController {
    @Resource
    private ReleaseVersionManageService releaseVersionManageService;
    @Resource
    private IBankInfoService bankInfoService;

    /**
     * 查询所有的版本名称
     *
     * @return
     */
    @GetMapping("/getReleaseVersion")
    public MessageBeanT getReleaseVersion() {
        List<String> versionList = releaseVersionManageService.getReleaseVersion();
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
        return MessageBeanT.successWithCount(voList,releaseVersionManageService.releaseVersionCount());
    }

    /**
     * 添加发布版本
     */
    @PostMapping("/addReleaseVersion")
    public MessageBeanT addReleaseVersion(@RequestBody ReleaseVersionDto releaseVersionDto,
                                          @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (StringUtils.isAnyBlank(releaseVersionDto.getReleaseVersion(), releaseVersionDto.getVersionInfo())) {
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
        return MessageBeanT.success(versionInfoVo);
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
