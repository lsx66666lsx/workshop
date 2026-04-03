package com.mjoys.workshop.core.service.biz;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.enums.WorkOrderEnum;
import com.mjoys.workshop.common.event.AttachmentDeleteEvent;
import com.mjoys.workshop.common.exception.BusinessException;
import com.mjoys.workshop.core.dto.*;
import com.mjoys.workshop.core.dto.query.WorkOrderQuery;
import com.mjoys.workshop.core.dto.request.ExamRequest;
import com.mjoys.workshop.core.dto.request.OrderRequest;
import com.mjoys.workshop.core.entity.*;
import com.mjoys.workshop.core.service.async.AsyncWecomService;
import com.mjoys.workshop.core.service.db.*;
import com.mjoys.workshop.core.util.WorkOrderNumberGenenator;
import com.mjoys.workshop.core.util.WorkOrderStatusRules;
import com.mjoys.workshop.core.util.domain.query.PageQuery;
import com.mjoys.workshop.core.vo.*;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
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
    private IWorkOrderVoiceResourceService voiceResourceService;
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
    @Autowired
    private RobotManageService robotManageService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private AsyncWecomService asyncWecomService;
    @Autowired
    private IReleaseVersionService releaseVersionService;


    @Transactional(rollbackFor = Exception.class)
    public boolean addWorkOrder(OrderRequest orderRequest, Integer userId, String username) {
        try {
            // 工单基本信息
            WorkOrder workOrder = BeanUtil.toBean(orderRequest.getWorkOrderDTO(), WorkOrder.class);
            // 工单动态信息
            List<WorkOrderDynamic> dynamicList = new ArrayList<>();


            //工单编号
            workOrder.setOrderNumber(workOrderNumberGenenator.generateOrderWithNumber());

            //银行信息
            Integer bankId = workOrder.getBankId();
            BankInfoEntity bankInfo = bankInfoService.getById(bankId);
            if (bankInfo == null) {
                log.error("工单银行信息不存在: {}", bankId);
                throw new BusinessException("工单银行信息不存在");
            }

            workOrder.setStatus(BusinessConstants.WorkOrder.ORDER_PENDING_APPROVAL)
                    .setCreator(username)
                    .setCreatorId(userId)
                    .setUpdater(username)
                    .setBankManagerId(Integer.valueOf(bankInfo.getOperationManagerId()))
                    .setDirectorId(BusinessConstants.WorkOrder.FIRST_DEPLOY_ORDER_DEFAULT_USER_ID);
            workOrderService.save(workOrder);

            //工单id
            Integer workOrderId = workOrder.getId();

            //设置清单文件状态为使用中
            if (workOrder.getAttachmentId() != null) {
                attachmentService.updateById(new WorkOrderAttachment().setId(workOrder.getAttachmentId()).setWorkOrderId(workOrderId).setStatus(BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE));
            }

            dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                    .setOperateInfo(username + "创建了工单：" + workOrder.getOrderNumber()));

            WorkOrderVoiceResource voiceResource = BeanUtil.toBean(orderRequest.getVoiceResourceDTO(), WorkOrderVoiceResource.class);
            voiceResource.setBankId(bankId).setWorkOrderId(workOrderId);
            //保存工单语音资源信息
            voiceResourceService.save(voiceResource);

            WorkOrderVoiceResource bankResource = voiceResourceService.lambdaQuery().eq(WorkOrderVoiceResource::getBankId, voiceResource.getBankId()).isNull(WorkOrderVoiceResource::getWorkOrderId).one();
            if (bankResource != null) {
                voiceResourceService.updateById(voiceResource.setId(bankResource.getId()).setWorkOrderId(null));
            } else {
                voiceResourceService.save(voiceResource.setBankId(bankId).setWorkOrderId(null).setId(null));
            }
            dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                    .setOperateInfo(username + "保存了工单" + workOrder.getOrderNumber() + "的语音资源信息"));

            // 保存工单线路信息
            if (CollectionUtils.isNotEmpty(orderRequest.getLineResourceList())) {
                lineResourceService.saveBatch(orderRequest.getLineResourceList().stream().map(lineResource -> {
                    WorkOrderLineResource workOrderLineResource = BeanUtil.toBean(lineResource, WorkOrderLineResource.class);
                    return workOrderLineResource.setWorkOrderId(workOrderId).setBankId(bankId);
                }).collect(Collectors.toList()));
                dynamicList.add(new WorkOrderDynamic().setWorkOrderId(workOrderId)
                        .setOperateInfo(username + "保存了工单" + workOrder.getOrderNumber() + "的线路信息"));
            }

            // 记录日志到工单状态表
            dynamicService.saveBatch(dynamicList);

            // 发送企业微信消息通知负责人
            try {
                // 获取银行名称
                String bankName = bankInfo.getBankName();
                // 获取工单编号
                String orderNumber = workOrder.getOrderNumber();
                // 获取负责人ID
                Integer directorId = workOrder.getDirectorId();
                // 获取负责人信息
                UserEntity director = userService.getUserInfo(new UserDto().setId(directorId));
                if (director != null && StringUtils.isNotBlank(director.getWxUserId())) {
                    // 构建消息内容
                    String content = "您有一个" + bankName + "首次部署工单需要审批，请审批并安排工程人员；工单编号：" + orderNumber;
                    // 异步发送消息
                    asyncWecomService.sendTextMessageAsync(WorkOrderEnum.OrderType.DEPLOY.getDesc(), bankName, director.getWxUserId(), content, workOrderId);
                    log.info("已提交异步任务发送企业微信消息，工单编号：{}", orderNumber);
                }
            } catch (Exception e) {
                log.error("发送企业微信消息异常: {}", e.getMessage(), e);
                // 发送消息失败不影响工单创建
            }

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
                                   String username) {
        try {
            Integer workOrderId = workOrderDTO.getId();
            WorkOrder old = workOrderService.getById(workOrderId);
            if (old == null) {
                log.error("工单不存在: {}", workOrderId);
                throw new BusinessException("工单不存在");
            }
            List<WorkOrderDynamic> dynamicList = new ArrayList<>();

            List<String> oldFilePathToDelete = new ArrayList<>(); // 记录待删除的旧文件路径

            Integer oldAttachmentId = old.getAttachmentId();
            Integer newAttachmentId = workOrderDTO.getAttachmentId();
            //旧工单附件id是否与新工单附件id一致
            if (!Objects.equals(oldAttachmentId, newAttachmentId)) {
                //不一致，如果旧工单附件id不为null，删除旧工单附件,并记录要删除的文件
                if (oldAttachmentId != null) {
                    oldFilePathToDelete.add(attachmentService.getById(old.getAttachmentId()).getFilePath());
                    acceptItemService.removeById(old.getAttachmentId());
                }
                //新工单附件id不为null，更新新工单附件状态为使用中
                if (newAttachmentId != null) {
                    attachmentService.updateById(new WorkOrderAttachment().setId(newAttachmentId).setStatus(BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE));
                } else {
                    //新工单附件为null，则更新工单中附件id为null
                    //如果要强制设置为 null，需要使用 UpdateWrapper
                    workOrderService.update(new WorkOrder().setAttachmentId(null), new UpdateWrapper<WorkOrder>().eq("id", workOrderId));
                }
            }

            // 3. 更新工单基本信息（核心操作前置）
            WorkOrder workOrder = BeanUtil.toBean(workOrderDTO, WorkOrder.class);
            workOrder.setUpdater(username);
            workOrderService.updateById(workOrder);
            dynamicList.add(new WorkOrderDynamic()
                    .setWorkOrderId(workOrderId)
                    .setOperateInfo(username + "编辑了工单：" + old.getOrderNumber()));

            //删除旧线路信息
            lineResourceService.remove(new UpdateWrapper<WorkOrderLineResource>().lambda()
                    .eq(WorkOrderLineResource::getWorkOrderId, workOrderId));
            // 4. 重建相关资源
            if (CollectionUtils.isNotEmpty(lineResourceList)) {
                List<WorkOrderLineResource> resourceList = lineResourceList.stream().map(lineResource -> {
                    WorkOrderLineResource workOrderLineResource = BeanUtil.toBean(lineResource, WorkOrderLineResource.class);
                    return workOrderLineResource.setWorkOrderId(workOrderId);
                }).collect(Collectors.toList());
                updateLineResources(workOrderId, resourceList, dynamicList, username);
            }

            WorkOrderVoiceResource voiceResource = BeanUtil.toBean(voiceResourceDTO, WorkOrderVoiceResource.class);
            //更新语音资源信息
            UpdateWrapper<WorkOrderVoiceResource> workOrderVoiceResourceUpdateWrapper = new UpdateWrapper<>();
            workOrderVoiceResourceUpdateWrapper.lambda()
                    .eq(WorkOrderVoiceResource::getWorkOrderId, workOrderId);
            voiceResourceService.update(voiceResource, workOrderVoiceResourceUpdateWrapper);
            workOrderVoiceResourceUpdateWrapper.lambda().eq(WorkOrderVoiceResource::getBankId, workOrder.getBankId())
                    .isNull(WorkOrderVoiceResource::getWorkOrderId);
            voiceResourceService.update(voiceResource, workOrderVoiceResourceUpdateWrapper);

            // 5. 保存操作日志
            dynamicService.saveBatch(dynamicList);

            // 6. 事务提交后处理文件删除
            if (!oldFilePathToDelete.isEmpty()) {
                // 使用事件发布机制，而非直接调用
                applicationEventPublisher.publishEvent(new AttachmentDeleteEvent(oldFilePathToDelete));
            }
            return true;
        } catch (Exception e) {
            log.error("工单编辑失败, workOrderId: {}", workOrderDTO.getId(), e);
            throw new BusinessException("工单编辑失败");
        }
    }

    //重建线路资源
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

    @Transactional(rollbackFor = Exception.class)
    public int saveFileInfo(String fileName, String filePath, Integer workOrderId, Integer bankId, Integer fileType, String username) {
        WorkOrderAttachment attachment = new WorkOrderAttachment();
        attachment.setFileName(fileName);
        attachment.setFilePath(filePath);
        attachment.setWorkOrderId(workOrderId != null && fileType.equals(BusinessConstants.WorkOrderAttachment.ATTACHMENT_TYPE_NORMAL) ? workOrderId : null);
        attachment.setBankId(bankId);
        attachment.setAttachmentType(fileType);
        attachment.setStatus(fileType.equals(BusinessConstants.WorkOrderAttachment.ATTACHMENT_TYPE_NORMAL) ? BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE : BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_NOT_USE);
        attachmentService.save(attachment);
        dynamicService.save(new WorkOrderDynamic().setWorkOrderId(workOrderId).setBankId(bankId).setAttachmentId(attachment.getId()).setOperateInfo(username + "上传了" + WorkOrderEnum.AttachmentType.getByCode(fileType).getDesc() + "：" + fileName));
        return attachment.getId();
    }

    public WorkOrderDetailVO getWorkOrderDetail(Integer id) {
        //查询工单基本信息
        WorkOrder workOrder = workOrderService.getById(id);
        if (workOrder == null) {
            log.error("工单不存在, id: {}", id);
            return null;
        }
        WorkOrderDetailVO workOrderDetailVO = BeanUtil.toBean(workOrder, WorkOrderDetailVO.class);
        //设置工单名称、银行名称、清单文件名称、负责人名称
        //查询银行相关信息
        BankInfoVo bank = bankInfoService.getBankInfo(new BankInfoDto().setId(workOrder.getBankId()));
        if (bank == null) {
            log.error("银行不存在, id: {}", workOrder.getBankId());
            throw new BusinessException("银行不存在");
        }

        String bankName = bank.getBankName();
        List<UserEntity> userInfo = userService.getUserInfoByIdList(Arrays.asList(workOrder.getDirectorId(), workOrder.getEngineerId()));
        Map<Integer, String> userMap = userInfo.stream().collect(Collectors.toMap(UserEntity::getId, UserEntity::getName));
        //工单名称
        workOrderDetailVO.setOrderName(bankName + WorkOrderEnum.OrderType.getByCode(workOrder.getType()).getDesc() + "工单");
        //银行名称
        workOrderDetailVO.setBankName(bankName);
        //银行编号
        workOrderDetailVO.setBankNumber(bank.getBankNumber());
        //工程人员名称
        workOrderDetailVO.setEngineerName(userMap.getOrDefault(workOrder.getEngineerId(), ""));
        //负责人名称
        workOrderDetailVO.setDirectorName(userMap.getOrDefault(workOrder.getDirectorId(), ""));
        if (workOrder.getAttachmentId() != null) {
            //设置原始清单文件名
            workOrderDetailVO.setOriginalFileName(attachmentService.getById(workOrder.getAttachmentId()).getFileName());
            workOrderDetailVO.setAttachmentName(bankName + "账号清单");
        }
        //版本信息
        List<ReleaseVersionEntity> releaseVersionEntities = releaseVersionService.listByIds(new HashSet<>(Arrays.asList(workOrder.getXxmVersionId(), workOrder.getQaVersionId(), workOrder.getAsrVersionId(), workOrder.getTtsVersionId())));
        if (!releaseVersionEntities.isEmpty()) {
            Map<Integer, String> map = releaseVersionEntities.stream().collect(Collectors.toMap(ReleaseVersionEntity::getId, ReleaseVersionEntity::getReleaseVersion));
            workOrderDetailVO.setXxmVersion(map.getOrDefault(workOrder.getXxmVersionId(), ""));
            workOrderDetailVO.setQaVersion(map.getOrDefault(workOrder.getQaVersionId(), ""));
            workOrderDetailVO.setAsrVersion(map.getOrDefault(workOrder.getAsrVersionId(), ""));
            workOrderDetailVO.setTtsVersion(map.getOrDefault(workOrder.getTtsVersionId(), ""));
        }
        workOrderDetailVO.setBizName(robotManageService.getBizName(workOrder.getBizId()));
        return workOrderDetailVO;
    }

    public WorkOrderOtherVO getWorkOrderOtherInfo(Integer id) {
        WorkOrderOtherVO workOrderOtherVO = new WorkOrderOtherVO();
        //查询语音资源信息
        WorkOrderVoiceResource voiceResource = voiceResourceService.lambdaQuery().eq(WorkOrderVoiceResource::getWorkOrderId, id).one();
        if (voiceResource != null) {
            workOrderOtherVO.setVoiceResourceVO(BeanUtil.toBean(voiceResource, WorkOrderVoiceResourceVO.class));
        }
        //查询线路资源信息
        List<WorkOrderLineResource> lineResourceList = lineResourceService.lambdaQuery().eq(WorkOrderLineResource::getWorkOrderId, id).list();
        if (CollectionUtils.isNotEmpty(lineResourceList)) {
            workOrderOtherVO.setLineResourceVOList(BeanUtil.copyToList(lineResourceList, WorkOrderLineResourceVO.class));
        }
        //查询设备信息
        List<WorkOrderServerDevice> serverDeviceList = serverDeviceService.lambdaQuery().eq(WorkOrderServerDevice::getBankId, workOrderService.getById(id).getBankId()).list();
        if (CollectionUtils.isNotEmpty(serverDeviceList)) {
            workOrderOtherVO.setServerDeviceVOList(BeanUtil.copyToList(serverDeviceList, WorkOrderServerDeviceVO.class));
        }
        return workOrderOtherVO;
    }

    public boolean addRemark(Integer workOrderId, Integer bankId, String remark, String username) {
        return dynamicService.save(new WorkOrderDynamic().setWorkOrderId(workOrderId).setBankId(bankId).setOperateInfo(username + "添加了备注：" + remark));
    }

    public PageDTO<WorkOrderDynamicVO> getWorkOrderDynamic(PageQuery pageQuery, Integer workOrderId, Integer bankId) {
        Page<WorkOrderDynamic> page = dynamicService.lambdaQuery()
                .eq(workOrderId != null, WorkOrderDynamic::getWorkOrderId, workOrderId)
                .eq(bankId != null, WorkOrderDynamic::getBankId, bankId)
                .page(pageQuery.toMpPage("operate_time", false));
        return PageDTO.of(page, WorkOrderDynamicVO.class);
    }

    public WorkOrderAttachment getAttachmentFilePath(Integer workOrderId, Integer fileType, Integer attachmentId) {
        if (attachmentId != null) {
            return attachmentService.getById(attachmentId);
        } else {
            return attachmentService.lambdaQuery().eq(WorkOrderAttachment::getWorkOrderId, workOrderId)
                    .eq(WorkOrderAttachment::getAttachmentType, fileType)
                    .eq(WorkOrderAttachment::getStatus, BusinessConstants.WorkOrderAttachment.ATTACHMENT_STATUS_USE)
                    .orderBy(true, false, WorkOrderAttachment::getId).one();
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
            if (workOrder == null) {
                throw new BusinessException("工单不存在");
            }
            Integer acceptType = acceptDTO.getAcceptType();
            if ((acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_TEST) &&
                    !workOrder.getStatus().equals(BusinessConstants.WorkOrder.ORDER_PENDING_TEST_VERIFY)) ||
                    (acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_PRODUCT) &&
                            !workOrder.getStatus().equals(BusinessConstants.WorkOrder.ORDER_PENDING_PROD_VERIFY))) {
                throw new BusinessException("工单状态异常：验收类型与工单状态不匹配");
            }
            //更新工单状态
            Integer currentStatus = workOrder.getStatus();
            Integer targetStatus = generateOrderStatus(pass, acceptType, workOrder.getStatus(), workOrder.getIsDeployTest());

            Integer directorId = generateDirector(acceptDTO.getAcceptType(), pass, workOrder);
            boolean update = workOrderService.updateById(workOrder.setStatus(targetStatus)
                    .setUpdater(username)
                    .setDirectorId(directorId));
            if (!update) {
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

            //发送企微消息
            // 发送企业微信消息通知负责人
            try {
                // 获取银行名称
                String bankName = bankInfoService.getBankInfo(new BankInfoDto().setId(workOrder.getBankId())).getBankName();
                // 获取工单编号
                String orderNumber = workOrder.getOrderNumber();

                String wxUserId = null;
                // 获取企业微信人员信息
                if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_COMPLETED)) {
                    List<UserEntity> userInfoByIdList = userService.getUserInfoByIdList(Arrays.asList(directorId, workOrder.getCreatorId(),
                            BusinessConstants.WorkOrder.FIRST_DEPLOY_ORDER_DEFAULT_USER_ID,
                            BusinessConstants.WorkOrder.TEST_ORDER_DEFAULT_USER_ID));
                    wxUserId = generateWxUserIdStr(userInfoByIdList.stream().map(UserEntity::getWxUserId).collect(Collectors.toList()));
                } else {
                    wxUserId = userService.getUserInfo(new UserDto().setId(directorId)).getWxUserId();
                }

                if (StringUtils.isNotBlank(wxUserId)) {
                    // 构建消息内容
                    String content = generateWxMessageStr(currentStatus, targetStatus, bankName, orderNumber, acceptDTO.getOverallRemark());
                    // 发送消息
                    if (StringUtils.isNotBlank(content)) {
                        asyncWecomService.sendTextMessageAsync(WorkOrderEnum.OrderType.DEPLOY.getDesc(), bankName, wxUserId, content, workOrder.getId());
                    } else {
                        log.error("企业微信消息内容为空");
                    }
                } else {
                    log.error("企业微信人员信息为空");
                }
            } catch (Exception e) {
                log.error("发送企业微信消息异常: {}", e.getMessage(), e);
                // 发送消息失败不影响工单创建
            }
            return dynamicService.save(new WorkOrderDynamic().setWorkOrderId(acceptDTO.getWorkOrderId()).setOperateInfo(operateInfo).setAcceptFormId(acceptForm.getId()));
        } catch (Exception e) {
            log.error("验收失败", e);
            throw new BusinessException("验收失败");
        }
    }

    private Integer generateOrderStatus(boolean pass, Integer acceptType, Integer currentStatus, Integer isDeployTest) {
        if (!pass) {
            return currentStatus + 1;
        } else {
            if (acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_TEST)) {
                return BusinessConstants.WorkOrder.ORDER_PENDING_PROD_DEPLOY;
            }
            if (acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_PRODUCT)) {
                return BusinessConstants.WorkOrder.ORDER_COMPLETED;
            }
            throw new BusinessException("未知的验收类型");
        }
    }

    private Integer generateDirector(Integer acceptType, boolean pass, WorkOrder workOrder) {
        if (acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_TEST)) {
            return workOrder.getEngineerId();
        } else if (acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_PRODUCT)) {
            return pass ? workOrder.getBankManagerId() : workOrder.getEngineerId();
        }
        throw new BusinessException("未知的验收类型");
    }

    private String generateDynamic(String username, Integer acceptType, boolean pass) {
        String isPass = pass ? "通过" : "不通过";
        String acceptString = null;
        if (acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_TEST)) {
            acceptString = "在测试环境";
        } else if (acceptType.equals(BusinessConstants.Accept.ACCEPT_TYPE_PRODUCT)) {
            acceptString = "在生产环境";
        } else {
            throw new BusinessException("未知的验收类型");
        }
        return username + acceptString + "已验收，验收结果：" + isPass;
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean updateStatus(ExamRequest examRequest, String username) {
        //1.查找工单
        WorkOrder workOrder = workOrderService.getById(examRequest.getWorkOrderId());
        if (workOrder == null) {
            throw new BusinessException("工单不存在");
        }

        //2.获取当前状态
        Integer currentStatus = workOrder.getStatus();
        //目标状态
        Integer targetStatus = examRequest.getTargetStatus();

        //如果工单为无需部署测试环境工单，则需跳过测试环境部署和验收阶段
        if (workOrder.getIsDeployTest() == 0 && (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_TEST_DEPLOY)
                || targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_TEST_VERIFY)
                || targetStatus.equals(BusinessConstants.WorkOrder.ORDER_TEST_VERIFY_REJECTED))) {
            throw new BusinessException("工单为无需部署测试环境工单，请跳过测试环境部署和验收阶段");
        }

        //3.判断状态流转是否合法
        if (!WorkOrderStatusRules.isValidTransition(currentStatus, targetStatus)) {
            throw new BusinessException("状态流转不合法：从" +
                    WorkOrderEnum.OrderStatus.getByCode(currentStatus).getDesc() +
                    "到" + WorkOrderEnum.OrderStatus.getByCode(targetStatus).getDesc());
        }
        Integer engineerId = workOrder.getEngineerId();
        //4.计算下一个负责人
        Integer directorId = calculateNextDirector(engineerId, workOrder.getBankManagerId(), targetStatus);

        String operateInfo = null;

        //设置实际部署时间及日志信息
        if (Arrays.asList(BusinessConstants.WorkOrder.ORDER_PENDING_TEST_VERIFY, BusinessConstants.WorkOrder.ORDER_PENDING_PROD_VERIFY).contains(targetStatus)) {
            setDeployTime(workOrder, targetStatus, examRequest.getDeployTime());
            operateInfo = generateDeployInfo(targetStatus, examRequest, username);
        } else {
            //生成操作日志信息
            operateInfo = generateOperateInfo(currentStatus, targetStatus, username, examRequest.getMessage());
        }
        if (examRequest.getXxmVersionId() != null || examRequest.getQaVersionId() != null || examRequest.getAsrVersionId() != null || examRequest.getTtsVersionId() != null) {
            workOrder.setXxmVersionId(examRequest.getXxmVersionId())
                    .setQaVersionId(examRequest.getQaVersionId())
                    .setAsrVersionId(examRequest.getAsrVersionId())
                    .setTtsVersionId(examRequest.getTtsVersionId());

            //更新局点档案中的语音信息
            // 先查询是否存在
            WorkOrderVoiceResource existing = voiceResourceService.lambdaQuery()
                    .eq(WorkOrderVoiceResource::getBankId, workOrder.getBankId())
                    .isNull(WorkOrderVoiceResource::getWorkOrderId)
                    .one();

            if (existing != null) {
                // 更新
                voiceResourceService.updateById(existing.setXxmVersionId(examRequest.getXxmVersionId())
                        .setQaVersionId(examRequest.getQaVersionId())
                        .setAsrVersionId(examRequest.getAsrVersionId())
                        .setTtsVersionId(examRequest.getTtsVersionId()));
            }
            UpdateWrapper<WorkOrderVoiceResource> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda()
                    .eq(WorkOrderVoiceResource::getBankId, workOrder.getBankId())
                    .eq(WorkOrderVoiceResource::getWorkOrderId, workOrder.getId())
                    .set(WorkOrderVoiceResource::getXxmVersionId, examRequest.getXxmVersionId())
                    .set(WorkOrderVoiceResource::getQaVersionId, examRequest.getQaVersionId())
                    .set(WorkOrderVoiceResource::getAsrVersionId, examRequest.getAsrVersionId())
                    .set(WorkOrderVoiceResource::getTtsVersionId, examRequest.getTtsVersionId());
            voiceResourceService.update(updateWrapper);
        }
        workOrderService.updateById(workOrder
                .setStatus(targetStatus)
                .setUpdater(username)
                .setDirectorId(directorId));

        //保存动态
        dynamicService.save(new WorkOrderDynamic().setWorkOrderId(examRequest.getWorkOrderId()).setOperateInfo(operateInfo));

        // 发送企业微信消息通知负责人
        try {
            // 获取银行名称
            String bankName = bankInfoService.getBankInfo(new BankInfoDto().setId(workOrder.getBankId())).getBankName();
            // 获取工单编号
            String orderNumber = workOrder.getOrderNumber();
            // 获取负责人ID
            Integer directId = targetStatus.equals(BusinessConstants.WorkOrder.ORDER_APPROVAL_REJECTED) ? workOrder.getCreatorId() : workOrder.getDirectorId();
            // 获取企业微信人员信息
            UserEntity director = userService.getUserInfo(new UserDto().setId(directId));
            if (director != null && StringUtils.isNotBlank(director.getWxUserId())) {
                // 构建消息内容
                String content = generateWxMessageStr(-1, targetStatus, bankName, orderNumber, examRequest.getMessage());
                // 发送消息
                asyncWecomService.sendTextMessageAsync(WorkOrderEnum.OrderType.DEPLOY.getDesc(), bankName, director.getWxUserId(), content, workOrder.getId());
            } else {
                log.error("企业微信人员信息为空");
            }
        } catch (Exception e) {
            log.error("发送企业微信消息异常: {}", e.getMessage(), e);
            // 发送消息失败不影响工单创建
        }
        return true;
    }

    private String generateWxMessageStr(Integer currentStatus, Integer targetStatus, String bankName, String orderNumber, String message) {
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_APPROVAL)) {
            return "您有一个" + bankName + "首次部署工单需要审批，请审批并安排工程人员；工单编号：" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_APPROVAL_REJECTED)) {
            return "您提交的" + bankName + "首次部署工单审批不通过，备注：" + message + "，工单编号：" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_TEST_VERIFY)) {
            return bankName + "首次部署工单需要您进行测试环境验收，请及时处理；工单编号" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_PROD_VERIFY)) {
            return bankName + "首次部署工单需要您进行生产环境验收，请及时处理；工单编号" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_TEST_DEPLOY)) {
            return bankName + "首次部署工单，沙箱环境验收已通过，请在行内测试环境进行部署，工单编号" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_PROD_DEPLOY) && currentStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_TEST_DEPLOY)) {
            return bankName + "首次部署工单，测试环境验收已通过，请在生产环境进行部署，工单编号" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_PROD_DEPLOY)) {
            return bankName + "首次部署工单，沙箱环境验收已通过，请在生产环境进行部署，工单编号" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_TEST_VERIFY_REJECTED)) {
            return bankName + "首次部署工单，测试环境验收未通过，备注" + message + "，请即使处理，工单编号" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PROD_VERIFY_REJECTED)) {
            return bankName + "首次部署工单，生产环境验收未通过，备注" + message + "，请即使处理，工单编号" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_COMPLETED)) {
            return bankName + "首次部署工单，已完成，请悉知，工单编号：" + orderNumber;
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_CANCELLED)) {
            return bankName + "首次部署工单，已取消，请悉知，工单编号：" + orderNumber;
        }
        return null;
    }

    private Integer getfileType(Integer targetStatus) {
        return targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_TEST_VERIFY) ? BusinessConstants.WorkOrderAttachment.ATTACHMENT_TYPE_TEST_DEPLOY :
                BusinessConstants.WorkOrderAttachment.ATTACHMENT_TYPE_PRODUCT_DEPLOY;
    }

    private String generateDeployInfo(Integer targetStatus, ExamRequest examRequest, String username) {
        return username + "完成了" + WorkOrderStatusRules.STATUS_VARIFY_ENV_RULES.get(targetStatus) + "环境部署，实际部署日期：" + examRequest.getDeployTime() + "、备注：" + examRequest.getMessage();

    }

    private void setDeployTime(WorkOrder workOrder, Integer targetStatus, LocalDate deployTime) {
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_TEST_VERIFY)) {
            workOrder.setTestDeployTime(deployTime);
        }
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_PENDING_PROD_VERIFY)) {
            workOrder.setProductDeployTime(deployTime);
        }
    }

    /* 计算下一个负责人
     * @param workOrder 工单
     * @param targetStatus 目标状态
     * @return 负责人ID
     */
    private Integer calculateNextDirector(Integer engineerId, Integer bankManagerId, Integer targetStatus) {
        // 工程人员负责的状态（如部署相关）
        if (isEngineerResponsible(targetStatus)) {
            return engineerId;
        }
        //审批不通过，默认负责人依然是车财德
        if (targetStatus.equals(BusinessConstants.WorkOrder.ORDER_APPROVAL_REJECTED)) {
            return BusinessConstants.WorkOrder.FIRST_DEPLOY_ORDER_DEFAULT_USER_ID;
        }
        //测试环境验收、生产环境验收返回银行运营经理
        return bankManagerId;
    }

    /**
     * 判断是否由工程人员负责
     *
     * @param status 状态
     * @return 是否由工程人员负责
     */
    private boolean isEngineerResponsible(Integer status) {
        return BusinessConstants.WorkOrderManagerStatus.ENGINEER_STATUSES.contains(status);
    }


    private String generateOperateInfo(Integer currentStatus, Integer targetStatus, String username, String message) {
        try {
            if(currentStatus == 2 && targetStatus == 7){
                return username + "审批通过了工单，审批意见：" + message;
            }
            return username + WorkOrderEnum.WorkOrderOperateInfo.getByCode(targetStatus).getDesc() + message;
        } catch (Exception e) {
            throw new BusinessException("工单状态不合法");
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
                .in(CollectionUtils.isNotEmpty(pageQuery.getStatus()), WorkOrder::getStatus, pageQuery.getStatus())
                .eq(pageQuery.getDirectorId() != null, WorkOrder::getDirectorId, pageQuery.getDirectorId())
                .page(pageQuery.toMpPage("update_time", false));
        List<WorkOrder> records = page.getRecords();
        if (records.isEmpty()) {
            return PageDTO.empty(page);
        }
        //查询银行信息
        List<Integer> bankIdList = records.stream().map(WorkOrder::getBankId).distinct().collect(Collectors.toList());
        Map<Integer, String> bankMap = new HashMap<>(bankIdList.size());
        if (!bankIdList.isEmpty()) {
            List<BankInfoEntity> bankInfoEntities = bankInfoService.getBaseMapper().selectBatchIds(bankIdList);
            bankMap = bankInfoEntities.stream().collect(Collectors.toMap(BankInfoEntity::getId, BankInfoEntity::getBankName));
        }
        //查询用户信息
        List<Integer> userIdList = records.stream().map(WorkOrder::getDirectorId).distinct().collect(Collectors.toList());
        Map<Integer, String> userMap = new HashMap<>(userIdList.size());
        if (!userIdList.isEmpty()) {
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
        return PageDTO.of(page, list);
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean cancel(Integer workOrderId, String message, String username) {
        WorkOrder workOrder = workOrderService.getById(workOrderId);

        workOrderService.updateById(workOrder.setStatus(BusinessConstants.WorkOrder.ORDER_CANCELLED));

        dynamicService.save(new WorkOrderDynamic().setWorkOrderId(workOrderId).setOperateInfo(username + "取消了工单，审批意见：" + message));

        try {
            String bankName = bankInfoService.getById(workOrder.getBankId()).getBankName();

            //获取wxUserId
            List<UserEntity> userInfoByIdList = userService.getUserInfoByIdList(Arrays.asList(workOrder.getEngineerId(), workOrder.getCreatorId(),
                    BusinessConstants.WorkOrder.FIRST_DEPLOY_ORDER_DEFAULT_USER_ID,
                    BusinessConstants.WorkOrder.TEST_ORDER_DEFAULT_USER_ID));
            String wxUserId = generateWxUserIdStr(userInfoByIdList.stream().map(UserEntity::getWxUserId).collect(Collectors.toList()));
            //构建消息
            String wxMessageStr = generateWxMessageStr(-1, BusinessConstants.WorkOrder.ORDER_CANCELLED, bankName, workOrder.getOrderNumber(), "");
            asyncWecomService.sendTextMessageAsync(WorkOrderEnum.OrderType.DEPLOY.getDesc(), bankName, wxUserId, wxMessageStr, workOrderId);
        } catch (Exception e) {
            log.error("取消工单发送微信消息失败", e);
        }
        return true;
    }

    public AcceptVO getAcceptItems(Integer acceptFormId) {
        AcceptForm acceptForm = acceptFormService.getById(acceptFormId);
        List<AcceptItem> itemList = acceptItemService.lambdaQuery().eq(AcceptItem::getAcceptFormId, acceptFormId).list();
        if (acceptForm == null || CollectionUtils.isEmpty(itemList)) {
            throw new BusinessException("验收单不存在");
        }
        return new AcceptVO().setAcceptItems(BeanUtil.copyToList(itemList, AcceptItemVO.class)).setOverallRemark(acceptForm.getOverallRemark());
    }

    private String generateWxUserIdStr(List<String> userIds) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < userIds.size(); i++) {
            sb.append(userIds.get(i));
            if (i < userIds.size() - 1) {
                sb.append("|");
            }
        }
        return sb.toString();
    }
}
