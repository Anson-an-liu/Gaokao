package com.example.gaokao.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.gaokao.entity.Major;
import com.example.gaokao.service.MajorService;
import com.example.gaokao.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/majors")
public class MajorController {

    @Autowired
    private MajorService majorService;

    @GetMapping
    public Result<IPage<Major>> getMajorList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category) {
        Page<Major> pageParam = new Page<>(page, size);
        IPage<Major> result = majorService.getMajorList(pageParam, keyword, category);
        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result<Major> getMajorById(@PathVariable Long id) {
        Major major = majorService.getMajorById(id);
        if (major == null) {
            return Result.notFound("专业不存在");
        }
        return Result.success(major);
    }

    @GetMapping("/search")
    public Result<List<Major>> searchMajors(@RequestParam String name) {
        List<Major> majors = majorService.getMajorsByName(name);
        return Result.success(majors);
    }
}
