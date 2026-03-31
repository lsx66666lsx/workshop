package com.mjoys.workshop.core.dto.request;

import com.mjoys.workshop.core.dto.VersionServiceDto;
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
    //发版状态
    private Integer status;
    //所属发版模块：1-象小秘系统，2-QA 模型，3-ASR 模型，4-TTS 模型
    private Integer releaseVersionModule;
}
