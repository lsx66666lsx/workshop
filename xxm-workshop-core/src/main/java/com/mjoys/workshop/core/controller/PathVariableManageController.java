package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.PathVariableDto;
import com.mjoys.workshop.core.dto.request.PathVariableRequest;
import com.mjoys.workshop.core.service.biz.PathVariableManageService;
import com.mjoys.workshop.core.vo.PathVariableVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/variable/manage")
public class PathVariableManageController {
    @Resource
    private PathVariableManageService pathVariableManageService;
    @PostMapping("/updateVariable")
    public MessageBeanT updateVariable(@RequestBody PathVariableRequest request,
                                       @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (request.getReleaseVersionId() == null || request.getPathVariableList()== null|| request.getPathVariableList().size() == 0){
            log.error("更新变量失败，参数为空");
            return MessageBeanT.fail("更新变量失败，参数为空");
        }
        Boolean result =pathVariableManageService.updateVariable(request);
        if ( !result){
            log.error("更新环境变量失败");
        }
        log.info("用户：{} 更新环境变量：{}", mjoysUser.getUsername(), request.getReleaseVersionId());
        return MessageBeanT.success();
    }

    @GetMapping("/getVariableList")
    public MessageBeanT getVariableList(@RequestParam("releaseVersionId") Integer releaseVersionId) {
        if (releaseVersionId == null){
            log.error("获取环境变量失败，参数为空");
            return MessageBeanT.fail("获取环境变量失败，参数为空");
        }
        List<PathVariableVo> voList= pathVariableManageService.getVariableList(releaseVersionId);
        return MessageBeanT.success(voList);
    }
}
