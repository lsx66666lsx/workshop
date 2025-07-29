package com.mjoys.workshop.core.dto;

import lombok.Data;

@Data
public class BankRequest {
    private BankInfoDto bankInfoDto;
    private FileDto fileDto;
}
