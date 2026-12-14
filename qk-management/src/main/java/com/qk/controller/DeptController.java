package com.qk.controller;

import com.qk.anno.LogOperation;
import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.entity.Dept;
import com.qk.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.Controller;
import java.util.List;


@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;

    /**
     * 新增部门
     */
    @LogOperation
    @PostMapping
    public Result addDept(@RequestBody Dept dept){
        log.info("新增部门:{}",dept);
        deptService.addDept(dept);
        return Result.success();
    }



    /**
     * 条件分页查询部门
     * @param name
     * @param status
     * @param page
     * @param pageSize
     * @return
     */
    @GetMapping
    public Result listDepts(String name , Integer status , @RequestParam(defaultValue = "1") Integer page,@RequestParam(defaultValue = "10")Integer pageSize){
        log.info("条件分页查询部门:name = {},status = {},page = {},pageSize={}",name,status,page,pageSize);
        PageResult<Dept> deptList = deptService.deptsList(name, status, page, pageSize);
        return Result.success(deptList);

    }

    /**
     * 根据id查询部门
     * @param id
     * @return 查询结果
     */
    @GetMapping("/{id}")
    public Result getDeptById (@PathVariable Integer id){
        log.info("根据id查询部门:{}",id);
        Dept deptById = deptService.getDeptById(id);
        return Result.success(deptById);
    }

    /**
     * 修改部门
     * @param dept 部门信息
     * @return 统一响应结果
     */

    @LogOperation
    @PutMapping
    public Result updateDept(@RequestBody Dept dept){
        log.info("修改部门:{}",dept);
        deptService.updeteDept(dept);
        return Result.success();
    }

    /**
     * 删除部门
     * @param id
     * @return
     */
    @LogOperation
    @DeleteMapping("/{id}")
    public Result deleteDept(@PathVariable("id")Integer id){
        log.info("删除部门:{}",id);
    deptService.deleteDept(id);
    return Result.success();
    }

    /**
     * 查询所有正常部门
     * @return
     */
    @GetMapping("/list")
    public Result findAllDepts(){
       List<Dept> deptLists = deptService.findAllDepts();
        log.info("查询全部正常状态部门:{}",deptLists.size());
       return Result.success(deptLists);

    }



}
