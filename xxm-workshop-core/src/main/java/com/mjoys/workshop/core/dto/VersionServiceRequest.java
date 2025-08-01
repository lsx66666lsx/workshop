package com.mjoys.workshop.core.dto;

import lombok.Data;

import java.util.List;
/**
 * 一个发布版本以及对应的每个服务列表集合
 */
@Data
public class VersionServiceRequest {
    private Integer releaseVersionId;
    private List<VersionServiceDto> versionServiceDtoList;
    private String comment;
}
