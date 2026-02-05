package com.mjoys.workshop.core.config.security;

import com.mjoys.workshop.core.service.db.IPageFunctionService;
import com.mjoys.workshop.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import javax.annotation.Resource;
import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;
import java.security.Principal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 权限校验过滤器
 */
@Slf4j
@Component
public class RolePageApiCheckFilter implements Filter {
    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    @Resource
    private JwtUtil jwtUtil;

    @Resource
    private IPageFunctionService pageFunctionService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        final HttpServletRequest httpRequest = (HttpServletRequest) request;
        //1、判断该请求路径是否需要校验
        HashSet<String> set = new HashSet<>();
        addDefaultUrl(set);
        String requestURI = httpRequest.getRequestURI();
        for (String path : set) {
            if (antPathMatcher.match(path, requestURI)) {
                chain.doFilter(request, response);
                return;
            }
        }
        //2、判断用户是否拥有权限
        boolean checkUrl = false;
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(principal instanceof MjoysUser){
            MjoysUser user = (MjoysUser)principal;
            //获取对应的权限ID
            List<Integer> FunctionIds = pageFunctionService.getPageFunctionId(httpRequest.getRequestURI());
            //判断用户拥有的权限Id是否包含FunctionIds中的其中之一
            if (FunctionIds.stream()
                    .anyMatch(user.getFunctionIdList()::contains)) {
                checkUrl = true;
            }
        }
        if (checkUrl) {
            chain.doFilter(request, response);
        } else {
            throw new AccessDeniedException("未开通权限");
        }
    }
    public void addDefaultUrl(Set<String> api_patterns) {
        //默认提供接口
        api_patterns.add("/api/v1/auth/login");
        api_patterns.add("/api/v1/auth/logout");
        api_patterns.add("/api/v1/auth/token");
        api_patterns.add("/v1/auth/login");

        api_patterns.add("/api/v1/auth/wecom/token");
        api_patterns.add("/api/v1/auth/wecom/login");
        api_patterns.add("/api/v1/auth/wecom/callback");
//        api_patterns.add("/api/workOrderManage/addWorkOrder");
//        api_patterns.add("/workOrderManage/getWorkOrderOtherInfo");
//        api_patterns.add("/workOrderManage/getWorkOrderDetail");
//        api_patterns.add("/workOrderManage/addRemark");
//        api_patterns.add("/workOrderManage/getWorkOrderDynamic");
//        api_patterns.add("/workOrderManage/uploadAttachment");
//        api_patterns.add("/workOrderManage/downloadAttachment");
//        api_patterns.add("/workOrderManage/updateWorkOrder");
//        api_patterns.add("/workOrderManage/accept");
//        api_patterns.add("/workOrderManage/updateStatus");
//        api_patterns.add("/v1/user/getUserIdAndName");
//        api_patterns.add("/bank/manage/getBankIdAndNameList");
//        api_patterns.add("/api/workOrderManage/getWorkOrderList");
//        api_patterns.add("/workOrderManage/cancel");
//        api_patterns.add("/v1/role/getRoleUserList");
//        api_patterns.add("/workOrderManage/getAcceptItems");
//        api_patterns.add("/release/manage/delReleaseVersion");
//        api_patterns.add("/robot/getBankList");
//        api_patterns.add("/robot/getBusiness");
        api_patterns.add("/api/feignManage/export_biz");
        api_patterns.add("/api/feignManage/export_job_list");
        api_patterns.add("/api/feignManage/export_job_download");
        api_patterns.add("/api/feignManage/bank/export");
        api_patterns.add("/api/feignManage/bank/export_download");

        api_patterns.add("/workOrderManage/addWorkOrder");
        api_patterns.add("/workOrderManage/updateWorkOrder");
        api_patterns.add("/workOrderManage/getWorkOrderList");
        api_patterns.add("/workOrderManage/getWorkOrderDetail");
        api_patterns.add("/workOrderManage/getWorkOrderOtherInfo");
        api_patterns.add("/workOrderManage/getWorkOrderDynamic");
        api_patterns.add("/workOrderManage/updateStatus");
        api_patterns.add("/workOrderManage/cancel");
        api_patterns.add("/workOrderManage/uploadAttachment");
        api_patterns.add("/workOrderManage/downloadAttachment");
        api_patterns.add("/workOrderManage/accept");
        api_patterns.add("/workOrderManage/getAcceptItems");

        //局点档案
        api_patterns.add("/api/record/addDevice");
        api_patterns.add("/api/record/deleteDevice");
        api_patterns.add("/api/record/updateDevice");
        api_patterns.add("/api/record/getDeviceList");
        api_patterns.add("/api/record/addNetwork");
        api_patterns.add("/api/record/deleteNetwork");
        api_patterns.add("/api/record/updateNetwork");
        api_patterns.add("/api/record/getNetworkList");
        api_patterns.add("/api/record/addLineResource");
        api_patterns.add("/api/record/deleteLineResource");
        api_patterns.add("/api/record/updateLineResource");
        api_patterns.add("/api/record/getLineResourceList");
        api_patterns.add("/api/record/addVoiceResource");
        api_patterns.add("/api/record/deleteVoiceResource");
        api_patterns.add("/api/record/updateVoiceResource");
        api_patterns.add("/api/record/getVoiceResourceList");
        api_patterns.add("/api/contract/manage/uploadContractFile");
    }
}
