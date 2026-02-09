package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.common.enums.CodeEnum;
import com.mjoys.workshop.common.enums.WorkOrderEnum;
import com.mjoys.workshop.common.exception.BusinessException;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.AcceptCreateDTO;
import com.mjoys.workshop.core.dto.PageDTO;
import com.mjoys.workshop.core.dto.query.WorkOrderQuery;
import com.mjoys.workshop.core.dto.request.ExamRequest;
import com.mjoys.workshop.core.dto.request.OrderRequest;
import com.mjoys.workshop.core.entity.WorkOrder;
import com.mjoys.workshop.core.entity.WorkOrderAttachment;
import com.mjoys.workshop.core.mapper.WorkOrderMapper;
import com.mjoys.workshop.core.service.biz.WorkOrderManageService;
import com.mjoys.workshop.core.util.domain.query.PageQuery;
import com.mjoys.workshop.core.vo.WorkOrderDynamicVO;
import com.mjoys.workshop.core.vo.WorkOrderVO;
import com.mjoys.workshop.utils.FileUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author lsx
 * @since 2025-12-03
 */
@RestController
@RequestMapping("/workOrderManage")
@Slf4j
public class WorkOrderController {

    @Autowired
    private WorkOrderManageService workOrderManageService;
    @Autowired
    private WorkOrderMapper workOrderMapper;

    /**
     * 创建工单
     * @param orderRequest
     * @param user
     * @return
     */
    @PostMapping("/addWorkOrder")
    public MessageBeanT addWorkOrder(@Valid @RequestBody OrderRequest orderRequest, @AuthenticationPrincipal MjoysUser user){
        boolean success = workOrderManageService.addWorkOrder(orderRequest, user.getId(), user.getUsername());
        return success ? MessageBeanT.success():MessageBeanT.fail();
    }
    /**
     * 编辑工单
     * @param orderRequest
     * @param user
     * @return
     */
    @PostMapping("/updateWorkOrder")
    public MessageBeanT updateWorkOrder(@Valid @RequestBody OrderRequest orderRequest, @AuthenticationPrincipal MjoysUser user){
        boolean success = workOrderManageService.updateWorkOrder(orderRequest.getWorkOrderDTO(), orderRequest.getVoiceResourceDTO(), orderRequest.getLineResourceList(), user.getUsername());
        return success ? MessageBeanT.success():MessageBeanT.fail();
    }

    /**
     * 分页查询工单信息
     */
    @GetMapping("/getWorkOrderList")
    public MessageBeanT getWorkOrderList(WorkOrderQuery pageQuery,
                                         @AuthenticationPrincipal MjoysUser user){
        PageDTO<WorkOrderVO> page = workOrderManageService.getWorkOrderList(pageQuery);
        return new MessageBeanT<>(CodeEnum.SUCCESS.getCode(), CodeEnum.SUCCESS.getDesc(), page.getList(),page.getTotal());
    }


    /**
     * 查询工单详细信息
     */
    @GetMapping("/getWorkOrderDetail")
    public MessageBeanT getWorkOrderDetail(Integer id){
        return MessageBeanT.success(workOrderManageService.getWorkOrderDetail(id));
    }

    /**
     * 查询工单其他信息（语音资源、线路资源、设备资源）
     */
    @GetMapping("/getWorkOrderOtherInfo")
    public MessageBeanT getWorkOrderOtherInfo(Integer id){
        return MessageBeanT.success(workOrderManageService.getWorkOrderOtherInfo(id));
    }

    /**
     * 上传附件（普通附件、沙箱环境、测试环境、生产环境部署安装包、清单文件）
     */
    @PostMapping("/uploadAttachment")
    public MessageBeanT uploadListFile(@RequestParam("file") MultipartFile file,
                                       @RequestParam(name = "workOrderId", required = false) Integer workOrderId,
                                       @RequestParam(name = "bankId", required = false) Integer bankId,
                                       @RequestParam("fileType") Integer fileType,
                                       @AuthenticationPrincipal MjoysUser user){
        try{
            if(file.isEmpty() || fileType == null || (fileType.equals(BusinessConstants.WorkOrderAttachment.ATTACHMENT_TYPE_NORMAL) && (workOrderId == null || bankId == null))){
                return MessageBeanT.fail("参数不正确");
            }
            WorkOrderEnum.AttachmentType type = WorkOrderEnum.AttachmentType.getByCode(fileType);
            if(type == null){
                return MessageBeanT.fail("附件类型不正确");
            }
            //查询是否存在该工单
            if(workOrderId != null && !workOrderManageService.isWorkOrderExist(workOrderId)){
                return MessageBeanT.fail("工单不存在");
            }
            //生成目标文件夹
            String targetDirPath = FileUtil.getProjectRootPath() + "/file" + type.getPath();
            Path targetDir = Paths.get(targetDirPath);
            if (!Files.exists(targetDir)) {
                Files.createDirectories(targetDir);
            }
            //获取原始文件名
            String originalFileName = file.getOriginalFilename();
            //生成目标文件路径
            String targetFilePath = targetDirPath +"/" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
            //保存文件
            File targetFile = new File(targetFilePath);
            file.transferTo(targetFile);

            //保存信息到数据库
            int attachmentId = workOrderManageService.saveFileInfo(originalFileName, targetFilePath, workOrderId, bankId, type.getCode(), user.getUsername());
            return MessageBeanT.success(attachmentId);
        } catch (Exception e) {
            return MessageBeanT.fail("文件上传失败" + e.getMessage());
        }
    }

    /**
     * 填写工单备注
     */
    @PostMapping("/addRemark")
    public MessageBeanT addRemark(@RequestParam(name = "workOrderId", required = false) Integer workOrderId,
                                  @RequestParam(name = "bankId", required = false) Integer bankId,
                                  @RequestParam("remark") String remark,
                                  @AuthenticationPrincipal MjoysUser user){
        if(StringUtils.isBlank(remark)){
            return MessageBeanT.fail("请填写工单备注");
        }
        boolean success = workOrderManageService.addRemark(workOrderId, bankId, remark, user.getUsername());
        return success ? MessageBeanT.success():MessageBeanT.fail();
    }

    /**
     * 分页查询工单动态
     */
    @GetMapping("/getWorkOrderDynamic")
    public MessageBeanT getWorkOrderDynamic(PageQuery pageQuery,
                                           @RequestParam(name = "workOrderId", required = false) Integer workOrderId,
                                            @RequestParam(name = "bankId", required = false) Integer bankId){
        if(workOrderId != null && !workOrderManageService.isWorkOrderExist(workOrderId)){
            return MessageBeanT.fail("工单不存在");
        }
        PageDTO<WorkOrderDynamicVO> page = workOrderManageService.getWorkOrderDynamic(pageQuery, workOrderId, bankId);
        return new MessageBeanT<>(CodeEnum.SUCCESS.getCode(), CodeEnum.SUCCESS.getDesc(), page.getList(),page.getTotal());
    }

    /**
     * 下载附件
     */
    @GetMapping("/downloadAttachment")
    public ResponseEntity<?> getRecordFileByUpload(
            @RequestParam(name = "workOrderId", required = false) Integer workOrderId,
            @RequestParam(name = "fileType", required = false) Integer fileType,
            @RequestParam(name = "attachmentId", required = false) Integer attachmentId) {

        try {
            // 1. 参数校验
            if (attachmentId == null && (workOrderId == null || fileType == null)) {
                log.warn("下载文件参数不完整: attachmentId:{}, workOrderId={}, fileType={}", attachmentId, workOrderId, fileType);
                return ResponseEntity.badRequest()
                        .body(MessageBeanT.fail("参数不完整"));
            }
            WorkOrderAttachment attachment = workOrderManageService.getAttachmentFilePath(workOrderId, fileType, attachmentId);
            // 2. 获取文件路径
            if (attachment == null) {
                log.warn("文件不存在: workOrderId={}, fileType={}", workOrderId, fileType);
                return ResponseEntity.status(HttpStatus.OK)
                        .body(MessageBeanT.noData());
            }
            String filepath = attachment.getFilePath();
            if (filepath == null || filepath.trim().isEmpty()) {
                log.error("文件路径为空: workOrderId={}, fileType={}", workOrderId, fileType);
                return ResponseEntity.status(HttpStatus.OK)
                        .body(MessageBeanT.noData());
            }

            // 3. 安全检查：防止路径遍历攻击
            Path path = Paths.get(filepath);
            if (!path.toFile().exists()) {
                log.error("文件不存在: {}", filepath);
                return ResponseEntity.status(HttpStatus.OK)
                        .body(MessageBeanT.noData());
            }

            // 4. 文件类型检测
            String filename = attachment.getFileName();
            String contentType = FileUtil.determineContentType(filename);

            // 5. 文件名编码处理（解决中文乱码）
            String encodedFilename = URLEncoder.encode(filename, StandardCharsets.UTF_8.toString())
                    .replaceAll("\\+", "%20");

            // 6. 构建文件资源
            Resource resource = new UrlResource(path.toUri());

            if (resource.exists()) {
                // 7. 响应文件下载
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_TYPE, contentType)
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + encodedFilename)
                        .body(resource);
            } else {
                log.error("文件不存在: {}", filepath);
                return ResponseEntity.status(HttpStatus.OK)
                        .body(MessageBeanT.noData());
            }

        } catch (Exception e) {
            log.error("文件下载失败: workOrderId={}, fileType={},attachmentId={}, error={}",
                    workOrderId, fileType, attachmentId,e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(MessageBeanT.fail("文件下载失败: " + e.getMessage()));
        }
    }

    /**
     * 沙箱环境/测试/生产环境验收
     */
    @PostMapping("/accept")
    public MessageBeanT accept(@Valid @RequestBody AcceptCreateDTO acceptDTO,
                               @AuthenticationPrincipal MjoysUser user){
        if(acceptDTO == null || acceptDTO.getItemList() == null || acceptDTO.getItemList().isEmpty()){
            log.error("参数错误");
            return MessageBeanT.fail("验收参数或验收项列表不能为空");
        }
        boolean success = workOrderManageService.accept(acceptDTO, user.getUsername());
        return success ? MessageBeanT.success():MessageBeanT.fail();
    }

    /**
     * 审批通过、未通过/重新提交审批/沙箱环境部署完成/测试环境部署完成/生产环境部署完成
     */
    @PostMapping("/updateStatus")
    public MessageBeanT updateStatus(@Valid @RequestBody ExamRequest examRequest,
                                     @AuthenticationPrincipal MjoysUser user){
        //如果当前状态为待审批，必须指定工程人员
        if(examRequest.getTargetStatus().equals(BusinessConstants.WorkOrder.ORDER_PENDING_SANDBOX_DEPLOY) && examRequest.getEngineerId() == null){
            return MessageBeanT.fail("请指定摸象工程人员");
        }
        boolean success = workOrderManageService.updateStatus(examRequest, user.getUsername());
        return success ? MessageBeanT.success():MessageBeanT.fail();
    }
    /**
     * 取消工单
     */
    @PostMapping("/cancel")
    public MessageBeanT cancle(@RequestParam("workOrderId") Integer workOrderId,
                               @RequestParam("message") String message,
                               @AuthenticationPrincipal MjoysUser user){
        if(workOrderId == null){
            log.error("工单id不能为空");
            return MessageBeanT.fail("工单id不能为空");
        }
        WorkOrder workOrder = workOrderMapper.selectById(workOrderId);

        if(workOrder == null){
            log.error("工单不存在");
            return MessageBeanT.fail("工单不存在");
        }
        if(workOrder.getStatus().equals(BusinessConstants.WorkOrder.ORDER_CANCELLED)){
            log.info("工单已取消");
            return MessageBeanT.success("工单已取消");
        }
        boolean success = workOrderManageService.cancel(workOrderId, message,user.getUsername());
        return success ? MessageBeanT.success():MessageBeanT.fail();
    }
    /**
     * 查询验收单
     */
    @GetMapping("/getAcceptItems")
    public MessageBeanT getAccepItems(@RequestParam("acceptFormId") Integer acceptFormId){
        return MessageBeanT.success(workOrderManageService.getAcceptItems(acceptFormId));
    }
}
