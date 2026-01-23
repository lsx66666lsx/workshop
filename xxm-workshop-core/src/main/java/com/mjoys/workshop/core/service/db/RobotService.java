package com.mjoys.workshop.core.service.db;

import com.mjoys.workshop.core.entity.BusinessVO;
import com.mjoys.workshop.core.entity.ManageBankVO;

import java.util.List;

public interface RobotService {
    List<ManageBankVO> getBankList();

    List<BusinessVO> getBusiness(Integer id);

    String getBizName(Integer bizId);
}

