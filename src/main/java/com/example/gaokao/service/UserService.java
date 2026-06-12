package com.example.gaokao.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.gaokao.dto.LoginRequest;
import com.example.gaokao.dto.RegisterRequest;
import com.example.gaokao.entity.User;

import java.util.Map;

public interface UserService extends IService<User> {

    Map<String, String> login(LoginRequest request);

    Map<String, String> register(RegisterRequest request);

    User getUserById(Long id);

    User getUserByUsername(String username);

    User updateUser(User user);

    User updateUserScore(Long userId, Integer score, Integer rank);
}
