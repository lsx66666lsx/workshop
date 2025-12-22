package com.mjoys.workshop.core.service.db.Impl;

import cn.hutool.core.bean.BeanUtil;
import com.mjoys.workshop.core.dto.WorkOrderDTO;
import com.mjoys.workshop.core.entity.WorkOrder;
import com.mjoys.workshop.core.entity.WorkOrderLineResource;
import com.mjoys.workshop.core.entity.WorkOrderServerDevice;
import com.mjoys.workshop.core.mapper.WorkOrderLineResourceMapper;
import com.mjoys.workshop.core.mapper.WorkOrderMapper;
import com.mjoys.workshop.core.mapper.WorkOrderServerDeviceMapper;
import com.mjoys.workshop.core.service.db.IWorkOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 工单基本信息表 服务实现类
 * </p>
 *
 * @author lsx
 * @since 2025-12-03
 */
@Service
@RequiredArgsConstructor
public class WorkOrderServiceImpl extends ServiceImpl<WorkOrderMapper, WorkOrder> implements IWorkOrderService {

}
