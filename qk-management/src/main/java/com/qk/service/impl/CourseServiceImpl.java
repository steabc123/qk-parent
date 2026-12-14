package com.qk.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qk.common.PageResult;
import com.qk.entity.Course;
import com.qk.mapper.CourseMapper;
import com.qk.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    private CourseMapper courseMapper;

    @Override
    public PageResult<Course> listCourse(String name, Integer subject, Integer target, Integer page, Integer pageSize) {

        PageHelper.startPage(page,pageSize);
        List<Course> courses = courseMapper.selectByCondition(name, subject, target);
        PageInfo<Course> coursePageInfo = new PageInfo<>(courses);
        return new PageResult<>(coursePageInfo.getTotal(),coursePageInfo.getList());
    }

    @Override
    public void removeCourse(Integer id) {
        courseMapper.deleteById(id);
    }

    @Override
    public void addCourse(Course course) {
        course.setCreateTime(LocalDateTime.now());
        course.setUpdateTime(LocalDateTime.now());
        courseMapper.insertCourse(course);
    }

    @Override
    public Course selectById(Integer id) {
        return courseMapper.selectById(id);
    }

    @Override
    public void updateCourse(Course course) {
        course.setUpdateTime(LocalDateTime.now());
        courseMapper.updateCourse(course);
    }

    @Override
    public List<Course> findAllCourses() {
        return courseMapper.selectAllCourses();
    }
    @Override
    public List<Course> selectCourseBySubject(Integer subject) {
        return courseMapper.selectCourseBySubject(subject);
    }
}
