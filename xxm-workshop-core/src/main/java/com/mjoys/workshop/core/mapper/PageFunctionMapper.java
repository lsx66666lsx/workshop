package com.mjoys.workshop.core.mapper;

import com.mjoys.workshop.core.entity.PageFunctionEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_page_function(页面功能表)】的数据库操作Mapper
* @createDate 2025-06-26 13:57:06
* @Entity com.mjoys.workshop.core.entity.PageFunctionEntity
*/
public interface PageFunctionMapper extends BaseMapper<PageFunctionEntity> {

    List<Integer> getPageFunctionId(String requestURI);
}




