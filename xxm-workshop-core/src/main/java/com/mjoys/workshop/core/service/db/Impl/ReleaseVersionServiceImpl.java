package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.entity.ReleaseVersionEntity;
import com.mjoys.workshop.core.mapper.VersionInfoMapper;
import com.mjoys.workshop.core.service.db.IReleaseVersionService;
import com.mjoys.workshop.utils.PageUtils;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;


@Service
public class ReleaseVersionServiceImpl extends ServiceImpl<VersionInfoMapper, ReleaseVersionEntity>
    implements IReleaseVersionService {

    @Resource
    private VersionInfoMapper versionInfoMapper;
    @Override
    public List<ReleaseVersionVo> getReleaseVersionList(ReleaseVersionDto releaseVersionDto) {
        Page<ReleaseVersionVo> page = new Page<>(releaseVersionDto.getPage(), releaseVersionDto.getPageSize());
        if(StringUtils.isNotBlank(releaseVersionDto.getOrderBy())){
            String[] orderByParts = releaseVersionDto.getOrderBy().split("\\+");
            OrderItem orderItem = PageUtils.getOrderItem(orderByParts);
            page.addOrder(orderItem);
        }else {
            page.addOrder(OrderItem.desc("created_time"));
        }
        return versionInfoMapper.getReleaseVersionList(page, releaseVersionDto.toEntity()).getRecords();
    }

    @Override
    public ReleaseVersionVo getReleaseInfo(ReleaseVersionDto versionInfoDto) {
        ReleaseVersionEntity versionInfoEntity = versionInfoMapper.getReleaseInfoByVersion(versionInfoDto.toEntity());
        if (versionInfoEntity == null){
            return null;
        }
        return versionInfoEntity.toVo();
    }

    @Override
    public ReleaseVersionVo addReleaseVersion(ReleaseVersionDto versionInfoDto) {
        ReleaseVersionEntity entity = versionInfoDto.toEntity();
        this.save(entity);
        return entity.toVo();
    }

    @Override
    public Boolean updateReleaseVersion(ReleaseVersionDto releaseVersionDto) {
        ReleaseVersionEntity entity = releaseVersionDto.toEntity();
        return this.updateById(entity);
    }

    @Override
    public Boolean delReleaseVersion(Integer id) {
        return this.removeById(id);
    }

    @Override
    public List<String> getReleaseVersion(Integer releaseVersionModule) {
        return versionInfoMapper.getReleaseVersion(BusinessConstants.ReleaseInfo.RELEASED, releaseVersionModule);
    }

    @Override
    public List<ReleaseVersionEntity> getReleaseVersionInfo() {
        QueryWrapper<ReleaseVersionEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", BusinessConstants.ReleaseInfo.RELEASED);
        return list(queryWrapper);
    }

}




