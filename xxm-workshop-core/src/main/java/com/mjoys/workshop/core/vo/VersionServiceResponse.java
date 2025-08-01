package com.mjoys.workshop.core.vo;

import com.mjoys.workshop.core.dto.VersionServiceDto;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 一个发布版本对应所有的服务以及服务的版本号
 */
@Data
@Accessors(chain = true)
public class VersionServiceResponse {
    private List<VersionServiceVo> versionServiceVoList;
    private String comment;
}
