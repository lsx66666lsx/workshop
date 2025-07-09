package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.service.db.IReleaseVersionService;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.service.db.IVersionServiceInfoService;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ReleaseVersionManageService {
    @Resource
    private IReleaseVersionService versionInfoService;

    @Resource
    private IServiceInfoService serviceInfoService;

    @Resource
    private IVersionServiceInfoService versionServiceInfoService;

    public MessageBeanT getReleaseVersion() {
        return MessageBeanT.success();
    }

    public List<ReleaseVersionVo> getReleaseVersionList(ReleaseVersionDto versionInfoDto) {
        return versionInfoService.getReleaseVersionList(versionInfoDto);
    }

    public ReleaseVersionVo getReleaseInfo(ReleaseVersionDto versionInfoDto) {
        ReleaseVersionVo vo=versionInfoService.getReleaseInfoByVersion(versionInfoDto);
        return vo;
    }

    @Transactional
    public ReleaseVersionVo addReleaseVersion(ReleaseVersionDto versionInfoDto) {
        //1、添加发布版本
        ReleaseVersionVo vo=versionInfoService.addReleaseVersion(versionInfoDto);
        vo.setStatus(BusinessConstants.ReleaseInfo.DEVELOPING);
        //2、添加发布版本成功后
        List<String> serviceType = serviceInfoService.getServiceType();
        //3、更新版本服务信息
        VersionServiceDto versionServiceDto = new VersionServiceDto().setReleaseVersionId(vo.getId()).setTypeList(serviceType).setCreatedBy(versionInfoDto.getCreatedBy());
        versionServiceInfoService.addBatchVersionServiceInfo(versionServiceDto);
        return vo;
    }
}
