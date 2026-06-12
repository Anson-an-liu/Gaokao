# 高考志愿填报系统

一个基于Spring Boot和MySQL的高考志愿填报系统，帮助考生科学规划志愿方案。

## 功能特性

- **用户管理**：用户注册、登录、个人信息管理
- **院校查询**：查询全国各大院校信息，支持搜索和筛选
- **专业查询**：浏览各类专业信息，了解专业详情
- **志愿填报**：创建志愿表，添加和管理志愿
- **录取预测**：基于历年数据，智能分析录取概率
- **智能推荐**：根据分数推荐合适的院校和专业

## 技术栈

### 后端
- Spring Boot 3.4.4
- MyBatis-Plus
- MySQL 8.0 / MariaDB
- Spring Security
- JWT认证

### 前端
- HTML5 + CSS3 + JavaScript
- Bootstrap 5
- jQuery
- ECharts（可选）

## 项目结构

```
gaokao/
├── src/main/java/com/example/gaokao/
│   ├── config/          # 配置类
│   ├── controller/      # 控制器层
│   ├── entity/          # 实体类
│   ├── mapper/          # Mapper接口
│   ├── service/         # 服务层
│   ├── dto/             # 数据传输对象
│   └── utils/           # 工具类
├── src/main/resources/
│   ├── static/          # 前端静态资源
│   ├── sql/             # 数据库脚本
│   └── application.properties
└── pom.xml
```

## 快速开始

### 1. 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+ 或 MariaDB 10.5+

### 2. 数据库配置

1. 安装并启动MySQL/MariaDB
2. 创建数据库：
```sql
CREATE DATABASE gaokao DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```
3. 执行建表脚本：
```bash
mysql -u root -p gaokao < src/main/resources/sql/schema.sql
```
4. 导入初始数据：
```bash
mysql -u root -p gaokao < src/main/resources/sql/data.sql
```

### 3. 修改配置

编辑 `src/main/resources/application.properties`，修改数据库连接信息：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gaokao?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=your_password
```

### 4. 启动项目

```bash
mvn spring-boot:run
```

或者使用Maven Wrapper：
```bash
./mvnw spring-boot:run
```

### 5. 访问系统

- 首页：http://localhost:8080/pages/index.html
- 登录：http://localhost:8080/pages/login.html
- 注册：http://localhost:8080/pages/register.html

## API接口

### 认证接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册

### 用户接口
- `GET /api/user/profile` - 获取用户信息
- `PUT /api/user/profile` - 更新用户信息
- `PUT /api/user/score` - 更新高考成绩

### 院校接口
- `GET /api/universities` - 获取院校列表
- `GET /api/universities/{id}` - 获取院校详情
- `GET /api/universities/search` - 搜索院校

### 专业接口
- `GET /api/majors` - 获取专业列表
- `GET /api/majors/{id}` - 获取专业详情
- `GET /api/majors/search` - 搜索专业

### 志愿表接口
- `GET /api/wishlists` - 获取志愿表列表
- `POST /api/wishlists` - 创建志愿表
- `GET /api/wishlists/{id}` - 获取志愿表详情
- `PUT /api/wishlists/{id}` - 更新志愿表
- `DELETE /api/wishlists/{id}` - 删除志愿表
- `POST /api/wishlists/{id}/items` - 添加志愿
- `DELETE /api/wishlists/{id}/items/{itemId}` - 删除志愿

### 预测接口
- `POST /api/prediction/analyze` - 录取概率分析
- `GET /api/prediction/history` - 获取预测历史
- `GET /api/prediction/recommendations` - 获取推荐院校

## 数据库设计

### 核心表

1. **users** - 用户表
2. **universities** - 院校表
3. **majors** - 专业表
4. **university_majors** - 院校专业关联表
5. **wish_lists** - 志愿表
6. **wish_list_items** - 志愿详情表
7. **prediction_records** - 录取预测记录表
8. **system_config** - 系统配置表

## 开发说明

### 后端开发

1. 实体类位于 `entity` 包
2. Mapper接口位于 `mapper` 包
3. 服务层位于 `service` 包
4. 控制器位于 `controller` 包

### 前端开发

1. HTML页面位于 `src/main/resources/static/pages/`
2. CSS样式位于 `src/main/resources/static/css/`
3. JavaScript文件位于 `src/main/resources/static/js/`

## 注意事项

1. 首次使用需要创建数据库并导入数据
2. 默认管理员账户需要手动创建
3. 生产环境请修改JWT密钥
4. 建议使用HTTPS保护用户数据

## 许可证

本项目仅供学习和研究使用。
