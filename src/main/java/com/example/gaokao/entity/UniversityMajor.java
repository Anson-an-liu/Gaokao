package com.example.gaokao.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("university_majors")
public class UniversityMajor {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long universityId;

    private Long majorId;

    private Integer planCount;

    private Integer minScore;

    private Integer avgScore;

    private Integer maxScore;

    private Integer minRank;

    private Integer admissionYear;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
