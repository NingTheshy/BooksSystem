# BooksSystem - 电子书城系统

一个基于 Spring Boot + Thymeleaf + MyBatis-Plus 的电子书城系统，实现图书浏览、购物车、下单等核心功能，并提供后台管理界面。

## 技术栈

| 层次       | 技术选型                                      |
| :--------- | :-------------------------------------------- |
| 后端框架   | Spring Boot 3.5 + Spring MVC + Spring Security |
| 前端视图层 | Thymeleaf + HTML5 / CSS3 / JavaScript         |
| 持久层     | MyBatis-Plus 3.5                              |
| 数据库     | MySQL 8.0                                     |
| 项目管理   | Maven                                         |

## 系统功能

### 普通用户

| 功能     | 说明                                                         |
| :------- | :----------------------------------------------------------- |
| 用户注册 | 用户名唯一性实时校验（Ajax），密码 BCrypt 加密存储           |
| 用户登录 | 基于 Spring Security 表单登录，Session 会话管理              |
| 图书浏览 | 分页展示图书列表（每页 8 本），含封面、价格、库存信息        |
| 购物车   | 添加/修改数量/删除商品，Session 级存储，实时计算总价         |
| 订单     | 一键提交购物车生成订单，自动扣减库存，查看历史订单           |

### 管理员

| 功能     | 说明                                                         |
| :------- | :----------------------------------------------------------- |
| 仪表盘   | 用户/图书/订单/角色统计卡片，数据趋势图                      |
| 用户管理 | 查看、新增、编辑、删除用户，分页 + 关键字搜索                |
| 图书管理 | 查看、新增、编辑、删除图书，封面支持本地上传和网络 URL       |
| 订单管理 | 查看全部订单及明细                                           |
| 角色管理 | 查看、新增、编辑、删除角色，支持权限分配                     |

## 项目结构

```
zhangRuiBooksSystem/
├── sql/                                 # 数据库脚本
│   ├── schema.sql                       #   建表 DDL
│   └── data.sql                         #   初始数据
├── src/main/
│   ├── java/com/zhangruibookssystem/
│   │   ├── config/                      # 配置类
│   │   │   ├── SecurityConfig.java      #   Spring Security 安全策略
│   │   │   ├── WebMvcConfig.java        #   静态资源映射
│   │   │   └── MybatisPlusConfig.java   #   分页插件
│   │   ├── controller/                  # 控制器
│   │   │   ├── UserController.java      #   登录 / 注册
│   │   │   ├── BookController.java      #   图书列表
│   │   │   ├── CartController.java      #   购物车操作
│   │   │   ├── OrderController.java     #   订单查看
│   │   │   └── AdminController.java     #   后台管理
│   │   ├── entity/                      # 实体类
│   │   ├── mapper/                      # MyBatis-Plus Mapper
│   │   ├── service/                     # 业务逻辑层
│   │   └── security/                    # 认证处理器
│   └── resources/
│       ├── application.yml              # 应用配置
│       ├── static/css/                  # 样式文件
│       ├── static/img/                  # 图书封面图片
│       └── templates/                   # Thymeleaf 页面
│           ├── login.html / register.html
│           ├── book_list.html / cart.html / orderList.html
│           └── admin/                   # 后台管理页面
├── pom.xml
└── README.md
```

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 数据库配置

```bash
# 1. 创建数据库
mysql -u root -p -e "CREATE DATABASE ebook_mall DEFAULT CHARACTER SET utf8mb4;"

# 2. 导入表结构和初始数据
mysql -u root -p ebook_mall < sql/schema.sql
mysql -u root -p ebook_mall < sql/data.sql
```

### 修改配置

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/ebook_mall?useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: root
```

### 运行

```bash
mvn spring-boot:run
```

访问 http://localhost:8080

### 测试账号

| 角色     | 用户名  | 密码   |
| :------- | :------ | :----- |
| 管理员   | admin   | 123456 |
| 普通用户 | zhangsan| 123456 |

## 主要接口

### 用户模块

| 方法 | 路径                  | 说明               |
| :--- | :-------------------- | :----------------- |
| GET  | `/user/login`         | 登录页面           |
| GET  | `/user/register`      | 注册页面           |
| POST | `/user/register`      | 提交注册           |
| GET  | `/user/checkUsername` | Ajax 用户名校验    |

### 图书 / 购物车 / 订单

| 方法 | 路径                | 说明               |
| :--- | :------------------ | :----------------- |
| GET  | `/book/list`        | 图书列表（分页）   |
| GET  | `/cart/add`         | 添加到购物车       |
| GET  | `/cart/view`        | 查看购物车         |
| POST | `/cart/update`      | 更新商品数量       |
| GET  | `/cart/delete`      | 删除购物车商品     |
| POST | `/cart/submit`      | 提交订单           |
| GET  | `/order/list`       | 我的订单           |

### 后台管理（需 ADMIN 角色）

| 方法 | 路径                        | 说明               |
| :--- | :-------------------------- | :----------------- |
| GET  | `/admin/index`              | 仪表盘             |
| GET  | `/admin/user/list`          | 用户列表           |
| POST | `/admin/user/add`           | 新增用户           |
| POST | `/admin/user/edit`          | 编辑用户           |
| GET  | `/admin/user/delete/{id}`   | 删除用户           |
| GET  | `/admin/book/list`          | 图书列表           |
| POST | `/admin/book/add`           | 新增图书           |
| POST | `/admin/book/edit`          | 编辑图书           |
| GET  | `/admin/book/delete/{id}`   | 删除图书           |
| GET  | `/admin/order/list`         | 订单列表           |
| GET  | `/admin/role/list`          | 角色列表           |
| POST | `/admin/role/add`           | 新增角色           |
| POST | `/admin/role/edit`          | 编辑角色（含权限） |
| GET  | `/admin/role/delete/{id}`   | 删除角色           |

## 数据库设计

```
USERINFO (用户表)
  PK: USERNAME
  PASSWORD, EMAIL

BOOKS (图书表)
  PK: BID (自增)
  BOOKNAME, B_PRICE, IMAGE, STOCK

ORDERS (订单表)
  PK: OID (自增)
  FK: USERNAME → USERINFO

ITEMS (订单明细表)
  PK: IID (自增)
  FK: OID → ORDERS, BID → BOOKS
  CREATEDATE, COUNT, PRICE, TOTAL_PRICE

ROLES (角色表)
  PK: ROLE_ID (自增)
  ROLE_NAME (UNIQUE), ROLE_DESC

PERMISSIONS (权限表)
  PK: PERM_ID (自增)
  PERM_CODE (UNIQUE), PERM_NAME, MODULE

ROLE_PERMS (角色-权限关联)
  FK: ROLE_ID → ROLES, PERM_ID → PERMISSIONS

USER_ROLES (用户-角色关联)
  FK: USERNAME → USERINFO, ROLE_ID → ROLES
```

## 安全机制

- **认证**：Spring Security 表单登录，BCrypt 密码加密
- **授权**：基于角色的访问控制（RBAC），管理员和普通用户权限分离
- **会话**：HttpSession 管理，登出时销毁 Session 并清除 Cookie
- **图片上传**：支持本地文件上传（UUID 重命名，2MB 限制）和网络 URL 两种方式

## 许可证

MIT License
