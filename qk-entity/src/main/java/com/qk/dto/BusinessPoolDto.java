package com.qk.dto;

import lombok.Data;

@Data
public class BusinessPoolDto {
    private Integer businessId;
    private String phone;
    private String name;
    private Integer subject;
    private Integer page = 1;
    private Integer pageSize = 10;

}
