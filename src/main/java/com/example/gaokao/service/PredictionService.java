package com.example.gaokao.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.gaokao.dto.PredictionRequest;
import com.example.gaokao.entity.PredictionRecord;

import java.util.List;
import java.util.Map;

public interface PredictionService extends IService<PredictionRecord> {

    Map<String, Object> analyzePrediction(Long userId, PredictionRequest request);

    List<PredictionRecord> getPredictionHistory(Long userId);

    List<Map<String, Object>> getRecommendations(Long userId);
}
