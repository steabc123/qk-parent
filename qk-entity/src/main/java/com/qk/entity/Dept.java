package com.qk.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Dept {
    /**
     * 部门id，主键
     */
    private Integer id;
    /**
     * 部门名称
     */
    private String name;
    /**
     * 状态：0-停用，1-正常
     */
    private  Integer status;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 修改时间
     */
    private LocalDateTime updateTime;



}
