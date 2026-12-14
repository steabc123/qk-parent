package com.qk.service;

import com.qk.common.PageResult;
import com.qk.entity.Role;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface RoleService {

    void addRoles(Role role);

    PageResult<Role> roleList(String name, String label, Integer page, Integer pageSize);

    Role getRoleByid(Integer id);

    void updateRole(Role role);

    void deleteById(Integer id);

    List<Role> findAllRoles();
}
