package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.WorkOrder;
import com.mjoys.workshop.core.entity.WorkOrderVoiceResource;
import com.mjoys.workshop.core.mapper.WorkOrderMapper;
import com.mjoys.workshop.core.mapper.WorkOrderVoiceResourceMapper;
import com.mjoys.workshop.core.service.db.IWorkOrderService;
import com.mjoys.workshop.core.service.db.IWorkOrderVoiceResource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 工单语音资源表 服务实现类
 * </p>
 *
 * @author lsx
 * @since 2025-12-03
 */
@Service
@RequiredArgsConstructor
public class WorkOrderVoiceResourceServiceImpl extends ServiceImpl<WorkOrderVoiceResourceMapper, WorkOrderVoiceResource> implements IWorkOrderVoiceResource {

}
