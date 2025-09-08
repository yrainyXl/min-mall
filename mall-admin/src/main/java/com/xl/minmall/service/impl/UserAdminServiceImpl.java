package com.xl.minmall.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xl.minmall.mapper.UserMapper;
import com.xl.minmall.pojo.User;
import com.xl.minmall.service.UserAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserAdminServiceImpl implements UserAdminService {


    @Autowired
    UserMapper userMapper;

    public User searchUserByUsername(String username) {
        if(username==null){
            return null;
        }
        //todo 从缓存里面获取
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<User>();
        userQueryWrapper.eq("username", username);
        return userMapper.selectOne(userQueryWrapper);
    }


    public User register(User user) {
        if(user==null){
            return null;
        }
        userMapper.insert(user);
        return null;
    }
}
