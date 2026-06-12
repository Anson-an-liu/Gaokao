package com.example.gaokao.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("wish_lists")
public class WishList {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String name;

    private String province;

    private Integer admissionYear;

    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
