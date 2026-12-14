package com.qk.service;

import com.qk.common.PageResult;
import com.qk.entity.Dept;

import java.util.List;

public interface DeptService {
    void addDept(Dept dept);

    PageResult<Dept> deptsList(String name, Integer status, Integer page, Integer pageSize);

    Dept getDeptById(Integer id);

    void updeteDept(Dept dept);

    void deleteDept(Integer id);

    List<Dept> findAllDepts();
}
