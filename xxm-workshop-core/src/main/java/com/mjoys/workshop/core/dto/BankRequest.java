package com.mjoys.workshop.core.dto;

import lombok.Data;

import java.util.List;

@Data
public class BankRequest {
    private BankInfoDto bankInfoDto;
    private List<FileDto> fileDtoList;
}
