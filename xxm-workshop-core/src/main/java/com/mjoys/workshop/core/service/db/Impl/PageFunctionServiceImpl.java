package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.PageFunctionEntity;
import com.mjoys.workshop.core.mapper.PageFunctionEntityMapper;
import com.mjoys.workshop.core.service.db.IPageFunctionService;
import com.mjoys.workshop.core.vo.PageFunctionVo;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
* @author EDY
* @description 针对表【t_page_function(页面功能表)】的数据库操作Service实现
* @createDate 2025-06-26 13:57:06
*/
@Service
public class PageFunctionServiceImpl extends ServiceImpl<PageFunctionEntityMapper, PageFunctionEntity>
    implements IPageFunctionService {

    @Override
    public List<PageFunctionEntity> getPageFunctions() {
        return this.list();
    }
}




