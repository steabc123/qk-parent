package com.qk.service.impl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qk.common.PageResult;
import com.qk.entity.Dept;
import com.qk.exception.BusinessException;
import com.qk.mapper.DeptMapper;
import com.qk.mapper.UserMapper;
import com.qk.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Autowired
    private UserMapper userMapper;

    @Override
    public void addDept(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);
    }

    @Override
    public PageResult<Dept> deptsList(String name, Integer status, Integer page, Integer pageSize) {
        //使用PageHelper进行分页查询
        //开启pageHlper的分页功能：会对下面的代码遇到的第一个查询方法进行自动的分页包装
        PageHelper.startPage(page,pageSize);

        //这里depts接收到的类型为Page类型的，它是继承了ArrayList.
        List<Dept> depts = deptMapper.selectByCondition(name,status);
        PageInfo<Dept> pageInfo = new PageInfo<>(depts);
        return new PageResult<>(pageInfo.getTotal(),pageInfo.getList());

        /*
        PageHelper.startPage(page,pageSize);

        //这里depts接收到的类型为Page<Dept>类型的，它是继承了ArrayList.
        List<Dept> deptList = deptMapper.selectByCondition(name,status);

        Page<Dept> pageDept = (Page<Dept>) deptList;

        PageResult<Dept> result = new PageResult<>();
        result.setTotal(pageDept.getTotal());
        result.setRows(pageDept.getResult());
        return result;

        */
    }

    @Override
    public Dept getDeptById(Integer id) {
        return deptMapper.selectById(id);
    }

    @Override
    public void updeteDept(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.updateById(dept);
    }

    @Override
    public void deleteDept(Integer id) {
        int count = userMapper.CountByDeptId(id);
        if (count>0){
            throw new BusinessException("该部门下有用户，无法删除");
        }
        deptMapper.deleteById(id);
    }

    @Override
    public List<Dept> findAllDepts() {
        return deptMapper.selectAllDepts();
    }


}
