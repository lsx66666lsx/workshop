package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.dto.ServiceDto;
import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.dto.request.VersionServiceRequest;
import com.mjoys.workshop.core.entity.ReleaseVersionEntity;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.mjoys.workshop.core.mapper.VersionInfoMapper;
import com.mjoys.workshop.core.service.async.AsyncWecomService;
import com.mjoys.workshop.core.service.biz.ReleaseVersionManageService;
import com.mjoys.workshop.core.service.biz.VersionServiceManageService;
import com.mjoys.workshop.core.service.db.IReleaseVersionService;
import com.mjoys.workshop.core.service.db.IServiceInfoService;
import com.mjoys.workshop.core.service.db.IUserRoleService;
import com.mjoys.workshop.core.service.db.IUserService;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import com.mjoys.workshop.core.vo.ServiceVo;
import com.mjoys.workshop.core.vo.VersionServiceResponse;
import com.mjoys.workshop.core.vo.VersionServiceVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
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
    @Autowired
    private AsyncWecomService asyncWecomService;
    @Autowired
    private IUserService userService;
    @Autowired
    private IUserRoleService userRoleService;
    @Autowired
    private IReleaseVersionService releaseVersionService;

    /**
     * 查询每个服务类型的所有版本
     */
    @GetMapping("/getServiceList")
    public MessageBeanT getServiceList(@RequestParam("releaseVersionModule") Integer releaseVersionModule) {
        if (releaseVersionModule == null || releaseVersionModule == 0) {
            log.info("参数 releaseVersionModule 不能为空");
            return MessageBeanT.fail("参数 releaseVersionModule 不能为空");
        }
        return MessageBeanT.success(versionServiceManageService.getServiceList(releaseVersionModule));
    }

    /**
     * 更新发布版本的服务类型版本
     */
    @PostMapping("/updateServiceTypeVersion")
    public MessageBeanT updateServiceTypeVersion(@RequestBody VersionServiceRequest request,
                                                @AuthenticationPrincipal MjoysUser mjoysUser) {
        List<VersionServiceDto> versionServiceDtoList = request.getVersionServiceDtoList();
        String comment = request.getComment();
        Integer releaseVersionModule = request.getReleaseVersionModule();
        // 1、参数校验
        if (versionServiceDtoList==null||versionServiceDtoList.size()==0){
            log.info("参数 versionServiceDtoList 不能为空");
            return MessageBeanT.fail("参数 versionServiceDtoList 不能为空");
        }
        // 1.1 判断发布版本 Id 不能为空
        Integer releaseVersionId = request.getReleaseVersionId();
        if (releaseVersionId==null||releaseVersionId==0){
            log.info("参数 releaseVersionId 不能为空");
            return MessageBeanT.fail("参数 releaseVersionId 不能为空");
        }
        // 1.2 判断所属发版模块不能为空
        if (releaseVersionModule==null||releaseVersionModule==0){
            log.info("参数 releaseVersionModule 不能为空");
            return MessageBeanT.fail("参数 releaseVersionModule 不能为空");
        }
        //2、对 list 中每个服务类型对应的服务版本进行校验，校验版本是否存在
        for (VersionServiceDto versionServiceEntity : versionServiceDtoList) {
            //2.1 添加发布版本的 Id 和所属发版模块
            versionServiceEntity.setReleaseVersionId(request.getReleaseVersionId());
            versionServiceEntity.setReleaseVersionModule(releaseVersionModule);
            //2.2 判断服务类型和版本不能为空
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
        //4、批量转换 entity
        List<VersionServiceEntity> collect = versionServiceDtoList.stream()
                .map(dto-> dto.toEntity().setCreatedBy(mjoysUser.getUsername()))
                .collect(Collectors.toList());
        boolean result = versionServiceManageService.updateServiceTypeVersion(collect,comment,request.getStatus());
        if (!result){
            return MessageBeanT.fail("更新角色页面功能关系失败");
        }
        List<Integer> userIds = userRoleService.getUserIds(request.getStatus());
        List<UserEntity> userEntities = userService.listByIds(userIds);
        if(!userEntities.isEmpty()){
            ReleaseVersionEntity byId = releaseVersionService.getById(releaseVersionId);
            List<String> userList = userEntities.stream().map(UserEntity::getWxUserId).collect(Collectors.toList());
            asyncWecomService.sendTextMessageAsync(String.join("|", userList), generateWxUserIdStrByStatus(new ReleaseVersionDto().setReleaseVersion(byId.getReleaseVersion()).setReleaseVersionModule(byId.getReleaseVersionModule()).setStatus(request.getStatus())));
        }
        log.info("用户：{} 更新发布版本：{}的服务类型版本", mjoysUser.getUsername(), releaseVersionId);
        return MessageBeanT.success();
    }



    private String generateWxUserIdStrByStatus(ReleaseVersionDto releaseVersionDto) {
        Integer releaseVersionModule = releaseVersionDto.getReleaseVersionModule();
        String module = releaseVersionModule == 1 ? "象小秘" : releaseVersionModule == 2 ? "QA模型" : releaseVersionModule == 3 ? "TTS模型" : releaseVersionModule == 4 ? "ASR模型" : "";
        switch (releaseVersionDto.getStatus()){
            case 1 :
                return module + releaseVersionDto.getReleaseVersion() + "版本开发打包完毕，请进行沙箱环境部署";
            case 2 :
                return module + releaseVersionDto.getReleaseVersion() + "版本沙箱环境部署完成，请进行验收";
            case 3 :
                return module + releaseVersionDto.getReleaseVersion() + "版本沙箱环境验收不通过，请重新部署";
            case 4 :
                return module + releaseVersionDto.getReleaseVersion() + "版本发布成功！";
            default : return "";
        }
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
        ReleaseVersionEntity releaseVersion = versionInfoMapper.getReleaseInfoByVersion(new ReleaseVersionEntity().setId(releaseVersionId));
        if(releaseVersion.getStatus()!= BusinessConstants.ReleaseInfo.RELEASED){
            return MessageBeanT.fail("该版本未发版");
        }
        List<VersionServiceVo> versionServiceVoList =versionServiceManageService.getVersionServiceInfo(releaseVersionId);
        String comment = releaseVersion.getComment();
        VersionServiceResponse response = new VersionServiceResponse().setComment(comment).setVersionServiceVoList(versionServiceVoList);
        return MessageBeanT.success(response);
    }
}
