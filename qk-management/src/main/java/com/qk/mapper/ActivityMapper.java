package com.qk.mapper;

import com.qk.entity.Activity;
import com.qk.entity.Course;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ActivityMapper {


    List<Activity> selectByCondition(@Param("channel") Integer channel, @Param("type")Integer type, @Param("status")Integer status);

    @Delete("delete from activity where id = #{id}")
    void deleteById(Integer id);

    @Insert("insert into activity(channel, name, start_time, end_time, description, type, discount, voucher, create_time, update_time) " +
            "values(#{channel},#{name},#{startTime},#{endTime},#{description},#{type},#{discount},#{voucher},#{createTime},#{updateTime})")
    void insertActivity(Activity activity);

    @Select("select * from activity where id = #{id}")
    Activity selectById(Integer id);

    void updateActivity(Activity activity);

    @Select("select * from activity where type = #{type}")
    List<Activity> selectByType(Integer type);

    @Select("select * from course where subject=#{subject}")
    List<Course> selectCourseBySubject(Integer subject);
}
