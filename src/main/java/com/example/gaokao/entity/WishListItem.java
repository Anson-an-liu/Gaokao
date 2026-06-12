package com.example.gaokao.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("wish_list_items")
public class WishListItem {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long wishListId;

    private Long universityId;

    private Long majorId;

    private Integer priority;

    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
