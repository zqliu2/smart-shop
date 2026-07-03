package com.smartshop.service;

import com.smartshop.entity.Role;
import com.smartshop.entity.User;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {

    User findByUsername(String username);

    List<Role> findRolesByUserId(Integer userId);
}
