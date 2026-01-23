package com.mjoys.workshop.core.service.biz;


import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.annotation.DataSource;
import com.mjoys.workshop.core.entity.BusinessVO;
import com.mjoys.workshop.core.entity.ManageBankVO;
import com.mjoys.workshop.core.service.db.RobotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@DataSource(BusinessConstants.DataSorce.DATASOURCE_NAME_SECOND)
public class RobotManageService {
    @Autowired
    private RobotService robotService;

    public List<ManageBankVO> getBankList() {
        return robotService.getBankList();
    }

    public List<BusinessVO> getBusiness(Integer id) {
        return robotService.getBusiness(id);
    }

    public String getBizName(Integer bizId){
        return robotService.getBizName(bizId);
    }

}
