package com.example.gaokao.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.gaokao.entity.University;
import com.example.gaokao.mapper.UniversityMajorMapper;
import com.example.gaokao.service.UniversityService;
import com.example.gaokao.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/universities")
public class UniversityController {

    @Autowired
    private UniversityService universityService;

    @Autowired
    private UniversityMajorMapper universityMajorMapper;

    @GetMapping
    public Result<IPage<University>> getUniversityList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String province,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String level) {
        Page<University> pageParam = new Page<>(page, size);
        IPage<University> result = universityService.getUniversityList(pageParam, keyword, province, type, level);
        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result<University> getUniversityById(@PathVariable Long id) {
        University university = universityService.getUniversityById(id);
        if (university == null) {
            return Result.notFound("院校不存在");
        }
        return Result.success(university);
    }

    @GetMapping("/{id}/majors")
    public Result<List<Map<String, Object>>> getUniversityMajors(@PathVariable Long id) {
        List<Map<String, Object>> majors = universityMajorMapper.getMajorsByUniversityId(id);
        return Result.success(majors);
    }

    @GetMapping("/search")
    public Result<List<University>> searchUniversities(@RequestParam String name) {
        List<University> universities = universityService.getUniversitiesByName(name);
        return Result.success(universities);
    }
}
