package com.example.gaokao.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.gaokao.entity.University;
import com.example.gaokao.mapper.UniversityMapper;
import com.example.gaokao.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class UniversityServiceImpl extends ServiceImpl<UniversityMapper, University> implements UniversityService {

    @Autowired
    private UniversityMapper universityMapper;

    @Override
    public IPage<University> getUniversityList(Page<University> page, String keyword, String province, String type, String level) {
        LambdaQueryWrapper<University> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(keyword)) {
            wrapper.like(University::getName, keyword)
                    .or()
                    .like(University::getCode, keyword);
        }

        if (StringUtils.hasText(province)) {
            wrapper.eq(University::getProvince, province);
        }

        if (StringUtils.hasText(type)) {
            wrapper.eq(University::getType, type);
        }

        if (StringUtils.hasText(level)) {
            wrapper.like(University::getLevel, level);
        }

        wrapper.orderByDesc(University::getLevel);
        return universityMapper.selectPage(page, wrapper);
    }

    @Override
    public University getUniversityById(Long id) {
        return universityMapper.selectById(id);
    }

    @Override
    public List<University> getUniversitiesByName(String name) {
        LambdaQueryWrapper<University> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(University::getName, name);
        return universityMapper.selectList(wrapper);
    }
}
