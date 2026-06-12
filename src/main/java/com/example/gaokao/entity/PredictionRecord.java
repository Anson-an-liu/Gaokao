package com.example.gaokao.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("prediction_records")
public class PredictionRecord {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long universityId;

    private Long majorId;

    private BigDecimal probability;

    private Integer predictedScore;

    private Integer userScore;

    private String analysis;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
