package com.qk.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qk.common.PageResult;
import com.qk.entity.Role;
import com.qk.exception.BusinessException;
import com.qk.mapper.RoleMapper;
import com.qk.mapper.UserMapper;
import com.qk.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleMapper roleMapper;
    @Autowired
    private UserMapper userMapper;

    @Override
    public void addRoles(Role role) {
        role.setCreateTime(LocalDateTime.now());
        role.setUpdateTime(LocalDateTime.now());
        roleMapper.insertRole(role);

    }

    @Override
    public PageResult<Role> roleList(String name, String label, Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<Role> roles = roleMapper.SelectByCondition(name, label);
        PageInfo<Role> rolePageInfo = new PageInfo<>(roles);
        return new PageResult<>(rolePageInfo.getTotal(),rolePageInfo.getList());
    }

    @Override
    public Role getRoleByid(Integer id) {
        return roleMapper.selectById(id);
    }

    @Override
    public void updateRole(Role role) {
        role.setUpdateTime(LocalDateTime.now());
        roleMapper.updateById(role);
    }

    @Override
    public void deleteById(Integer id) {
        int count = userMapper.CountByRoleId(id);
        if (count > 0){
            throw new BusinessException("该角色下有用户，无法删除");
        }
        roleMapper.deleteById(id);
    }

    @Override
    public List<Role> findAllRoles() {
        return roleMapper.selecAll();
    }


}
