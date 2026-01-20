package com.mjoys.workshop.core.service.biz;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.enums.WorkOrderEnum;
import com.mjoys.workshop.common.exception.BusinessException;
import com.mjoys.workshop.core.dto.*;
import com.mjoys.workshop.core.dto.query.WorkOrderQuery;
import com.mjoys.workshop.core.dto.request.OrderRequest;
import com.mjoys.workshop.core.entity.*;
import com.mjoys.workshop.core.service.db.*;
import com.mjoys.workshop.core.util.WorkOrderNumberGenenator;
import com.mjoys.workshop.core.util.domain.query.PageQuery;
import com.mjoys.workshop.core.vo.*;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@Slf4j
public class WorkOrderManageService {
    @Autowired
    private WorkOrderNumberGenenator workOrderNumberGenenator;
    @Autowired
    private IWorkOrderService workOrderService;
    @Autowired
    private IWorkOrderLineResourceService lineResourceService;
    @Autowired
    private IWorkOrderServerDeviceService serverDeviceService;
    @Autowired
    private IWorkOrderDynamicService dynamicService;
    @Autowired
    private IWorkOrderVoiceResource voiceResourceService;
    @Autowired
    private IWorkOrderAttachmentService attachmentService;
    @Autowired
    private IAcceptFormService acceptFormService;
    @Autowired
    private IAcceptItemService acceptItemService;
    @Autowired
    private IBankInfoService bankInfoService;
    @Autowired
    private IUserService userService;


    @Transactional(rollbackFor = Exception.class)
    public boolean addWorkOrder(OrderRequest orderRequest, String username) {
        try {
            WorkOrderDTO workOrderDTO = orderRequest.getWorkOrderDTO();

            // 工单动态信息
            List<WorkOrderDynamic> dynamicList = new ArrayList<>();

            // 工单基本信息
            WorkOrder workOrder = BeanUtil.toBean(workOrderDTO, WorkOrder.class);
            //工单编号
            workOrder.setOrderNumber(workOrderNumberGenenator.generateOrderWithNumber());
            //银行信息
            BankInfoEntity bankInfo = bankInfoService.getById(workOrder.getBankId());
            if(bankInfo == null){
                log.error("工单银行信息不存在: {}", workOrder.getBankId());
                throw new BusinessException("工单银行信息不存在");
            }
            UserEntity userInfo = userService.getUserInfo(new UserDto().setId(workOrderDTO.getEngineerId()));

            workOrder.setStatus(BusinessConstants.WorkOrder.ORDER_WAIT_APPROVAL)
                    .setCreator(username)
                    .setUpdater(username)
                    .setBankManagerId(Integer.valueOf(bankInfo.getOperationManagerId()))
                    .setDirectorId(workOrder.getEngineerId());
            workOrderService.save(workOrder);

            //工单id
            Integer workOrderId = workOrder.getId();

            //设置清单文件状态为使用中
            if(workOrderDTO.getAttachmentId() != null){
                attachmentService.updateById(new WorkOrderAttachment().setId(workOrderDTO.getAttachmentId()).setWorkOrderId(workOrderId).setStatus(BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE));
            }

            dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                    .setOperateInfo(username + "创建了工单：" + workOrder.getOrderNumber()));

            WorkOrderVoiceResource voiceResource = BeanUtil.toBean(orderRequest.getVoiceResourceDTO(), WorkOrderVoiceResource.class);
            //保存工单语音资源信息
            if(voiceResource != null){
                voiceResourceService.save(voiceResource.setWorkOrderId(workOrderId));
                dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                        .setOperateInfo(username + "保存了工单"+ workOrder.getOrderNumber() +"的语音资源信息"));
            }
            // 保存工单线路信息
            if(CollectionUtils.isNotEmpty(orderRequest.getLineResourceList())){
                lineResourceService.saveBatch(orderRequest.getLineResourceList().stream().map(lineResource -> {
                    WorkOrderLineResource workOrderLineResource = BeanUtil.toBean(lineResource, WorkOrderLineResource.class);
                    return workOrderLineResource.setWorkOrderId(workOrderId);
                }).collect(Collectors.toList()));
                dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                        .setOperateInfo(username + "保存了工单" + workOrder.getOrderNumber() + "的线路信息"));
            }

            // 保存工单设备信息
            if(CollectionUtils.isNotEmpty(orderRequest.getServerDeviceList())){
                serverDeviceService.saveBatch((orderRequest.getServerDeviceList().stream().map( serverDevice -> {
                    WorkOrderServerDevice workOrderServerDevice = BeanUtil.toBean(serverDevice, WorkOrderServerDevice.class);
                    return workOrderServerDevice.setWorkOrderId(workOrderId);
                }).collect(Collectors.toList())));
                dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                        .setOperateInfo(username + "保存了工单" + workOrder.getOrderNumber() + "的设备信息"));
            }
            // 记录日志到工单状态表
            dynamicService.saveBatch(dynamicList);

            return true;
        } catch (Exception e) {
            log.error("工单创建失败: {}", e.getMessage(), e);
            throw new BusinessException("工单创建失败");
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean updateWorkOrder(WorkOrderDTO workOrderDTO,
                                   WorkOrderVoiceResourceDTO voiceResourceDTO,
                                   List<WorkOrderLineResourceDTO> lineResourceList,
                                   List<WorkOrderServerDeviceDTO> serverDeviceList,
                                   String username) {
        try {
            Integer workOrderId = workOrderDTO.getId();
            WorkOrder old = workOrderService.getById(workOrderId);
            if(old == null){
                log.error("工单不存在: {}", workOrderId);
                throw new BusinessException("工单不存在");
            }
            List<WorkOrderDynamic> dynamicList = new ArrayList<>();
            String oldFilePathToDelete = null; // 记录待删除的旧文件路径

            // 1. 先查询现有附件信息，不立即删除
            WorkOrderAttachment existingAttachment = attachmentService.getOne(
                    new QueryWrapper<WorkOrderAttachment>().lambda()
                            .eq(WorkOrderAttachment::getWorkOrderId, workOrderId)
                            .eq(WorkOrderAttachment::getAttachmentType,
                                    BusinessConstants.WorkOrderAttachment.ATTACHMENT_TYPE_LIST)
                            .eq(WorkOrderAttachment::getStatus,
                                    BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE)
            );

            // 2. 处理附件逻辑变更
            if (workOrderDTO.getAttachmentId() != null) {
                if (existingAttachment == null) {
                    WorkOrderAttachment newAttachment = new WorkOrderAttachment()
                            .setId(workOrderDTO.getAttachmentId())
                            .setWorkOrderId(workOrderId)
                            .setStatus(BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE);
                    attachmentService.updateById(newAttachment);
                } else if (!workOrderDTO.getAttachmentId().equals(existingAttachment.getId())) {
                    // 附件变更，记录旧文件路径供事务提交后删除
                    oldFilePathToDelete = existingAttachment.getFilePath();

                    // 更新附件关联
                    WorkOrderAttachment newAttachment = new WorkOrderAttachment()
                            .setId(workOrderDTO.getAttachmentId())
                            .setWorkOrderId(workOrderId)
                            .setStatus(BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE);
                    attachmentService.updateById(newAttachment);

                    // 移除旧附件记录
                    attachmentService.removeById(existingAttachment.getId());
                }
                //附件未变化时，不做处理
            } else if(existingAttachment != null ) {
                //把附件清空
                oldFilePathToDelete = existingAttachment.getFilePath();
                attachmentService.removeById(existingAttachment.getId());
                // 如果要强制设置为 null，需要使用 UpdateWrapper
                workOrderService.update(new WorkOrder().setAttachmentId(null),
                        new UpdateWrapper<WorkOrder>().eq("id", workOrderId));
            }

            // 3. 更新工单基本信息（核心操作前置）
            WorkOrder workOrder = BeanUtil.toBean(workOrderDTO, WorkOrder.class);
            workOrder.setUpdater(username);
            workOrderService.updateById(workOrder);
            dynamicList.add(new WorkOrderDynamic()
                    .setWorkOrderId(workOrderId)
                    .setOperateInfo(username + "编辑了工单：" + old.getOrderNumber()));

            //删除旧线路信息
            lineResourceService.remove(new QueryWrapper<WorkOrderLineResource>().lambda()
                    .eq(WorkOrderLineResource::getWorkOrderId, workOrderId));
            //删除旧设备信息
            serverDeviceService.remove(new QueryWrapper<WorkOrderServerDevice>().lambda()
                    .eq(WorkOrderServerDevice::getWorkOrderId, workOrderId));
            // 4. 重建相关资源
            if (CollectionUtils.isNotEmpty(lineResourceList)) {
                List<WorkOrderLineResource> resourceList = lineResourceList.stream().map(lineResource -> {
                    WorkOrderLineResource workOrderLineResource = BeanUtil.toBean(lineResource, WorkOrderLineResource.class);
                    return workOrderLineResource.setWorkOrderId(workOrderId);
                }).collect(Collectors.toList());
                updateLineResources(workOrderId, resourceList, dynamicList, username);
            }

            if (CollectionUtils.isNotEmpty(serverDeviceList)) {
                List<WorkOrderServerDevice> deviceList = serverDeviceList.stream().map(device -> {
                    WorkOrderServerDevice serverDevice = BeanUtil.toBean(device, WorkOrderServerDevice.class);
                    return serverDevice.setWorkOrderId(workOrderId);
                }).collect(Collectors.toList());
                updateServerDevices(workOrderId, deviceList, dynamicList, username);
            }

            if (voiceResourceDTO != null) {
                voiceResourceService.updateById(BeanUtil.toBean(voiceResourceDTO, WorkOrderVoiceResource.class)
                        .setWorkOrderId(workOrderId));
                dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                        .setOperateInfo(username + "更新了工单的语音资源信息"));
            }

            // 5. 保存操作日志
            dynamicService.saveBatch(dynamicList);

            // 6. 事务提交后处理文件删除
            if (oldFilePathToDelete != null) {
                handleAttachmentUpdate(oldFilePathToDelete);
            }
            return true;
        } catch (Exception e) {
            log.error("工单编辑失败, workOrderId: {}", workOrderDTO.getId(), e);
            throw new BusinessException("工单编辑失败");
        }
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleAttachmentUpdate(String oldFilePathToDelete) {
        try {
            // 只有事务提交后才执行文件操作
            CompletableFuture.runAsync(() -> {
                cn.hutool.core.io.FileUtil.del(oldFilePathToDelete);
                log.info("旧文件删除成功: {}", oldFilePathToDelete);
            });
        } catch (Exception e) {
            log.error("旧文件删除任务提交失败: {}", oldFilePathToDelete, e);
        }
    }

    //删除并重建线路资源
    private void updateLineResources(Integer workOrderId,
                                     List<WorkOrderLineResource> lineResourceList,
                                     List<WorkOrderDynamic> dynamicList,
                                     String username) {
        if (CollectionUtils.isNotEmpty(lineResourceList)) {
            lineResourceList.forEach(item -> item.setWorkOrderId(workOrderId));
            lineResourceService.saveBatch(lineResourceList);
            dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                    .setOperateInfo(username + "更新了工单的线路资源信息"));
        }
    }

    //删除并重建设备资源
    private void updateServerDevices(Integer workOrderId,
                                     List<WorkOrderServerDevice> serverDeviceList,
                                     List<WorkOrderDynamic> dynamicList,
                                     String username) {
        if (CollectionUtils.isNotEmpty(serverDeviceList)) {
            serverDeviceList.forEach(item -> item.setWorkOrderId(workOrderId));
            serverDeviceService.saveBatch(serverDeviceList);
            dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                    .setOperateInfo(username + "更新了工单的设备资源信息"));
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public int saveFileInfo(String fileName, String filePath, Integer workOrderId, Integer fileType, String username) {
        WorkOrderAttachment attachment = new WorkOrderAttachment();
        attachment.setFileName(fileName);
        attachment.setFilePath(filePath);
        attachment.setWorkOrderId(workOrderId !=  null ? workOrderId : 0);
        attachment.setAttachmentType(fileType);
        attachment.setStatus(Objects.equals(fileType, BusinessConstants.WorkOrderAttachment.ATTACHMENT_TYPE_LIST) ? BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_NOT_USE : BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE);
        attachmentService.save(attachment);
        dynamicService.save(new WorkOrderDynamic().setWorkOrderId(workOrderId != null ? workOrderId : 0).setAttachmentId(attachment.getId()).setOperateInfo(username + "上传了" +WorkOrderEnum.AttachmentType.getByCode(fileType).getDesc() + "：" + fileName));
        return attachment.getId();
    }

    public WorkOrderDetailVO getWorkOrderDetail(Integer id) {
        //查询工单基本信息
        WorkOrder workOrder = workOrderService.getById(id);
        if(workOrder == null){
            log.error("工单不存在, id: {}", id);
            return null;
        }
        WorkOrderDetailVO workOrderDetailVO = BeanUtil.toBean(workOrder, WorkOrderDetailVO.class);
        //设置工单名称、银行名称、清单文件名称、负责人名称
        //查询银行相关信息
        BankInfoVo bank = bankInfoService.getBankInfo(new BankInfoDto().setId(workOrder.getBankId()));
        if(bank == null){
            log.error("银行不存在, id: {}", workOrder.getBankId());
            throw new BusinessException("银行不存在");
        }

        //银行名称
        String bankName = bank.getBankName();
        List<UserEntity> userInfo = userService.getUserInfoByIdList(Arrays.asList(workOrder.getDirectorId(), workOrder.getEngineerId()));
        Map<Integer, String> userMap = userInfo.stream().collect(Collectors.toMap(UserEntity::getId, UserEntity::getName));
        workOrderDetailVO.setOrderName(bankName + WorkOrderEnum.OrderType.getByCode(workOrder.getType()).getDesc() + "工单");
        workOrderDetailVO.setBankName(bankName);
        workOrderDetailVO.setBankNumber(bank.getBankNumber());
        workOrderDetailVO.setEngineerName(userMap.get(workOrder.getEngineerId()));
        workOrderDetailVO.setDirectorName(userMap.get(workOrder.getDirectorId()));
        if(workOrder.getAttachmentId() != null){
            //设置原始清单文件名
            workOrderDetailVO.setOriginalFileName(attachmentService.getById(workOrder.getAttachmentId()).getFileName());
            workOrderDetailVO.setAttachmentName(bankName + "账号清单");
        }
        return workOrderDetailVO;
    }

    public WorkOrderOtherVO getWorkOrderOtherInfo(Integer id) {
        WorkOrderOtherVO workOrderOtherVO = new WorkOrderOtherVO();
        //查询语音资源信息
         WorkOrderVoiceResource voiceResource = voiceResourceService.lambdaQuery().eq(WorkOrderVoiceResource::getWorkOrderId, id).one();
         if (voiceResource != null){
             workOrderOtherVO.setVoiceResourceVO(BeanUtil.toBean(voiceResource, WorkOrderVoiceResourceVO.class));
         }
        //查询线路资源信息
        List<WorkOrderLineResource> lineResourceList = lineResourceService.lambdaQuery().eq(WorkOrderLineResource::getWorkOrderId, id).list();
         if (CollectionUtils.isNotEmpty(lineResourceList)){
             workOrderOtherVO.setLineResourceVOList(BeanUtil.copyToList(lineResourceList, WorkOrderLineResourceVO.class));
         }
        //查询设备信息
        List<WorkOrderServerDevice> serverDeviceList = serverDeviceService.lambdaQuery().eq(WorkOrderServerDevice::getWorkOrderId, id).list();
         if (CollectionUtils.isNotEmpty(serverDeviceList)){
             workOrderOtherVO.setServerDeviceVOList(BeanUtil.copyToList(serverDeviceList, WorkOrderServerDeviceVO.class));
         }
        return workOrderOtherVO;
    }

    public boolean addRemark(Integer id, String remark, String username) {
        return dynamicService.save(new WorkOrderDynamic().setWorkOrderId(id).setOperateInfo(username + "添加了备注：" + remark));
    }

    public PageDTO<WorkOrderDynamicVO> getWorkOrderDynamic(PageQuery pageQuery, Integer id) {
        Page<WorkOrderDynamic> page = dynamicService.lambdaQuery().eq(WorkOrderDynamic::getWorkOrderId, id)
                .page(pageQuery.toMpPage("operate_time", false));
        return PageDTO.of(page,WorkOrderDynamicVO.class);
    }

    public WorkOrderAttachment getAttachmentFilePath(Integer workOrderId, Integer fileType, Integer attachmentId) {
        if (attachmentId != null) {
            return attachmentService.getById(attachmentId);
        }else {
            return attachmentService.lambdaQuery().eq(WorkOrderAttachment::getWorkOrderId, workOrderId)
                    .eq(WorkOrderAttachment::getAttachmentType, fileType)
                    .one();
        }
    }

    public boolean isWorkOrderExist(Integer workOrderId) {
        return workOrderService.lambdaQuery().eq(WorkOrder::getId, workOrderId).exists();
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean accept(AcceptCreateDTO acceptDTO, String username) {
        try {
            //遍历验收单，确定是通过还是不通过
            boolean pass = acceptDTO.getItemList().stream()
                    .noneMatch(item -> BusinessConstants.Accept.ACCEPT_RESULT_NOT_PASS.equals(item.getItemResult()));

            WorkOrder workOrder = workOrderService.getById(acceptDTO.getWorkOrderId());
            if(workOrder == null){
                throw new BusinessException("工单不存在");
            }
            if ((acceptDTO.getAcceptType().equals(BusinessConstants.Accept.ACCEPT_TYPE_SANDBOX) &&
                    !workOrder.getStatus().equals(BusinessConstants.WorkOrder.ORDER_SANDBOX_ACCEPT)) ||
                    (acceptDTO.getAcceptType().equals(BusinessConstants.Accept.ACCEPT_TYPE_PRODUCT) &&
                            !workOrder.getStatus().equals(BusinessConstants.WorkOrder.ORDER_PRODUCT_ACCEPT))) {
                throw new BusinessException("工单状态异常：验收类型与工单状态不匹配");
            }
            //更新工单状态
            boolean update = workOrderService.updateById(workOrder.setStatus(pass ? workOrder.getStatus() +1 : workOrder.getStatus() -1)
                    .setUpdater(username)
                    .setDirectorId(generateDirector(acceptDTO.getAcceptType(), pass, workOrder)));
            if(!update){
                throw new BusinessException("工单状态更新失败");
            }
            //保存验收单基本信息
            AcceptForm acceptForm = new AcceptForm();
            acceptForm.setWorkOrderId(acceptDTO.getWorkOrderId())
                    .setAcceptType(acceptDTO.getAcceptType())
                    .setAcceptor(username)
                    .setOverallRemark(acceptDTO.getOverallRemark())
                    .setOverallResult(pass ? BusinessConstants.Accept.ACCEPT_RESULT_PASS : BusinessConstants.Accept.ACCEPT_RESULT_NOT_PASS);
            acceptFormService.save(acceptForm);
            //保存验收单明细
            List<AcceptItem> itemList = new ArrayList<>(acceptDTO.getItemList().size());
            acceptDTO.getItemList().forEach(item -> itemList.add(new AcceptItem().setAcceptFormId(acceptForm.getId()).setItemIndex(item.getItemIndex()).setItemResult(item.getItemResult()).setItemRemark(item.getItemRemark())));
            acceptItemService.saveBatch(itemList);
            String operateInfo = generateDynamic(username, acceptDTO.getAcceptType(), pass);
            dynamicService.save(new WorkOrderDynamic().setWorkOrderId(acceptDTO.getWorkOrderId()).setOperateInfo(operateInfo).setAcceptFormId(acceptForm.getId()));
            return true;
        } catch (Exception e) {
            log.error("保存验收单失败", e);
            throw new BusinessException("保存验收单失败");
        }
    }

    private Integer generateDirector(Integer acceptType, boolean pass, WorkOrder workOrder) {
        if(acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_SANDBOX)){
            return workOrder.getEngineerId();
        }else if(acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_PRODUCT)){
            return pass ? workOrder.getBankManagerId(): workOrder.getEngineerId();
        }
        throw new BusinessException("未知的验收类型");
    }

    private String generateDynamic(String username, Integer acceptType, boolean pass) {
        String isPass = pass ? "通过" : "不通过";
        String acceptString = null;
        if(acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_SANDBOX)){
            acceptString = "在沙箱环境";
        }else if(acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_PRODUCT)){
            acceptString = "在生产环境";
        }else{
            throw new BusinessException("未知的验收类型");
        }
        return username + acceptString + "已验收，验收结果：" + isPass;
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean updateStatus(Integer workOrderId, Integer isPass, String message, String username) {
        WorkOrder workOrder = workOrderService.getById(workOrderId);
        if(workOrder == null){
            throw new BusinessException("工单不存在");
        }
        Integer status = workOrder.getStatus();
        String operateType = generateOperateType(status,isPass);
        if(status.equals(BusinessConstants.WorkOrder.ORDER_APPROVAL_REJECTED) && isPass == 0){
            throw new BusinessException("不能对已拒绝的工单进行此操作");
        }

        Integer targetStatus = isPass == 1 ? status + 1 : status - 1;
        Integer directorId = BusinessConstants.WorkOrderManagerStatus.ENGINEER_STATUSES.contains(targetStatus) ? workOrder.getEngineerId() : workOrder.getBankManagerId();

        workOrderService.updateById(workOrder.setStatus(targetStatus).setUpdater(username).setDirectorId(directorId));
        //保存动态
        dynamicService.save(new WorkOrderDynamic().setWorkOrderId(workOrderId).setOperateInfo(username + operateType + message));

        return true;
    }


    private String generateOperateType(Integer status, Integer isPass) {
        if(status.equals(BusinessConstants.WorkOrder.ORDER_APPROVAL_REJECTED) && isPass == 1){
            return "提交审批了工单，备注：";
        } else if(status.equals(BusinessConstants.WorkOrder.ORDER_WAIT_APPROVAL)){
            return isPass == 1 ? "审批通过了工单，审批意见：" : "拒绝了工单，审批意见：";
        } else if(status.equals(BusinessConstants.WorkOrder.ORDER_SANDBOX_DEPLOY)){
            return "完成了沙箱环境部署，备注：";
        } else if(status.equals(BusinessConstants.WorkOrder.ORDER_PRODUCT_DEPLOY)){
            return "完成了线上环境部署，备注：";
        }else {
            throw new BusinessException("未知的工单状态");
        }
    }

    public PageDTO<WorkOrderVO> getWorkOrderList(WorkOrderQuery pageQuery) {
        String query = pageQuery.getQuery();
        Page<WorkOrder> page = workOrderService.lambdaQuery()
                .and(StringUtil.isNotBlank(query), q -> q
                        .like(WorkOrder::getOrderNumber, query)
                        .or()
                        .like(WorkOrder::getRemark, query)
                )
                .eq(pageQuery.getBankId() != null, WorkOrder::getBankId, pageQuery.getBankId())
                .eq(pageQuery.getType() != null, WorkOrder::getType, pageQuery.getType())
                .in(pageQuery.getStatus() != null,WorkOrder::getStatus, pageQuery.getStatus())
                .eq(pageQuery.getDirectorId() != null, WorkOrder::getDirectorId, pageQuery.getDirectorId())
                .page(pageQuery.toMpPage("update_time", false));
        List<WorkOrder> records = page.getRecords();
        if(records.isEmpty()){
            return PageDTO.empty(page);
        }
        //查询银行信息
        List<Integer> bankIdList = records.stream().map(WorkOrder::getBankId).distinct().collect(Collectors.toList());
        Map<Integer, String> bankMap = new HashMap<>();
        if(!bankIdList.isEmpty()){
            List<BankInfoEntity> bankInfoEntities = bankInfoService.getBaseMapper().selectBatchIds(bankIdList);
            bankMap = bankInfoEntities.stream().collect(Collectors.toMap(BankInfoEntity::getId, BankInfoEntity::getBankName));
        }
        //查询用户信息
        List<Integer> userIdList = records.stream().map(WorkOrder::getDirectorId).distinct().collect(Collectors.toList());
        Map<Integer, String> userMap = new HashMap<>(userIdList.size());
        if(!userIdList.isEmpty()){
            List<UserEntity> userEntities = userService.getBaseMapper().selectBatchIds(userIdList);
            userMap = userEntities.stream().collect(Collectors.toMap(UserEntity::getId, UserEntity::getName));
        }
        //封装VO
        Map<Integer, String> bankMap1 = bankMap;
        Map<Integer, String> userMap1 = userMap;
        List<WorkOrderVO> list = records.stream().map(record -> {
            WorkOrderVO vo = BeanUtil.toBean(record, WorkOrderVO.class);
            vo.setBankName(bankMap1.getOrDefault(record.getBankId(), ""));
            vo.setDirectorName(userMap1.getOrDefault(record.getDirectorId(), ""));
            return vo;
        }).collect(Collectors.toList());
        return PageDTO.of(page,list);
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean cancel(Integer workOrderId, String message, String username) {
        workOrderService.updateById(new WorkOrder().setId(workOrderId).setStatus(BusinessConstants.WorkOrder.ORDER_CANCELED));
        dynamicService.save(new WorkOrderDynamic().setWorkOrderId(workOrderId).setOperateInfo(username + "取消了工单，审批意见：" + message));
        return true;
    }

    public AcceptVO getAcceptItems(Integer acceptFormId) {
        AcceptForm acceptForm = acceptFormService.getById(acceptFormId);
        List<AcceptItem> itemList = acceptItemService.lambdaQuery().eq(AcceptItem::getAcceptFormId, acceptFormId).list();
        if(acceptForm == null || CollectionUtils.isEmpty(itemList)){
            throw new BusinessException("验收单不存在");
        }
        return new AcceptVO().setAcceptItems(BeanUtil.copyToList(itemList, AcceptItemVO.class)).setOverallRemark(acceptForm.getOverallRemark());
    }
}
