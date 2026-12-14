package com.qk.mapper;

import com.qk.dto.UserDto;

import com.qk.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper {

    List<User> selectUsers(UserDto userDto);

    List<User> selectUser(String name, Integer status, String phone, Integer deptId);

    @Insert("insert into user (id, username, password, name, phone, email, gender, status, dept_id, role_id, image, remark, create_time, update_time) " +
            "values (null,#{username}, #{password}, #{name}, #{phone}, #{email}, #{gender}, #{status}, #{deptId}, #{roleId}, #{image}, #{remark}, #{createTime}, #{updateTime})")
    void insertUser(User user);

    void deleteByIds(List<Integer> ids);

    @Select("select * from user where id = #{id}")
    User selectById(Integer id);
    //查询user表下是否有deptId
    @Select("select count(*) from user where dept_id = #{deptId}")
    int CountByDeptId(Integer deptId);
    //查询user表下是否有roleid
    @Select("select count(*) from user where role_id = #{roleId}")
    int CountByRoleId(Integer id);

    void updateUser(User user);

    @Select("select * from user")
    List<User> selectAllUsers();

    List<User> selectByRoles(String roleLabel);

    List<User> selectByDept(Integer deptId);

    @Select("select u.* , r.label as role_label from user u left join role r on u.role_id = r.id where u.username = #{username}")
    User selectByUsername(String username);
}
