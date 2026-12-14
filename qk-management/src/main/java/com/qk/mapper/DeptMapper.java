package com.qk.mapper;

import com.qk.entity.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    /**
     * 插入部门信息
     */
    @Insert("insert into dept (name, status, create_time, update_time) values (#{name},#{status},#{createTime},#{updateTime})")
    void insert(Dept dept);

    List<Dept> selectByCondition(@Param("name") String name, @Param("status") Integer status);

    @Select("select * from dept where id = #{id}")
    Dept selectById(Integer id);

    //@Update("update dept set name = #{name} ,status = #{status},update_time = #{updateTime} where id = #{id}")
    void updateById(Dept dept);

    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);


    @Select("select id,name,status,create_time,update_time from dept where status = 1 order by update_time desc ")
    List<Dept> selectAllDepts();
}
