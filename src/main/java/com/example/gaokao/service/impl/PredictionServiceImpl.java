package com.example.gaokao.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.gaokao.dto.PredictionRequest;
import com.example.gaokao.entity.PredictionRecord;
import com.example.gaokao.entity.UniversityMajor;
import com.example.gaokao.entity.User;
import com.example.gaokao.mapper.PredictionRecordMapper;
import com.example.gaokao.mapper.UniversityMajorMapper;
import com.example.gaokao.mapper.UserMapper;
import com.example.gaokao.service.PredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PredictionServiceImpl extends ServiceImpl<PredictionRecordMapper, PredictionRecord> implements PredictionService {

    @Autowired
    private PredictionRecordMapper predictionRecordMapper;

    @Autowired
    private UniversityMajorMapper universityMajorMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public Map<String, Object> analyzePrediction(Long userId, PredictionRequest request) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        Integer userScore = request.getUserScore();
        if (userScore == null) {
            userScore = user.getScore();
        }

        if (userScore == null) {
            throw new RuntimeException("请先设置高考分数或提供分数参数");
        }

        // 查询院校专业的录取数据
        LambdaQueryWrapper<UniversityMajor> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UniversityMajor::getUniversityId, request.getUniversityId())
                .eq(UniversityMajor::getMajorId, request.getMajorId())
                .orderByDesc(UniversityMajor::getAdmissionYear)
                .last("LIMIT 1");

        UniversityMajor universityMajor = universityMajorMapper.selectOne(wrapper);

        if (universityMajor == null) {
            throw new RuntimeException("未找到该院校专业的录取数据");
        }

        // 计算录取概率
        BigDecimal probability = calculateProbability(userScore, universityMajor);

        // 生成分析说明
        String analysis = generateAnalysis(userScore, universityMajor, probability);

        // 保存预测记录
        PredictionRecord record = new PredictionRecord();
        record.setUserId(userId);
        record.setUniversityId(request.getUniversityId());
        record.setMajorId(request.getMajorId());
        record.setProbability(probability);
        record.setPredictedScore(universityMajor.getMinScore());
        record.setUserScore(userScore);
        record.setAnalysis(analysis);

        predictionRecordMapper.insert(record);

        // 返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("probability", probability);
        result.put("predictedScore", universityMajor.getMinScore());
        result.put("userScore", userScore);
        result.put("analysis", analysis);
        result.put("recordId", record.getId());

        return result;
    }

    @Override
    public List<PredictionRecord> getPredictionHistory(Long userId) {
        LambdaQueryWrapper<PredictionRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PredictionRecord::getUserId, userId)
                .orderByDesc(PredictionRecord::getCreatedAt);
        return predictionRecordMapper.selectList(wrapper);
    }

    @Override
    public List<Map<String, Object>> getRecommendations(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null || user.getScore() == null) {
            throw new RuntimeException("请先设置高考分数");
        }

        Integer userScore = user.getScore();

        // 查询所有院校专业数据
        LambdaQueryWrapper<UniversityMajor> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UniversityMajor::getAdmissionYear, 2024);
        List<UniversityMajor> allData = universityMajorMapper.selectList(wrapper);

        // 根据分数筛选并计算概率
        List<Map<String, Object>> recommendations = new ArrayList<>();

        for (UniversityMajor data : allData) {
            BigDecimal probability = calculateProbability(userScore, data);
            int probInt = probability.intValue();

            // 筛选概率在30%-85%之间的作为推荐
            if (probInt >= 30 && probInt <= 85) {
                Map<String, Object> item = new HashMap<>();
                item.put("universityId", data.getUniversityId());
                item.put("majorId", data.getMajorId());
                item.put("minScore", data.getMinScore());
                item.put("avgScore", data.getAvgScore());
                item.put("maxScore", data.getMaxScore());
                item.put("probability", probability);
                item.put("minRank", data.getMinRank());
                recommendations.add(item);
            }
        }

        // 按概率降序排序
        recommendations.sort((a, b) -> {
            BigDecimal probA = (BigDecimal) a.get("probability");
            BigDecimal probB = (BigDecimal) b.get("probability");
            return probB.compareTo(probA);
        });

        // 返回前20条
        return recommendations.stream()
                .limit(20)
                .collect(Collectors.toList());
    }

    private BigDecimal calculateProbability(Integer userScore, UniversityMajor data) {
        if (userScore == null || data.getMinScore() == null) {
            return BigDecimal.ZERO;
        }

        int scoreDiff = userScore - data.getMinScore();
        int range = data.getMaxScore() - data.getMinScore();

        if (range == 0) {
            range = 10; // 防止除零
        }

        BigDecimal probability;
        if (scoreDiff >= 20) {
            probability = new BigDecimal("95");
        } else if (scoreDiff >= 10) {
            probability = new BigDecimal("80");
        } else if (scoreDiff >= 0) {
            // 线性计算 60%-80%
            double rate = 60 + (scoreDiff * 2.0);
            probability = BigDecimal.valueOf(rate);
        } else if (scoreDiff >= -10) {
            // 线性计算 30%-60%
            double rate = 30 + ((scoreDiff + 10) * 3.0);
            probability = BigDecimal.valueOf(rate);
        } else if (scoreDiff >= -20) {
            // 线性计算 10%-30%
            double rate = 10 + ((scoreDiff + 20) * 2.0);
            probability = BigDecimal.valueOf(rate);
        } else {
            probability = new BigDecimal("5");
        }

        return probability.setScale(2, RoundingMode.HALF_UP);
    }

    private String generateAnalysis(Integer userScore, UniversityMajor data, BigDecimal probability) {
        StringBuilder analysis = new StringBuilder();
        int scoreDiff = userScore - data.getMinScore();

        analysis.append("您的分数：").append(userScore).append("分\n");
        analysis.append("该专业最低录取分：").append(data.getMinScore()).append("分\n");
        analysis.append("分差：").append(scoreDiff > 0 ? "+" : "").append(scoreDiff).append("分\n");
        analysis.append("录取概率：").append(probability).append("%\n\n");

        if (scoreDiff >= 20) {
            analysis.append("分析：您的分数远高于该专业录取线，录取希望非常大。");
        } else if (scoreDiff >= 10) {
            analysis.append("分析：您的分数高于该专业录取线，录取希望较大。");
        } else if (scoreDiff >= 0) {
            analysis.append("分析：您的分数略高于该专业录取线，有一定录取希望。");
        } else if (scoreDiff >= -10) {
            analysis.append("分析：您的分数略低于该专业录取线，存在一定风险。");
        } else if (scoreDiff >= -20) {
            analysis.append("分析：您的分数低于该专业录取线，录取风险较大。");
        } else {
            analysis.append("分析：您的分数明显低于该专业录取线，录取希望较小。");
        }

        return analysis.toString();
    }
}
