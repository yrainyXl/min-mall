package com.xl.minmall.controller;

import com.xl.minmall.pojo.User;
import com.xl.minmall.service.UserAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserAdminController {

    @Autowired
    UserAdminService userAdminService;

    @GetMapping("/login")
    public String login(String username, String password) {
        //TODO 异常处理
        //登录流程：1.验证用户名密码，2.生成token，3.返回token给用户
        User user = userAdminService.searchUserByUsername(username);
        if(user== null){
            throw new RuntimeException("用户不存在");
        }
        //TODO 加密验证
        if(!user.getPassword().equals(password)){
            throw new RuntimeException("密码错误");
        }

        //TODO 生成token
        return "token";
    }

    @PostMapping("/register")
    public String register(String username, String password) {
        //注册流程：1.验证用户名是否已存在，2.生成用户，3.返回结果给用户
        User user = userAdminService.searchUserByUsername(username);
        if(user != null){
            throw new RuntimeException("用户已存在");
        }
        user = new User();
        user.setUsername(username);

        //TODO 加密
        user.setPassword(password);
        userAdminService.register(user);
        return "注册成功";
    }
}
