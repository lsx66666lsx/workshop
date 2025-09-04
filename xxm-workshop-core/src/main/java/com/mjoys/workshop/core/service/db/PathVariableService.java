package com.mjoys.workshop.core.service.db;

import com.mjoys.workshop.core.entity.PathVariableEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_path_variable(环境变量表)】的数据库操作Service
* @createDate 2025-09-04 11:18:18
*/
public interface PathVariableService extends IService<PathVariableEntity> {

    List<PathVariableEntity> getVariableListByReleaseVersionId(Integer releaseVersionId);

    void removeByReleaseVersionId(Integer releaseVersionId);

}
