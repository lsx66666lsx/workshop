package com.mjoys.workshop.core.dto.request;

import com.mjoys.workshop.core.dto.PathVariableDto;
import com.mjoys.workshop.core.entity.PathVariableEntity;
import lombok.Data;

import java.util.List;

@Data
public class PathVariableRequest {
    private Integer releaseVersionId;
    private List<PathVariableDto> pathVariableList;
}
