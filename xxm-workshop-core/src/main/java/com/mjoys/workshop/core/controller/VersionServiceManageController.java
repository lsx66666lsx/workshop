package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.mjoys.workshop.core.service.biz.VersionServiceManageService;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.vo.ServiceVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/version/service")
public class VersionServiceManageController {
    @Resource
    private VersionServiceManageService versionServiceManageService;
    @Resource
    private IServiceInfoService serviceInfoService;
    /**
     * 查询每个服务类型的所有版本
     */
    @GetMapping("/getServiceList")
    public MessageBeanT getServiceList() {
        return MessageBeanT.success(versionServiceManageService.getServiceList());
    }

    /**
     * 更新发布版本的服务类型版本
     */
    @PostMapping("/updateServiceTypeVersion")
    public MessageBeanT updateServiceTypeVersion(@RequestBody List<VersionServiceEntity> versionServiceEntityList,
                                                @AuthenticationPrincipal MjoysUser mjoysUser) {
        // 1、参数校验
        if (versionServiceEntityList==null||versionServiceEntityList.size()==0){
            log.info("参数RolePageFunctionVoList不能为空");
            return MessageBeanT.fail("参数RolePageFunctionVoList不能为空");
        }
        //2、对list中每个服务类型对应的服务版本进行校验，校验版本是否存在
        for (VersionServiceEntity versionServiceEntity : versionServiceEntityList) {
            //2.1判断发布版本的Id
            if (versionServiceEntity.getReleaseVersionId()==null||versionServiceEntity.getReleaseVersionId()==0){
                log.info("参数releaseVersionId不能为空");
                return MessageBeanT.fail("参数releaseVersionId不能为空");
            }
            //2.2判断服务类型和版本不能为空
            String serviceType = versionServiceEntity.getServiceType();
            String serviceVersion = versionServiceEntity.getServiceVersion();
            if (StringUtils.isAnyBlank(serviceType, serviceVersion)){
                log.info("发布版本的服务类型版本不能为空");
                return MessageBeanT.fail("发布版本的服务类型版本不能为空");
            }
            ServiceVo serviceInfo = serviceInfoService.getServiceInfo(new ServiceDto().setServiceType(serviceType).setServiceVersion(serviceVersion));
            if (serviceInfo==null){
                log.info("服务类型{}的服务版本{}不存在", serviceType, serviceVersion);
                return MessageBeanT.fail("服务类型"+serviceType+"服务版本"+serviceVersion+"不存在");
            }
        }
        /*//2.3判断服务类型对应的版本是否存在
        Map<String, String> map = new HashMap<>();
        versionServiceEntityList.forEach(versionServiceEntity -> {
            map.put(versionServiceEntity.getServiceType(), versionServiceEntity.getServiceVersion());
        });

        List<ServiceVo> serviceInfoList = serviceInfoService.batchGetServiceInfo(map);
        if (serviceInfoList.size() !=versionServiceEntityList.size()){
            log.info("服务类型对应的服务版本不存在");
            return MessageBeanT.fail("服务类型对应的服务版本不存在");
        }*/
        Integer id = versionServiceEntityList.get(0).getReleaseVersionId();
        boolean result = versionServiceManageService.updateServiceTypeVersion(versionServiceEntityList);
        if (!result){
            return MessageBeanT.fail("更新角色页面功能关系失败");
        }
        log.info("用户：{} 更新发布版本：{}的服务类型版本", mjoysUser.getUsername(), id);
        return MessageBeanT.success();
    }
}
