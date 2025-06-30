package com.mjoys.workshop.core.service.db;

import com.mjoys.workshop.core.entity.PageFunctionEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mjoys.workshop.core.vo.PageFunctionVo;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_page_function(页面功能表)】的数据库操作Service
* @createDate 2025-06-26 13:57:06
*/
public interface IPageFunctionService extends IService<PageFunctionEntity> {

    List<PageFunctionEntity> getPageFunctions();

    List<Integer> getPageFunctionId(String requestURI);
}
