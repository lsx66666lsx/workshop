package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.service.db.IVersionServiceInfoService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

@Service
public class VersionServiceManageService {
    @Resource
    private IVersionServiceInfoService versionServiceInfoService;

    public Map<String, List<String>> getServiceList() {
        return versionServiceInfoService.getServiceList();
    }
}
