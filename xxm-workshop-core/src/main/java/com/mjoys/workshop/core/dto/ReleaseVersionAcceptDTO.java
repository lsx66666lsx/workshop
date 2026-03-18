package com.mjoys.workshop.core.dto;

import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class ReleaseVersionAcceptDTO {
    /**
     * 关联的发布版本id
     */
    @NotNull
    private Integer releaseVersionId;

    /**
     * 备注
     */
    private String remark;

    @Valid
    private List<AcceptItemDTO> itemList;
}
