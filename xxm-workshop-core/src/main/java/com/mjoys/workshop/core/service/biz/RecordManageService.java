package com.mjoys.workshop.core.service.biz;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mjoys.workshop.core.dto.WorkOrderLineResourceDTO;
import com.mjoys.workshop.core.dto.WorkOrderServerDeviceDTO;
import com.mjoys.workshop.core.dto.WorkOrderVoiceResourceDTO;
import com.mjoys.workshop.core.entity.*;
import com.mjoys.workshop.core.service.db.*;
import com.mjoys.workshop.core.vo.WorkOrderVoiceResourceVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RecordManageService {
    @Autowired
    private IWorkOrderServerDeviceService  serverDeviceService;
    @Autowired
    private IWorkOrderLineResourceService  lineResourceService;
    @Autowired
    private INetworkService networkService;
    @Autowired
    private IWorkOrderVoiceResourceService voiceResourceService;
    @Autowired
    private IReleaseVersionService releaseVersionService;

    public boolean addDevice(WorkOrderServerDeviceDTO serverDeviceDTO) {
        return serverDeviceService.save(BeanUtil.toBean(serverDeviceDTO, WorkOrderServerDevice.class));
    }

    public boolean deleteDevice(Integer id) {
        return serverDeviceService.removeById(id);
    }

    public boolean updateDevice(WorkOrderServerDeviceDTO serverDeviceDTO) {
        return serverDeviceService.updateById(BeanUtil.toBean(serverDeviceDTO, WorkOrderServerDevice.class));
    }

    public List<WorkOrderServerDevice> getDeviceList(Integer bankId) {
        return serverDeviceService.list(new LambdaQueryWrapper<WorkOrderServerDevice>().eq(WorkOrderServerDevice::getBankId, bankId));
    }

    public boolean addNetwork(NetworkEntity networkEntity) {
        return networkService.save(networkEntity);
    }

    public boolean deleteNetwork(Integer id) {
        return networkService.removeById(id);
    }

    public boolean updateNetwork(NetworkEntity networkEntity) {
        return networkService.updateById(networkEntity);
    }

    public List<NetworkEntity> getNetworkList(Integer bankId) {
        return networkService.list(new LambdaQueryWrapper<NetworkEntity>().eq(NetworkEntity::getBankId, bankId));
    }

    public boolean addLineResource(WorkOrderLineResourceDTO lineResourceDTO) {
        return lineResourceService.save(BeanUtil.toBean(lineResourceDTO, WorkOrderLineResource.class));
    }

    public boolean deleteLineResource(Integer id) {
        return lineResourceService.removeById(id);
    }

    public boolean updateLineResource(WorkOrderLineResourceDTO lineResourceDTO) {
        return lineResourceService.updateById(BeanUtil.toBean(lineResourceDTO, WorkOrderLineResource.class));
    }

    public List<WorkOrderLineResource> getLineResourceList(Integer bankId) {
        return lineResourceService.list(new LambdaQueryWrapper<WorkOrderLineResource>().eq(WorkOrderLineResource::getBankId, bankId));
    }

    public boolean addVoiceResource(WorkOrderVoiceResourceDTO voiceResourceDTO) {
        WorkOrderVoiceResource voiceResource = voiceResourceService.lambdaQuery().eq(WorkOrderVoiceResource::getBankId, voiceResourceDTO.getBankId()).isNull(WorkOrderVoiceResource::getWorkOrderId).one();
        if (voiceResource != null){
            return voiceResourceService.updateById(BeanUtil.toBean(voiceResourceDTO, voiceResource.getClass()).setId(voiceResource.getId()));
        }
        return voiceResourceService.save(BeanUtil.toBean(voiceResourceDTO, WorkOrderVoiceResource.class));
    }

    public boolean deleteVoiceResource(Integer id) {
        return voiceResourceService.removeById(id);
    }

    public boolean updateVoiceResource(WorkOrderVoiceResourceDTO voiceResourceDTO) {
        return voiceResourceService.updateById(BeanUtil.toBean(voiceResourceDTO, WorkOrderVoiceResource.class));
    }

    public WorkOrderVoiceResourceVO getVoiceResourceList(Integer bankId) {
        WorkOrderVoiceResource voiceResource = voiceResourceService.lambdaQuery()
                .eq(WorkOrderVoiceResource::getBankId, bankId)
                .isNull(WorkOrderVoiceResource::getWorkOrderId)
                .orderBy(true, false, WorkOrderVoiceResource::getId)
                .last("limit 1")
                .one();
        List<Integer> versionIds = new ArrayList<>();
        if (voiceResource != null){
            versionIds.add(voiceResource.getAsrVersionId());
            versionIds.add(voiceResource.getTtsVersionId());
            versionIds.add(voiceResource.getQaVersionId());
            versionIds.add(voiceResource.getXxmVersionId());
        }
        WorkOrderVoiceResourceVO vo = BeanUtil.toBean(voiceResource, WorkOrderVoiceResourceVO.class);
        List<ReleaseVersionEntity> list = releaseVersionService.listByIds(versionIds);
        Map<Integer,String> map = new HashMap<>();
        if(list != null){
            list.forEach(item -> map.put(item.getId(), item.getReleaseVersion()));
            vo.setXxmVersion(map.getOrDefault(voiceResource.getXxmVersionId(), ""));
            vo.setQaVersion(map.getOrDefault(voiceResource.getQaVersionId(), ""));
            vo.setAsrVersion(map.getOrDefault(voiceResource.getAsrVersionId(), ""));
            vo.setTtsVersion(map.getOrDefault(voiceResource.getTtsVersionId(), ""));
        }
        return vo;
    }
}
