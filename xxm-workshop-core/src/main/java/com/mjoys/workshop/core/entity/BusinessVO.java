package com.mjoys.workshop.core.entity;


import lombok.Data;

import java.io.Serializable;

@Data
public class BusinessVO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;

    private String businessName;

}