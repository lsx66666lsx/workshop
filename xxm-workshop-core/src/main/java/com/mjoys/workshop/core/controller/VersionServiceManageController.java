package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.dto.VersionServiceRequest;
import com.mjoys.workshop.core.entity.ReleaseVersionEntity;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.mjoys.workshop.core.mapper.VersionInfoMapper;
import com.mjoys.workshop.core.service.biz.ReleaseVersionManageService;
import com.mjoys.workshop.core.service.biz.VersionServiceManageService;
import com.mjoys.workshop.core.service.db.IReleaseVersionService;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.service.db.Impl.ReleaseVersionServiceImpl;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import com.mjoys.workshop.core.vo.ServiceVo;
import com.mjoys.workshop.core.vo.VersionServiceResponse;
import com.mjoys.workshop.core.vo.VersionServiceVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/version/service")
public class VersionServiceManageController {
    @Resource
    private VersionServiceManageService versionServiceManageService;
    @Resource
    private IServiceInfoService serviceInfoService;

    @Resource
    private ReleaseVersionManageService releaseVersionManageService;

    @Resource
    private VersionInfoMapper versionInfoMapper;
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
    public MessageBeanT updateServiceTypeVersion(@RequestBody VersionServiceRequest request,
                                                @AuthenticationPrincipal MjoysUser mjoysUser) {
        List<VersionServiceDto> versionServiceDtoList = request.getVersionServiceDtoList();
        String comment = request.getComment();
        // 1、参数校验
        if (versionServiceDtoList==null||versionServiceDtoList.size()==0){
            log.info("参数versionServiceDtoList不能为空");
            return MessageBeanT.fail("参数versionServiceDtoList不能为空");
        }
        // 1.1判断发布版本Id不能为空
        Integer releaseVersionId = request.getReleaseVersionId();
        if (releaseVersionId==null||releaseVersionId==0){
            log.info("参数releaseVersionId不能为空");
            return MessageBeanT.fail("参数releaseVersionId不能为空");
        }
        //2、对list中每个服务类型对应的服务版本进行校验，校验版本是否存在
        for (VersionServiceDto versionServiceEntity : versionServiceDtoList) {
            //2.1添加发布版本的Id
            versionServiceEntity.setReleaseVersionId(request.getReleaseVersionId());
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
        //3、判断发布版本是否已发版
        ReleaseVersionVo releaseVersionVo = releaseVersionManageService.getReleaseInfo(new ReleaseVersionDto().setId(releaseVersionId));
        if(releaseVersionVo.getStatus()== BusinessConstants.ReleaseInfo.RELEASED){
            return MessageBeanT.fail("该版本已发版");
        }
        //4、批量转换entity
        List<VersionServiceEntity> collect = versionServiceDtoList.stream()
                .map(dto-> dto.toEntity().setCreatedBy(mjoysUser.getUsername()))
                .collect(Collectors.toList());
        boolean result = versionServiceManageService.updateServiceTypeVersion(collect,comment);
        if (!result){
            return MessageBeanT.fail("更新角色页面功能关系失败");
        }
        log.info("用户：{} 更新发布版本：{}的服务类型版本", mjoysUser.getUsername(), releaseVersionId);
        return MessageBeanT.success();
    }

    /**
     * 获取发布版本的各服务信息
     */
    @GetMapping("/getVersionServiceInfo")
    public MessageBeanT getVersionServiceInfo(@RequestParam("releaseVersionId")Integer releaseVersionId) {

        if (releaseVersionId==null||releaseVersionId==0){
            log.info("参数releaseVersionId不能为空");
            return MessageBeanT.fail("参数releaseVersionId不能为空");
        }
        //获取该发布版本的信息，并判断状态
        ReleaseVersionVo releaseVersionVo = releaseVersionManageService.getReleaseInfo(new ReleaseVersionDto().setId(releaseVersionId));
        if(releaseVersionVo.getStatus()!= BusinessConstants.ReleaseInfo.RELEASED){
            return MessageBeanT.fail("该版本未发版");
        }
        List<VersionServiceVo> versionServiceVoList =versionServiceManageService.getVersionServiceInfo(releaseVersionId);
        String comment = versionInfoMapper.getReleaseInfoByVersion(new ReleaseVersionEntity().setId(releaseVersionId)).getComment();
        VersionServiceResponse response = new VersionServiceResponse().setComment(comment).setVersionServiceVoList(versionServiceVoList);
        return MessageBeanT.success(response);
    }
}
