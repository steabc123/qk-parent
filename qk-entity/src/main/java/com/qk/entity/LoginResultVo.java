package com.qk.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResultVo {
    private Integer id;
    private String username;
    private String name;
    private String Image;
    private String roleLabel;
    private String token;

}
