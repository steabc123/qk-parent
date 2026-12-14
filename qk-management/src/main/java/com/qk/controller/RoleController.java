package com.qk.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.entity.Role;
import com.qk.service.RoleService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/roles")
public class RoleController {
    @Autowired
    private RoleService roleService;

    /**
     * 新增部门
     * @param role
     * @return
     */
    @PostMapping
    public Result addRoles(@RequestBody Role role){
        log.info("新增部门:{}",role);
        roleService.addRoles(role);
        return Result.success();
    }

    /**
     *条件分页查询
     * @param name 角色名称
     * @param label 信息
     * @param page 页码
     * @param pageSize
     * @return 分页查询结果
     */
    @GetMapping
    public Result RolesList(String name, String label, @RequestParam(defaultValue = "1")Integer page,@RequestParam(defaultValue = "10")Integer pageSize){
        log.info("条件分页查询:name = {},label = {},page = {},pageSize = {}",name,label,page,pageSize);
        PageResult<Role> rolePageResult = roleService.roleList(name, label, page, pageSize);
        return Result.success(rolePageResult);

    }

    /**
     * 根据id查询角色信息
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result getRoleById(@PathVariable Integer id){
        log.info("根据id查询角色信息:{}",id);
        Role roleByid = roleService.getRoleByid(id);
        return Result.success(roleByid);
    }

    /**
     * 修改角色
     * @param role
     * @return
     */
    @PutMapping
    public Result updateRole(@RequestBody Role role){
        log.info("{修改角色:{}",role);
        roleService.updateRole(role);
        return Result.success();
    }

    /**
     * 删除角色
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Result deleteRole(@PathVariable("id") Integer id){
        log.info("删除角色：{}",id);
        roleService.deleteById(id);
        return Result.success();
    }

    /**
     * 查询所有的角色信息
     * @return
     */
    @GetMapping("/list")
    public Result findAllRoles(){
        List<Role> allRoles = roleService.findAllRoles();
        log.info("查询所有的角色信息",allRoles.size());
        return Result.success(allRoles);

    }



}
