package com.qk.service;

import com.qk.common.PageResult;
import com.qk.entity.Course;

import java.util.List;

public interface CourseService {
    PageResult<Course> listCourse(String name, Integer subject, Integer target, Integer page, Integer pageSize);

    void removeCourse(Integer id);

    void addCourse(Course course);

    Course selectById(Integer id);

    void updateCourse(Course course);

    List<Course> findAllCourses();

    List<Course> selectCourseBySubject(Integer subject);
}
