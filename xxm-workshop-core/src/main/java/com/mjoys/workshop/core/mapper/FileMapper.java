package com.mjoys.workshop.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mjoys.workshop.core.dto.FileDto;
import com.mjoys.workshop.core.entity.FileEntity;
import com.mjoys.workshop.core.vo.FileVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author EDY
* @description 针对表【t_file(文件管理表)】的数据库操作Mapper
* @createDate 2025-07-29 14:19:52
* @Entity generator.domain.TFile
*/
public interface FileMapper extends BaseMapper<FileEntity> {

    void delByBankId(Integer bankId);


    FileEntity getFileInfo(@Param("dto") FileDto dto);

    List<FileEntity> getFileList(Integer bankId);
}




