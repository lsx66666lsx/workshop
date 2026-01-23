package com.mjoys.workshop.core.service.db.Impl;

import com.mjoys.workshop.core.entity.BusinessVO;
import com.mjoys.workshop.core.entity.ManageBankVO;
import com.mjoys.workshop.core.mapper.BankMapper;
import com.mjoys.workshop.core.mapper.BusinessMapper;
import com.mjoys.workshop.core.service.db.RobotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class RobotServiceImpl implements RobotService {
    @Autowired
    private BankMapper bankMapper;
    @Autowired
    private BusinessMapper businessMapper;

    @Override
    public List<ManageBankVO> getBankList() {
        return bankMapper.getBankList();
    }

    @Override
    public List<BusinessVO> getBusiness(Integer id) {
        return businessMapper.getBusiness(id);
    }

    @Override
    public String getBizName(Integer bizId) {
        return businessMapper.getBizName(bizId);
    }
}
