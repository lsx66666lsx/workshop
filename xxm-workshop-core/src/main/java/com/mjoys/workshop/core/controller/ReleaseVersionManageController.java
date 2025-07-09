package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.service.biz.ReleaseVersionManageService;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/release/manage")
public class ReleaseVersionManageController {
    @Resource
    private ReleaseVersionManageService releaseVersionManageService;
    /**
     * 查询所有的引用版本
     * @return
     */
    @PostMapping("/getReleaseVersion")
    public MessageBeanT getReleaseVersion() {
        return MessageBeanT.success();
    }
    /**
     * 获取发布版本列表
     */
    @PostMapping("/getReleaseVersionList")
    public MessageBeanT getReleaseVersionList(@RequestBody ReleaseVersionDto releaseVersionDto,
                                              @AuthenticationPrincipal MjoysUser mjoysUser) {
        List<ReleaseVersionVo> voList=releaseVersionManageService.getReleaseVersionList(releaseVersionDto);
        return MessageBeanT.success(voList);
    }
    /**
     * 添加发布版本
     */
    @PostMapping("/addReleaseVersion")
    public MessageBeanT addReleaseVersion(@RequestBody ReleaseVersionDto releaseVersionDto,
                                          @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (StringUtils.isAnyBlank(releaseVersionDto.getReleaseVersion(), releaseVersionDto.getVersionInfo())){
            log.error("添加发布版本失败，参数为空");
            return MessageBeanT.fail("添加发布版本失败，参数为空");
        }
        ReleaseVersionVo releaseInfoVo =releaseVersionManageService.getReleaseInfo(releaseVersionDto);
        if (releaseInfoVo != null){
            log.error("添加发布版本失败，该版本已存在");
            return MessageBeanT.fail("添加发布版本失败，该版本已存在");
        }
        releaseVersionDto.setCreatedBy(mjoysUser.getUsername()).setUpdateBy(mjoysUser.getUsername());
        ReleaseVersionVo versionInfoVo=releaseVersionManageService.addReleaseVersion(releaseVersionDto);
        log.info("用户：{} 添加发布版本：{}", mjoysUser.getUsername(),versionInfoVo.getReleaseVersion());
        return MessageBeanT.success(versionInfoVo);
    }
}
