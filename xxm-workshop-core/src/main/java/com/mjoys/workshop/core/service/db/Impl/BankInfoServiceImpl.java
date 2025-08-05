package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.mapper.BankInfoMapper;
import com.mjoys.workshop.core.mapper.UserMapper;
import com.mjoys.workshop.core.service.db.IBankInfoService;
import com.mjoys.workshop.core.vo.BankDetailVo;
import com.mjoys.workshop.core.vo.BankInfoVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
* @author EDY
* @description 针对表【t_bank_info(银行信息表)】的数据库操作Service实现
* @createDate 2025-07-29 14:19:22
*/
@Service
public class BankInfoServiceImpl extends ServiceImpl<BankInfoMapper, BankInfoEntity>
    implements IBankInfoService {

    @Resource
    private BankInfoMapper bankInfoMapper;

    @Resource
    private UserMapper userMapper;
    /**
     * 根据传入的条件信息获取银行信息
     * @param bankInfoDto
     * @return
     */
    @Override
    public BankInfoVo getBankInfo(BankInfoDto bankInfoDto) {
        BankInfoEntity bankInfo=bankInfoMapper.getBankInfo(bankInfoDto.toEntity());
        if (bankInfo==null) return null;
        String AreaDirector = userMapper.selectById(bankInfo.getAreaDirectorId()).getName();
        String OperationManager = userMapper.selectById(bankInfo.getOperationManagerId()).getName();
        return bankInfo.toVo().setAreaDirector(AreaDirector).setOperationManager(OperationManager);
    }

    @Override
    public List<BankDetailVo> getBankDetailList(BankInfoDto bankInfoDto) {
        Page<BankDetailVo> page = new Page<>(bankInfoDto.getPage(), bankInfoDto.getPageSize());
        return bankInfoMapper.getBankDetailList(page,bankInfoDto.toEntity());
    }

    @Override
    public Long getBankCount(BankInfoDto bankInfoDto) {
        return bankInfoMapper.getBankCount(bankInfoDto.toEntity());
    }
}




