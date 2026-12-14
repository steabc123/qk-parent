package com.qk.service;

import com.qk.common.PageResult;
import com.qk.dto.UserDto;
import com.qk.entity.LoginResultVo;
import com.qk.entity.User;

import java.util.List;

public interface UserService {
    PageResult<User> getUsers(UserDto userDto);

    PageResult<User> getUser(String name, Integer status, String phone, Integer depId, Integer page, Integer pageSize);

    void addUser(User user);

    void removeUsers(List<Integer> ids);

    User getUserById(Integer id);

    void updateUser(User user);

    List<User> findAllUsers();

    List<User> findByRole(String roleLabel);

    List<User> findByDept(Integer deptId);

    LoginResultVo login(String username, String password);
}
