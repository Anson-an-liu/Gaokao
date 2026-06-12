package com.example.gaokao.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("universities")
public class University {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String code;

    private String province;

    private String city;

    private String type;

    private String level;

    private String website;

    private String logo;

    private String description;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
