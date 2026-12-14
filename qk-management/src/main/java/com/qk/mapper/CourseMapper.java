package com.qk.mapper;

import com.qk.entity.Course;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CourseMapper {

    List<Course> selectByCondition(@Param("name")String name, @Param("subject") Integer subject, @Param("target") Integer target);

    @Delete("delete from course where id = #{id}")
    void deleteById(Integer id);

    @Insert("insert into course ( subject, name, price, target, description, create_time, update_time) values (#{subject},#{name},#{price},#{target},#{description},#{createTime},#{updateTime})")
    void insertCourse(Course course);

    @Select("select * from course where id = #{id}")
    Course selectById(Integer id);


    void updateCourse(Course course);

    @Select("select * from course ")
    List<Course> selectAllCourses();

    @Select("select * from course where subject=#{subject}")
    List<Course> selectCourseBySubject(Integer subject);
}
