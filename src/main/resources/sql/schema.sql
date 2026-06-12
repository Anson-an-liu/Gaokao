-- 高考志愿填报系统数据库表结构

-- 创建数据库
CREATE DATABASE IF NOT EXISTS gaokao DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE gaokao;

-- 用户表
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    real_name VARCHAR(50) COMMENT '真实姓名',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    province VARCHAR(50) COMMENT '省份',
    score INT COMMENT '高考分数',
    `rank` INT COMMENT '排名',
    avatar VARCHAR(200) COMMENT '头像',
    status TINYINT DEFAULT 1 COMMENT '状态：0禁用，1启用',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 院校表
CREATE TABLE IF NOT EXISTS universities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '院校名称',
    code VARCHAR(20) COMMENT '院校代码',
    province VARCHAR(50) COMMENT '所在省份',
    city VARCHAR(50) COMMENT '所在城市',
    type VARCHAR(50) COMMENT '院校类型：综合、理工、师范等',
    level VARCHAR(50) COMMENT '院校层次：985、211、双一流等',
    website VARCHAR(200) COMMENT '官方网站',
    logo VARCHAR(200) COMMENT '院校Logo',
    description TEXT COMMENT '院校简介',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='院校表';

-- 专业表
CREATE TABLE IF NOT EXISTS majors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '专业名称',
    code VARCHAR(20) COMMENT '专业代码',
    category VARCHAR(50) COMMENT '专业类别',
    degree VARCHAR(50) COMMENT '学位类型',
    duration INT COMMENT '学制（年）',
    description TEXT COMMENT '专业介绍',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='专业表';

-- 院校专业关联表
CREATE TABLE IF NOT EXISTS university_majors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    university_id BIGINT NOT NULL COMMENT '院校ID',
    major_id BIGINT NOT NULL COMMENT '专业ID',
    plan_count INT COMMENT '招生计划人数',
    min_score INT COMMENT '最低分',
    avg_score INT COMMENT '平均分',
    max_score INT COMMENT '最高分',
    min_rank INT COMMENT '最低位次',
    year INT COMMENT '年份',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (university_id) REFERENCES universities(id) ON DELETE CASCADE,
    FOREIGN KEY (major_id) REFERENCES majors(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='院校专业关联表';

-- 志愿表
CREATE TABLE IF NOT EXISTS wish_lists (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    name VARCHAR(100) NOT NULL COMMENT '志愿表名称',
    province VARCHAR(50) COMMENT '报考省份',
    year INT COMMENT '报考年份',
    status TINYINT DEFAULT 1 COMMENT '状态：0草稿，1正式',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='志愿表';

-- 志愿详情表
CREATE TABLE IF NOT EXISTS wish_list_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    wish_list_id BIGINT NOT NULL COMMENT '志愿表ID',
    university_id BIGINT COMMENT '院校ID',
    major_id BIGINT COMMENT '专业ID',
    priority INT COMMENT '优先级（1-96）',
    status TINYINT DEFAULT 1 COMMENT '状态：0无效，1有效',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (wish_list_id) REFERENCES wish_lists(id) ON DELETE CASCADE,
    FOREIGN KEY (university_id) REFERENCES universities(id) ON DELETE SET NULL,
    FOREIGN KEY (major_id) REFERENCES majors(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='志愿详情表';

-- 录取预测记录表
CREATE TABLE IF NOT EXISTS prediction_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    university_id BIGINT COMMENT '院校ID',
    major_id BIGINT COMMENT '专业ID',
    probability DECIMAL(5,2) COMMENT '录取概率（%）',
    predicted_score INT COMMENT '预测分数线',
    user_score INT COMMENT '用户分数',
    analysis TEXT COMMENT '分析说明',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (university_id) REFERENCES universities(id) ON DELETE SET NULL,
    FOREIGN KEY (major_id) REFERENCES majors(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='录取预测记录表';

-- 系统配置表
CREATE TABLE IF NOT EXISTS system_config (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    config_key VARCHAR(100) NOT NULL UNIQUE COMMENT '配置键',
    config_value VARCHAR(500) COMMENT '配置值',
    description VARCHAR(200) COMMENT '配置说明',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统配置表';

-- 插入初始数据
INSERT INTO system_config (config_key, config_value, description) VALUES
('current_year', '2024', '当前高考年份'),
('max_wish_count', '96', '最大志愿数量'),
('score_range_min', '0', '分数范围最小值'),
('score_range_max', '750', '分数范围最大值');
