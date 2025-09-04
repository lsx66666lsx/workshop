package com.mjoys.workshop.core.service.db.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mjoys.workshop.core.entity.PathVariableEntity;
import com.mjoys.workshop.core.mapper.PathVariableMapper;
import com.mjoys.workshop.core.service.db.PathVariableService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
* @author EDY
* @description 针对表【t_path_variable(环境变量表)】的数据库操作Service实现
* @createDate 2025-09-04 11:18:18
*/
@Service
public class PathVariableServiceImpl extends ServiceImpl<PathVariableMapper, PathVariableEntity>
    implements PathVariableService {

    @Override
    public List<PathVariableEntity> getVariableListByReleaseVersionId(Integer releaseVersionId) {
        QueryWrapper<PathVariableEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("release_version_id", releaseVersionId);
        List<PathVariableEntity> list = list(queryWrapper);
        if (list == null){
            return Collections.emptyList();
        }
        return list;
    }

    @Override
    public void removeByReleaseVersionId(Integer releaseVersionId) {
        QueryWrapper<PathVariableEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("release_version_id", releaseVersionId);
        remove(queryWrapper);
    }

}




