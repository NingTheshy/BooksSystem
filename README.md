# BooksSystem - 电子书城系统

JavaEE / Spring Boot 项目

一个基于 Spring Boot + Thymeleaf + MyBatis-Plus 的电子书城系统。

## 项目简介

本系统旨在为用户提供一个便捷的在线购书平台，实现图书浏览、选购、下单等核心功能。系统采用 B/S 架构，为用户提供友好的 Web 界面。

## 技术栈

| 层次       | 技术选型                                   |
| :--------- | :----------------------------------------- |
| 前端视图层 | Thymeleaf + HTML5/CSS3/JavaScript + jQuery |
| 后端框架   | Spring Boot 3.x + Spring MVC               |
| 持久层     | MyBatis-Plus                               |
| 数据库     | MySQL 8.0                                  |
| 项目管理   | Maven                                      |

## 系统功能

### 普通用户功能

1. **用户注册**：提供新用户注册功能，注册时需验证用户名唯一性（使用 Ajax 即时验证）
2. **用户登录**：已注册用户通过用户名和密码登录，登录成功后使用 Session 进行会话跟踪
3. **图书浏览**：以分页方式展示所有上架图书信息
4. **选购图书**：用户可将图书加入购物车，支持修改数量、删除商品
5. **购物车管理**：购物车页面汇总用户选购的图书总价
6. **查看订单**：用户提交购物车后生成订单，并可查看自己的历史订单列表

### 管理员功能

1. **用户管理**：查看、添加、编辑、删除用户
2. **图书管理**：查看、添加、编辑、删除图书
3. **订单管理**：查看订单
4. **角色管理**：查看、添加、编辑、删除角色

## 项目结构

```
zhangRuiBooksSystem/
├── .mvn/                    # Maven Wrapper
├── md/                      # 项目文档
├── sql/                     # 数据库脚本
│   ├── schema.sql           # 数据库建表脚本
│   └── data.sql             # 数据初始化脚本
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/zhangruibookssystem/
│   │   │       ├── config/          # 配置类
│   │   │       ├── controller/      # 控制器
│   │   │       ├── entity/          # 实体类
│   │   │       ├── mapper/          # 数据访问层
│   │   │       ├── security/        # 安全相关
│   │   │       └── service/         # 业务逻辑层
│   │   └── resources/
│   │       ├── static/              # 静态资源
│   │       ├── templates/           # 页面模板
│   │       └── application.yml      # 配置文件
│   └── test/
├── pom.xml                  # Maven 配置文件
└── README.md
```

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 数据库配置

1. 创建数据库并执行 `sql/schema.sql` 建表脚本
2. 执行 `sql/data.sql` 初始化数据
3. 修改 `src/main/resources/application.yml` 中的数据库连接信息

### 运行项目

```bash
# 编译项目
mvn clean install

# 运行项目
mvn spring-boot:run
```

访问：http://localhost:8080

### 测试账号

- **管理员账号**：admin / 123456
- **普通用户账号**：zhangsan / 123456

## 数据库设计

系统包含以下数据表：

| 表名 | 说明 |
| :--- | :--- |
| USERINFO | 用户表 |
| BOOKS | 图书表 |
| ORDERS | 订单表 |
| ITEMS | 订单明细表 |
| ROLES | 角色表 |
| PERMISSIONS | 权限表 |
| ROLE_PERMS | 角色-权限关联表 |
| USER_ROLES | 用户-角色关联表 |

## 许可证

MIT License
