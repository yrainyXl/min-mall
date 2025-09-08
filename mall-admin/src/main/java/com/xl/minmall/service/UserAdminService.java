package com.xl.minmall.service;

import com.xl.minmall.pojo.User;

public interface UserAdminService {

    public User searchUserByUsername(String username);

    public User register(User  user);
}
