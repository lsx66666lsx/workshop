package com.mjoys.workshop.core.vo;

import lombok.Data;

import java.util.List;

@Data
public class WorkOrderOtherVO {
    //语音资源
    private WorkOrderVoiceResourceVO voiceResourceVO;

    //线路资源列表
    private List<WorkOrderLineResourceVO> lineResourceVOList;

    //服务器设备资源列表
    private List<WorkOrderServerDeviceVO> serverDeviceVOList;

}
