package com.example.gaokao.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PredictionRequest {

    @NotNull(message = "院校ID不能为空")
    private Long universityId;

    @NotNull(message = "专业ID不能为空")
    private Long majorId;

    @NotNull(message = "用户分数不能为空")
    private Integer userScore;
}
