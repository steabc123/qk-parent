package com.qk.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class PageResult<T> {
    /**
     * 总记录数
     */
    private long total;
    /**
     * 当前页的数据列表
     */
    private List<T> rows;
}
