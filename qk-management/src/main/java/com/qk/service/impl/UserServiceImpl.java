package com.qk.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.dto.UserDto;
import com.qk.entity.LoginResultVo;
import com.qk.entity.User;
import com.qk.exception.BusinessException;
import com.qk.mapper.UserMapper;
import com.qk.service.UserService;
import com.qk.utils.JwtUtils;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public PageResult<User> getUsers(UserDto userDto) {
        PageHelper.startPage(userDto.getPage(),userDto.getPageSize());
        List<User> users =  userMapper.selectUsers(userDto);
        PageInfo<User> userPageInfo = new PageInfo<>(users);

        return new PageResult<>(userPageInfo.getTotal(),userPageInfo.getList());
    }

    @Override
    public PageResult<User> getUser(String name, Integer status, String phone, Integer depId, Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<User> userList =  userMapper.selectUser(name,status,phone,depId);
        PageInfo<User> userPageInfo = new PageInfo<>(userList);
        return new PageResult<>(userPageInfo.getTotal(),userPageInfo.getList());
    }

    @Override
    public void addUser(User user) {
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        //增加用用户数据给用户设置一个初始的密码，用户名+123，通过md5加密
        String originPassword = user.getUsername()+"123";
        String password = DigestUtils.md5DigestAsHex(originPassword.getBytes());
        user.setPassword(password);
        userMapper.insertUser(user);
    }

    @Override
    public void removeUsers(List<Integer> ids) {
        //遍历ids，然后一个一个删除 delete from user where id = ?
        /*for (Integer id : ids){
            userMapper.deleteById(id);
        }*/

        //delete from user where id in (?,?,?,?) ====>foreach

        userMapper.deleteByIds(ids);
    }

    @Override
    public User getUserById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public void updateUser(User user) {
        user.setPassword(DigestUtils.md5DigestAsHex((user.getPassword()+"123").getBytes()));
        user.setUpdateTime(LocalDateTime.now());
        userMapper.updateUser(user);
    }

    @Override
    public List<User> findAllUsers() {
        return userMapper.selectAllUsers();
    }

    @Override
    public List<User> findByRole(String roleLabel) {
        return userMapper.selectByRoles(roleLabel);
    }

    @Override
    public List<User> findByDept(Integer deptId) {
        return userMapper.selectByDept(deptId);
    }

    /**
     * 用户登录
     * @param username
     * @param password
     * @return
     */
    @Override
    public LoginResultVo login(String username, String password) {
        //查询用户信息
        User user = userMapper.selectByUsername(username);
        if (user == null || !user.getPassword().equals(DigestUtils.md5DigestAsHex(password.getBytes()))){
            //return null;// 用户不存在或者密码错误
            throw new BusinessException("用户名或密码错误");
        }
        //校验用户状态
        if (user.getStatus() != 1){ //表示停用,以后在开发过程中会有很多的状态，所以不等于1是比较科学的
            //return null;//状态异常，不允许登录
            throw new BusinessException("对不起，您的账号已停用");
        }

        //构造登录结果
        LoginResultVo loginResult = new LoginResultVo();
        loginResult.setId(user.getId());
        loginResult.setUsername(user.getUsername());
        loginResult.setName(user.getName());
        loginResult.setImage(user.getImage());
        loginResult.setRoleLabel(user.getRoleLabel());
        //loginResult.setToken("");//暂时不考虑token，先返回空字符串

        //生成Jwt令牌
        Map<String,Object> claims = new HashMap<>();
        claims.put("id",user.getId());
        claims.put("username",user.getUsername());
        String jwt = JwtUtils.generateToken(claims);
        loginResult.setToken(jwt);

        return loginResult;
    }


}
