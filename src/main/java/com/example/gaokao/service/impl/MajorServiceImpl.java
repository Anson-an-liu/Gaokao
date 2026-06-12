package com.example.gaokao.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.gaokao.entity.Major;
import com.example.gaokao.mapper.MajorMapper;
import com.example.gaokao.service.MajorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class MajorServiceImpl extends ServiceImpl<MajorMapper, Major> implements MajorService {

    @Autowired
    private MajorMapper majorMapper;

    @Override
    public IPage<Major> getMajorList(Page<Major> page, String keyword, String category) {
        LambdaQueryWrapper<Major> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(keyword)) {
            wrapper.like(Major::getName, keyword)
                    .or()
                    .like(Major::getCode, keyword);
        }

        if (StringUtils.hasText(category)) {
            wrapper.eq(Major::getCategory, category);
        }

        wrapper.orderByAsc(Major::getCode);
        return majorMapper.selectPage(page, wrapper);
    }

    @Override
    public Major getMajorById(Long id) {
        return majorMapper.selectById(id);
    }

    @Override
    public List<Major> getMajorsByName(String name) {
        LambdaQueryWrapper<Major> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(Major::getName, name);
        return majorMapper.selectList(wrapper);
    }
}
