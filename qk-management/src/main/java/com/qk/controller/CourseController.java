package com.qk.controller;


import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.entity.Course;
import com.qk.service.CourseService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@Slf4j
public class CourseController {
    @Autowired
    private CourseService courseService;


    @GetMapping
    public Result listCourse(String name, Integer subject, Integer target, @RequestParam(defaultValue = "1")Integer page,@RequestParam(defaultValue = "10")Integer pageSize){
        log.info("课程列表查询: name={},subject={},target={},page={},pageSize={}", name, subject, target, page, pageSize);
        PageResult<Course> coursePageResult = courseService.listCourse(name, subject, target, page, pageSize);
        return Result.success(coursePageResult);
    }

    @DeleteMapping("/{id}")
    public Result removeCourse(@PathVariable Integer id){
        log.info("删除课程{}",id);
        courseService.removeCourse(id);
        return Result.success();
    }
    @PostMapping
    public Result addCourses(@RequestBody Course course){
        log.info("新增课程{}",course);
        courseService.addCourse(course);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result selectById(@PathVariable Integer id){
        log.info("根据ID查询课程{}",id);
        Course course = courseService.selectById(id);
        return Result.success(course);
    }
    @PutMapping
    public Result updateCourse(@RequestBody Course course){
        log.info("修改课程{}",course);
        courseService.updateCourse(course);
        return Result.success();
    }
    @GetMapping("/list")
    public Result findAllCourses(){
        log.info("查询所有课程");
        List<Course> courseList = courseService.findAllCourses();
        return Result.success(courseList);
    }
    @GetMapping("/subject/{subject}")
    public Result selectCourseBySubject(@PathVariable Integer subject){
        log.info("根据科目查询课程{}",subject);
        List<Course> courses=courseService.selectCourseBySubject(subject);
        return Result.success(courses);
    }


}
