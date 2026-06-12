package com.example.gaokao.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class WishListRequest {

    @NotBlank(message = "志愿表名称不能为空")
    private String name;

    private String province;

    private Integer year;
}
