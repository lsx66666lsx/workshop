package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.entity.PageFunctionEntity;
import com.mjoys.workshop.core.service.db.IPageFunctionService;
import com.mjoys.workshop.core.vo.PageFunctionVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PageFunctionManageService {
    @Resource
    private IPageFunctionService pageFunctionService;
    public List<PageFunctionVo> getPageFunctions() {
        List<PageFunctionEntity> pageFunctions = pageFunctionService.getPageFunctions();
        List<PageFunctionVo> list = pageFunctions.stream()
                .map(PageFunctionEntity::toVo)
                .collect(Collectors.toList());
        return list;
    }
}
