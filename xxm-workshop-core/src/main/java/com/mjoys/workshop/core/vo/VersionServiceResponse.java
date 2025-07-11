package com.mjoys.workshop.core.vo;

import com.mjoys.workshop.core.dto.VersionServiceDto;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
@Data
@Accessors(chain = true)
public class VersionServiceResponse {
    private List<VersionServiceVo> versionServiceVoList;
    private String comment;
}
