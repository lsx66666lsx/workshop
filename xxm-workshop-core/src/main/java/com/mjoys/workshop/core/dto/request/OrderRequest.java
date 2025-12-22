package com.mjoys.workshop.core.dto.request;

import com.mjoys.workshop.core.dto.WorkOrderDTO;
import com.mjoys.workshop.core.dto.WorkOrderLineResourceDTO;
import com.mjoys.workshop.core.dto.WorkOrderServerDeviceDTO;
import com.mjoys.workshop.core.dto.WorkOrderVoiceResourceDTO;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author lsx
 */
@Data
public class OrderRequest {
    @Valid
    @NotNull(message = "工单信息不能为空")
    private WorkOrderDTO workOrderDTO;
    @Valid
    @NotNull(message = "语音资源信息不能为空")
    private WorkOrderVoiceResourceDTO voiceResourceDTO;
    @Valid
    private List<WorkOrderLineResourceDTO> lineResourceList;
    @Valid
    private List<WorkOrderServerDeviceDTO> serverDeviceList;
}
