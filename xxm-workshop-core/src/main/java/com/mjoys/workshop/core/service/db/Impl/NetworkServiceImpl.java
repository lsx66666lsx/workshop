package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.NetworkEntity;
import com.mjoys.workshop.core.entity.WorkOrderLineResource;
import com.mjoys.workshop.core.mapper.NetworkMapper;
import com.mjoys.workshop.core.mapper.WorkOrderLineResourceMapper;
import com.mjoys.workshop.core.service.db.INetworkService;
import com.mjoys.workshop.core.service.db.IWorkOrderLineResourceService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 网络资源表 服务实现类
 * </p>
 *
 * @author lsx
 * @since 2025-12-03
 */
@Service
public class NetworkServiceImpl extends ServiceImpl<NetworkMapper, NetworkEntity> implements INetworkService {
}
