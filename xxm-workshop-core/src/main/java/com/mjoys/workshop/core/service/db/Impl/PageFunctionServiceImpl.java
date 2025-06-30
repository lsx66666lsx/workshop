package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.PageFunctionEntity;
import com.mjoys.workshop.core.mapper.PageFunctionMapper;
import com.mjoys.workshop.core.service.db.IPageFunctionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
* @author EDY
* @description 针对表【t_page_function(页面功能表)】的数据库操作Service实现
* @createDate 2025-06-26 13:57:06
*/
@Service
public class PageFunctionServiceImpl extends ServiceImpl<PageFunctionMapper, PageFunctionEntity>
    implements IPageFunctionService {

    @Resource
    private PageFunctionMapper pageFunctionMapper;
    @Override
    public List<PageFunctionEntity> getPageFunctions() {
        return this.list();
    }

    @Override
    public List<Integer> getPageFunctionId(String requestURI) {
        List<Integer> list=pageFunctionMapper.getPageFunctionId(requestURI);
        return list;
    }
}




