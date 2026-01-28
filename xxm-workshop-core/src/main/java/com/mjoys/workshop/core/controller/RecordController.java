package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.dto.WorkOrderLineResourceDTO;
import com.mjoys.workshop.core.dto.WorkOrderServerDeviceDTO;
import com.mjoys.workshop.core.dto.WorkOrderVoiceResourceDTO;
import com.mjoys.workshop.core.entity.NetworkEntity;
import com.mjoys.workshop.core.service.biz.RecordManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 局点档案
 */
@RestController
@RequestMapping("/record")
public class RecordController {
    @Autowired
    private RecordManageService recordManageService;

    @PostMapping("/addDevice")
    public MessageBeanT addDevice(@Valid @RequestBody WorkOrderServerDeviceDTO serverDeviceDTO){
        boolean result = recordManageService.addDevice(serverDeviceDTO);
        return result? MessageBeanT.success() : MessageBeanT.fail();
    }

    @DeleteMapping("/deleteDevice")
    public MessageBeanT deleteDevice(@RequestParam("id")Integer id){
        boolean result = recordManageService.deleteDevice(id);
        return result? MessageBeanT.success() : MessageBeanT.fail();
    }

    @PostMapping("/updateDevice")
    public MessageBeanT updateDevice(@RequestBody WorkOrderServerDeviceDTO serverDeviceDTO){
        boolean result = recordManageService.updateDevice(serverDeviceDTO);
        return result? MessageBeanT.success() : MessageBeanT.fail();
    }

    @GetMapping("/getDeviceList")
    public MessageBeanT getDeviceList(@RequestParam("bankId") Integer bankId){
        return MessageBeanT.success(recordManageService.getDeviceList(bankId));
    }

    @PostMapping("/addNetwork")
    public MessageBeanT addNetwork(@RequestBody NetworkEntity networkEntity){
        boolean result = recordManageService.addNetwork(networkEntity);
        return result? MessageBeanT.success() : MessageBeanT.fail();
    }

    @DeleteMapping("/deleteNetwork")
    public MessageBeanT deleteNetwork(@RequestParam("id")Integer id){
        boolean result = recordManageService.deleteNetwork(id);
        return result? MessageBeanT.success() : MessageBeanT.fail();
    }

    @PostMapping("/updateNetwork")
    public MessageBeanT updateNetwork(@RequestBody NetworkEntity networkEntity){
        boolean result = recordManageService.updateNetwork(networkEntity);
        return result? MessageBeanT.success() : MessageBeanT.fail();
    }

    @GetMapping("/getNetworkList")
    public MessageBeanT getNetworkList(@RequestParam("bankId") Integer bankId){
        return MessageBeanT.success(recordManageService.getNetworkList(bankId));
    }

    @PostMapping("/addLineResource")
    public MessageBeanT addLineResource(@RequestBody WorkOrderLineResourceDTO lineResourceDTO){
        boolean result = recordManageService.addLineResource(lineResourceDTO);
        return result? MessageBeanT.success() : MessageBeanT.fail();
    }

    @DeleteMapping("/deleteLineResource")
    public MessageBeanT deleteLineResource(@RequestParam("id")Integer id){
        boolean result = recordManageService.deleteLineResource(id);
        return result? MessageBeanT.success() : MessageBeanT.fail();
    }

    @PostMapping("/updateLineResource")
    public MessageBeanT updateLineResource(@RequestBody WorkOrderLineResourceDTO lineResourceDTO){
        boolean result = recordManageService.updateLineResource(lineResourceDTO);
        return result? MessageBeanT.success() : MessageBeanT.fail();
    }

    @GetMapping("/getLineResourceList")
    public MessageBeanT getLineResourceList(@RequestParam("bankId") Integer bankId){
        return MessageBeanT.success(recordManageService.getLineResourceList(bankId));
    }

    @PostMapping("/addVoiceResource")
    public MessageBeanT addVoiceResource(@RequestBody WorkOrderVoiceResourceDTO voiceResourceDTO){
        boolean result = recordManageService.addVoiceResource(voiceResourceDTO);
        return result ? MessageBeanT.success() : MessageBeanT.fail();
    }

    @DeleteMapping("/deleteVoiceResource")
    public MessageBeanT deleteVoiceResource(@RequestParam("id")Integer id){
        boolean result = recordManageService.deleteVoiceResource(id);
        return result ? MessageBeanT.success() : MessageBeanT.fail();
    }

    @PostMapping("/updateVoiceResource")
    public MessageBeanT updateVoiceResource(@RequestBody WorkOrderVoiceResourceDTO voiceResourceDTO){
        boolean result = recordManageService.updateVoiceResource(voiceResourceDTO);
        return result ? MessageBeanT.success() : MessageBeanT.fail();
    }

    @GetMapping("/getVoiceResourceList")
    public MessageBeanT getVoiceResourceList(@RequestParam("bankId") Integer bankId){
        return MessageBeanT.success(recordManageService.getVoiceResourceList(bankId));
    }
}
