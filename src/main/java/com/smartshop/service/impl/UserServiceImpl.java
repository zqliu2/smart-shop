package com.smartshop.service.impl;

import com.smartshop.entity.Role;
import com.smartshop.entity.User;
import com.smartshop.mapper.UserMapper;
import com.smartshop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public List<Role> findRolesByUserId(Integer userId) {
        return userMapper.findRolesByUserId(userId);
    }
}
