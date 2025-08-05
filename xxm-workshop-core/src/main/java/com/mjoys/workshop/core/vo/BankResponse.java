package com.mjoys.workshop.core.vo;

import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.dto.FileDto;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 银行和文件信息响应（用于银行基本信息）
 */
@Data
@Accessors(chain = true)
public class BankResponse {
    private BankInfoVo bankInfoVo;
    private List<FileVo> fileVoList;
}
