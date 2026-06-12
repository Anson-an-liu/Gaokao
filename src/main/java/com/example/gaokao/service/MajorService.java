package com.example.gaokao.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.gaokao.entity.Major;

import java.util.List;

public interface MajorService extends IService<Major> {

    IPage<Major> getMajorList(Page<Major> page, String keyword, String category);

    Major getMajorById(Long id);

    List<Major> getMajorsByName(String name);
}
