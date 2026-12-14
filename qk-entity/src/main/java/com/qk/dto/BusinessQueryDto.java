package com.qk.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusinessQueryDto {

    private Integer businessId;
    private String name;
    private String phone;
    private Integer Status;
    private String assignName;
    private Integer page = 1;
    private Integer pageSize = 10;


}
