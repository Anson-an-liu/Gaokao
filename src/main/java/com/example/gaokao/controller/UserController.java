package com.example.gaokao.controller;

import com.example.gaokao.entity.User;
import com.example.gaokao.service.UserService;
import com.example.gaokao.utils.JwtUtils;
import com.example.gaokao.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtils jwtUtils;

    @GetMapping("/profile")
    public Result<User> getProfile(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "");
            Long userId = jwtUtils.getUserId(token);
            User user = userService.getUserById(userId);
            if (user == null) {
                return Result.notFound("用户不存在");
            }
            user.setPassword(null); // 不返回密码
            return Result.success(user);
        } catch (Exception e) {
            return Result.unauthorized("token无效");
        }
    }

    @PutMapping("/profile")
    public Result<User> updateProfile(@RequestHeader("Authorization") String authHeader,
                                      @RequestBody User user) {
        try {
            String token = authHeader.replace("Bearer ", "");
            Long userId = jwtUtils.getUserId(token);
            user.setId(userId);
            user.setPassword(null); // 不允许通过此接口修改密码
            User updatedUser = userService.updateUser(user);
            updatedUser.setPassword(null);
            return Result.success("更新成功", updatedUser);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/score")
    public Result<User> updateScore(@RequestHeader("Authorization") String authHeader,
                                    @RequestBody Map<String, Integer> scoreData) {
        try {
            String token = authHeader.replace("Bearer ", "");
            Long userId = jwtUtils.getUserId(token);
            Integer score = scoreData.get("score");
            Integer rank = scoreData.get("rank");
            User user = userService.updateUserScore(userId, score, rank);
            user.setPassword(null);
            return Result.success("成绩更新成功", user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
