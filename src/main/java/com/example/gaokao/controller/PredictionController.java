package com.example.gaokao.controller;

import com.example.gaokao.dto.PredictionRequest;
import com.example.gaokao.entity.PredictionRecord;
import com.example.gaokao.service.PredictionService;
import com.example.gaokao.utils.JwtUtils;
import com.example.gaokao.utils.Result;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/prediction")
public class PredictionController {

    @Autowired
    private PredictionService predictionService;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/analyze")
    public Result<Map<String, Object>> analyzePrediction(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody PredictionRequest request) {
        try {
            String token = authHeader.replace("Bearer ", "");
            Long userId = jwtUtils.getUserId(token);
            Map<String, Object> result = predictionService.analyzePrediction(userId, request);
            return Result.success("分析完成", result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/history")
    public Result<List<PredictionRecord>> getPredictionHistory(
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "");
            Long userId = jwtUtils.getUserId(token);
            List<PredictionRecord> history = predictionService.getPredictionHistory(userId);
            return Result.success(history);
        } catch (Exception e) {
            return Result.unauthorized("token无效");
        }
    }

    @GetMapping("/recommendations")
    public Result<List<Map<String, Object>>> getRecommendations(
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "");
            Long userId = jwtUtils.getUserId(token);
            List<Map<String, Object>> recommendations = predictionService.getRecommendations(userId);
            return Result.success(recommendations);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
