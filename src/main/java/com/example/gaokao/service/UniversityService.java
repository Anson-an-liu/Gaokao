package com.example.gaokao.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.gaokao.entity.University;

import java.util.List;

public interface UniversityService extends IService<University> {

    IPage<University> getUniversityList(Page<University> page, String keyword, String province, String type, String level);

    University getUniversityById(Long id);

    List<University> getUniversitiesByName(String name);
}
