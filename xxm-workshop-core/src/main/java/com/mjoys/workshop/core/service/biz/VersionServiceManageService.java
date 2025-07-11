package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.mjoys.workshop.core.service.db.IReleaseVersionService;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.service.db.IVersionServiceInfoService;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import com.mjoys.workshop.core.vo.VersionServiceVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.stream.Collectors;

@Service
public class VersionServiceManageService {
    @Resource
    private IVersionServiceInfoService versionServiceInfoService;

    @Resource
    private IReleaseVersionService releaseVersionService;

    @Resource
    private IServiceInfoService serviceInfoService;

    public Map<String, List<String>> getServiceList() {
        return versionServiceInfoService.getServiceList();
    }

    @Transactional
    public boolean updateServiceTypeVersion(List<VersionServiceEntity> versionServiceEntityList,String  comment) {
        //1、批量更新版本服务表中该发布版本中每个服务类型的版本
//        Boolean result =versionServiceInfoService.batchUpdateVersionServiceInfo(versionServiceEntityList);
        Boolean result =versionServiceInfoService.addBatchVersionServiceInfoList(versionServiceEntityList);
        //2、更新发布版本表中的状态
        Integer releaseVersionId = versionServiceEntityList.get(0).getReleaseVersionId();
        Boolean result2 = releaseVersionService.updateReleaseVersion(new ReleaseVersionDto().setId(releaseVersionId)
                .setStatus(BusinessConstants.ReleaseInfo.RELEASED).setComment( comment));
        //3、批量更新服务信息表中每个服务类型的引用版本
        String releaseVersion = releaseVersionService.getById(releaseVersionId).getReleaseVersion();
        Boolean result3 = serviceInfoService.batchUpdateServiceInfo(releaseVersion, versionServiceEntityList);
        return result&result2&result3;
    }

    public List<VersionServiceVo> getVersionServiceInfo(Integer releaseVersionId) {
        return versionServiceInfoService.getVersionServiceInfo(releaseVersionId);
    }
}
