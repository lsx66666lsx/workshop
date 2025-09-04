package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.entity.ReleaseVersionEntity;
import com.mjoys.workshop.core.service.db.IReleaseVersionService;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.service.db.IVersionServiceInfoService;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReleaseVersionManageService {
    @Resource
    private IReleaseVersionService releaseVersionService;

    @Resource
    private IServiceInfoService serviceInfoService;

    @Resource
    private IVersionServiceInfoService versionServiceInfoService;

    /**
     * 获取所有的发布版本
     * @return
     */
    public List<String> getReleaseVersion() {
        List<String> list=releaseVersionService.getReleaseVersion();
        return list;
    }

    /**
     * 获取发布版本列表
     * @param versionInfoDto
     * @return
     */
    public List<ReleaseVersionVo> getReleaseVersionList(ReleaseVersionDto versionInfoDto) {
        return releaseVersionService.getReleaseVersionList(versionInfoDto);
    }

    /**
     * 获取发布版本信息
     * @param versionInfoDto
     * @return
     */
    public ReleaseVersionVo getReleaseInfo(ReleaseVersionDto versionInfoDto) {

        return releaseVersionService.getReleaseInfo(versionInfoDto);
    }

    /**
     * 添加发布版本
     * @param versionInfoDto
     * @return
     */
    public ReleaseVersionVo addReleaseVersion(ReleaseVersionDto versionInfoDto) {
        //1、添加发布版本
        ReleaseVersionVo vo= releaseVersionService.addReleaseVersion(versionInfoDto);
        vo.setStatus(BusinessConstants.ReleaseInfo.DEVELOPING);
        return vo;
    }

    /**
     * 更新发布版本
     * @param releaseVersionDto
     * @return
     */
    public Boolean updateReleaseVersion(ReleaseVersionDto releaseVersionDto) {

        return releaseVersionService.updateReleaseVersion(releaseVersionDto);
    }

    public Boolean delReleaseVersion(Integer id) {
        Boolean a = releaseVersionService.delReleaseVersion(id);
        return a;
    }
    public Long releaseVersionCount() {
        return releaseVersionService.count();
    }

    public List<ReleaseVersionVo> getReleaseVersionInfo() {
        List<ReleaseVersionEntity> list = releaseVersionService.getReleaseVersionInfo();
        if (list == null){
            return null;
        }
        List<ReleaseVersionVo> voList = list.stream().map(ReleaseVersionEntity::toVo).collect(Collectors.toList());
        return voList;
    }
}
