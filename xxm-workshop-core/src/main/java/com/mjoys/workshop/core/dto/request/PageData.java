package com.mjoys.workshop.core.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.apache.logging.log4j.util.Strings;

@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PageData {
    public Integer page;
    public Integer pageSize;
    public String orderBy;
    public Integer comp_offset;
    public Integer comp_limit;

    public String sortField;
    public String sortDirection;

    public PageData(Integer page, Integer pageSize, String orderBy) {
        this.page = page;
        this.pageSize = pageSize;
        this.orderBy = orderBy;
    }

    public void setDefaultOrderBy(String defaultOrderBy){
        if(Strings.isBlank(this.orderBy)){
            this.orderBy=defaultOrderBy;
        }
    }
}
