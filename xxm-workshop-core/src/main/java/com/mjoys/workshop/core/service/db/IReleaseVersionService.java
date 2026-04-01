package com.mjoys.workshop.core.service.db;

import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.entity.ReleaseVersionEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_version_info(版本管理表)】的数据库操作Service
* @createDate 2025-07-09 14:49:25
*/
public interface IReleaseVersionService extends IService<ReleaseVersionEntity> {

    List<ReleaseVersionVo> getReleaseVersionList(ReleaseVersionDto versionInfoDto);

    ReleaseVersionVo getReleaseInfo(ReleaseVersionDto versionInfoDto);

    ReleaseVersionVo addReleaseVersion(ReleaseVersionDto versionInfoDto);

    Boolean updateReleaseVersion(ReleaseVersionDto releaseVersionDto);

    Boolean delReleaseVersion(Integer id);

    List<String> getReleaseVersion(Integer releaseVersionModule);

    List<ReleaseVersionEntity> getReleaseVersionInfo();

}
