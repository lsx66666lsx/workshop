package com.mjoys.workshop.core.dto;

import lombok.Data;

import java.util.List;
@Data
public class VersionServiceRequest {
    private Integer releaseVersionId;
    private List<VersionServiceDto> versionServiceDtoList;
    private String comment;
}
