package com.mjoys.workshop.core.dto.request;

import com.mjoys.workshop.core.dto.BankInfoDto;
import com.mjoys.workshop.core.dto.FileDto;
import lombok.Data;

import java.util.List;

/**
 * @Description: 银行和文件信息请求
 **/
@Data
public class BankRequest {
    private BankInfoDto bankInfoDto;
    private List<FileDto> fileDtoList;
}
