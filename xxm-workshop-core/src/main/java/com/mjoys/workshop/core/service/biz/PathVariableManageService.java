package com.mjoys.workshop.core.service.biz;

import com.mjoys.workshop.core.dto.request.PathVariableRequest;
import com.mjoys.workshop.core.entity.PathVariableEntity;
import com.mjoys.workshop.core.service.db.PathVariableService;
import com.mjoys.workshop.core.vo.PathVariableVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PathVariableManageService {

    @Resource
    private PathVariableService pathVariableService;

    @Transactional
    public Boolean updateVariable(PathVariableRequest request) {
        Integer releaseVersionId = request.getReleaseVersionId();
        List<PathVariableEntity> pathVariableEntityList = request.getPathVariableList().stream()
                .map(pathVariableDto -> pathVariableDto.toEntity())
                .collect(Collectors.toList());
        List<PathVariableEntity> listSave = pathVariableEntityList.stream()
                .map(pathVariableEntity -> pathVariableEntity.setReleaseVersionId(releaseVersionId))
                .collect(Collectors.toList());
        List<PathVariableEntity> list = pathVariableService.getVariableListByReleaseVersionId(releaseVersionId);
        if (list != null && list.size()>0){
            pathVariableService.removeByReleaseVersionId(releaseVersionId);
        }
        boolean result = pathVariableService.saveBatch(listSave);
        return result;
    }

    public List<PathVariableVo> getVariableList(Integer releaseVersionId) {
        List<PathVariableEntity> list = pathVariableService.getVariableListByReleaseVersionId(releaseVersionId);
        if (list == null){
            return null;
        }
        List<PathVariableVo> voList = list.stream().map(PathVariableEntity::toVo).collect(Collectors.toList());
        return voList;
    }
}
