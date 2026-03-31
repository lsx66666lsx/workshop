package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.entity.VersionServiceEntity;
import com.mjoys.workshop.core.service.db.IVersionServiceInfoService;
import com.mjoys.workshop.core.mapper.VersionServiceMapper;
import com.mjoys.workshop.core.vo.VersionServiceVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class VersionServiceInfoServiceImpl extends ServiceImpl<VersionServiceMapper, VersionServiceEntity>
    implements IVersionServiceInfoService {

    @Resource
    private VersionServiceMapper versionServiceMapper;
    @Override
    public void addBatchVersionServiceInfo(VersionServiceDto versionServiceDto) {
        versionServiceMapper.addBatchVersionServiceInfo(versionServiceDto.toEntity());
    }

    @Override
    public Boolean delVersionService(Integer id) {
        QueryWrapper<VersionServiceEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("release_version_id", id);
        int result = versionServiceMapper.delete(queryWrapper);
        return result > 0;
    }

    @Override
    public Map<String, List<String>> getServiceList(Integer releaseVersionModule) {
        //1、获取所有服务信息
        List<VersionServiceEntity> list =versionServiceMapper.getServiceList(releaseVersionModule);
        if (list == null || list.size() == 0) {
            return null;
        }
        //2、将 list 进行按照服务类型进行分组
        Map<String, List<String>> result = list.stream()
                .collect(Collectors.groupingBy(
                        VersionServiceEntity::getServiceType,
                        Collectors.mapping(VersionServiceEntity::getServiceVersion, Collectors.toList())
                ));
        //3、对每个服务类型对应的版本号进行排序
        result.forEach((key, value) -> {
            value.sort((o1, o2) -> {
                String[] v1 = o1.split("\\.");
                String[] v2 = o2.split("\\.");

                for (int i = 1; i < Math.min(v1.length, v2.length); i++) {
                    try {
                        int num1 = Integer.parseInt(v1[i]);
                        int num2 = Integer.parseInt(v2[i]);
                        if (num1 != num2) return Integer.compare(num1, num2);
                    } catch (NumberFormatException e) {
                        // 非纯数字部分回退到字符串比较
                        int cmp = v1[i].compareTo(v2[i]);
                        if (cmp != 0) return cmp;
                    }
                }
                return Integer.compare(v1.length, v2.length);
            });
        });

        return result;
    }

    @Override
    public Boolean batchUpdateVersionServiceInfo(List<VersionServiceEntity> versionServiceEntityList) {
        return versionServiceMapper.batchUpdateVersionServiceInfo(versionServiceEntityList);
    }

    @Override
    public List<VersionServiceVo> getVersionServiceInfo(Integer releaseVersionId) {
        List<VersionServiceEntity> list = versionServiceMapper.selectList(new QueryWrapper<VersionServiceEntity>().eq("release_version_id", releaseVersionId));
        List<VersionServiceVo> voList = list.stream().map(VersionServiceEntity::toVo).collect(Collectors.toList());
        return voList;
    }

    @Override
    public Boolean addBatchVersionServiceInfoList(List<VersionServiceEntity> list) {

        return this.saveBatch(list);
    }
}




