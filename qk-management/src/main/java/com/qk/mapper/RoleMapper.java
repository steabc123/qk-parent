package com.qk.mapper;

import com.qk.entity.Role;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RoleMapper {


    @Insert("insert into role (name, label, remark, create_time, update_time) values (#{name},#{label},#{remark},#{createTime},#{updateTime})")
    public void insertRole(Role role);


    List<Role> SelectByCondition(@Param("name") String name, @Param("label") String label);

    @Select("select * from role where id = #{id}")
    Role selectById(Integer id);

    void updateById(Role role);

    @Delete("delete from role where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from role")
    List<Role> selecAll();
}

