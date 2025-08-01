package com.mjoys.workshop.core.dto;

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
