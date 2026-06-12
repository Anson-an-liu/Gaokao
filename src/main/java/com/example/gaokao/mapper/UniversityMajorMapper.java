package com.example.gaokao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.gaokao.entity.UniversityMajor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface UniversityMajorMapper extends BaseMapper<UniversityMajor> {

    List<Map<String, Object>> getMajorsByUniversityId(@Param("universityId") Long universityId);
}
