package com.xl.minmall.controller;

import com.xl.minmall.common.ApiCode;
import com.xl.minmall.common.ApiResponse;
import com.xl.minmall.exception.BusinessException;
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
    public ApiResponse<String> login(String username, String password) {
        //登录流程：1.验证用户名密码，2.生成token，3.返回token给用户
        User user = userAdminService.searchUserByUsername(username);
        if(user== null){
            throw new BusinessException(ApiCode.NOT_FOUND,"用户不存在");
        }
        //TODO 加密验证
        if(!user.getPassword().equals(password)){
            throw new BusinessException(ApiCode.BAD_REQUEST,"密码错误");
        }

        //TODO 生成token
        String token = "";
        return ApiResponse.success(token);
    }

    @PostMapping("/register")
    public ApiResponse<User> register(String username, String password) {
        //注册流程：1.验证用户名是否已存在，2.生成用户，3.返回结果给用户
        User user = userAdminService.searchUserByUsername(username);
        if(user != null){
            throw new BusinessException(ApiCode.BAD_REQUEST,"用户已存在");
        }
        user = new User();
        user.setUsername(username);

        //TODO 加密
        user.setPassword(password);
        userAdminService.register(user);
        return ApiResponse.success(user);
    }
}
