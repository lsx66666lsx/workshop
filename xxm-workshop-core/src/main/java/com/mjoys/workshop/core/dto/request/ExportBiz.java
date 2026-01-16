package com.mjoys.workshop.core.dto.request;

import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Data
@Accessors(chain = true)
public class ExportBiz {
    private Integer is_change_common=1;
    @NotNull
    private Integer biz_id;
}