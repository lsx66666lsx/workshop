package com.mjoys.workshop.common.constants;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class PageInfo{
    private Integer offset = 1;

    private Integer limit = 10;

    private String orderBy= "";

    public Integer getOffset() {
        if (limit == null || limit == 0) {
            return 1;
        }
        return offset;
    }

    public Integer getLimit() {
        if (limit == null || limit < 1 || limit > Integer.MAX_VALUE) {
            return 20;
        }
        return limit;
    }
}