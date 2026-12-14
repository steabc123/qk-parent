package com.qk.controller;


import com.qk.anno.LogOperation;
import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.dto.UserDto;
import com.qk.entity.User;
import com.qk.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/users")
@RestController
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 分页查询用户列表
     * @param userDto
     * @return
     */
    @GetMapping
    public Result getUsers(UserDto userDto){
        log.info("分页查询用户列表: {}Hello World", userDto);
        PageResult<User> userPage= userService.getUsers(userDto);
        return Result.success(userPage);
    }

    /**
     * 条件分页查询用户
     */
    public Result getUser(String name, Integer status, String phone, Integer depId, @RequestParam(defaultValue = "1")Integer page,@RequestParam(defaultValue = "10") Integer pageSize){
        log.info("条件分页查询用户: name={}, status={}, phone={}, deptId={}, page={}, pageSize={}", name, status, phone, depId, page, pageSize);
        PageResult<User> user = userService.getUser(name, status, phone, depId, page, pageSize);
        return Result.success(user);
    }

    /**
     * 添加用户
     * @param user
     * @return
     */
    @LogOperation
    @PostMapping
    public Result addUser(@RequestBody User user){
        log.info("添加用户: {}", user);
        userService.addUser(user);
        return Result.success();

    }

    /**
     * 批量删除用户
     * @param ids
     * @return
     */
    @LogOperation
    @DeleteMapping("/{ids}")
    public Result removeUsers(@PathVariable List<Integer> ids){
        log.info("批量删除用户: ids={}", ids);
        userService.removeUsers(ids);
        return Result.success();
    }

    /**
     * 根据id查询用户信息
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result getUserById(@PathVariable Integer id){
        log.info("根据id查询用户: id={}", id);
        User user = userService.getUserById(id);
        return Result.success(user);

    }

    /**
     * 修改用户的信息
     * @param user
     * @return
     */
    @LogOperation
    @PutMapping
    public Result updateUser(@RequestBody User user){
        log.info("修改用户: {}", user);
        userService.updateUser(user);
        return Result.success();
    }

    /**
     * 查询所有的用户
     * @return
     */
    @GetMapping("/list")
    public Result findAllUsers(){
        log.info("查询所有用户");
        List<User> userList = userService.findAllUsers();
        return Result.success(userList);
    }

    /**
     *根据角色查询用户
     * @param roleLabel
     * @return
     */
    @GetMapping("/role/{roleLabel}")
    public Result findByRole(@PathVariable String roleLabel){
        log.info("根据角色查询用户: roleLabel={}", roleLabel);
        List<User> users = userService.findByRole(roleLabel);
        return Result.success(users);
    }

    /**
     * 根据部门查询用户
     * @param deptId
     * @return
     */
    @GetMapping("/dept/{deptId}")
    public Result findByDept(@PathVariable Integer deptId){
        log.info("根据部门查询用户: deptId={}", deptId);
        List<User> usersList =  userService.findByDept(deptId);
        return Result.success(usersList);
    }




}