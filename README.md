# 宿舍维修报修平台后端系统

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.3-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## 项目简介

基于Spring Boot 3 + MyBatis-Plus + Knife4j构建的宿舍维修报修平台后端服务，支持学生、维修工、管理员三种角色的工单流转管理。系统集成了AI智能分配、实时通知、物料管理等功能，为高校宿舍维修管理提供完整的数字化解决方案。

## 🚀 核心特性

- **多角色权限管理**：支持学生、维修工、管理员三种用户类型
- **智能工单分配**：集成智谱AI，自动推荐最适合的维修工
- **完整工单流转**：从创建到完成的全生命周期管理
- **实时通知系统**：工单状态变更及时通知相关用户
- **物料库存管理**：支持物料使用记录和库存预警
- **技能管理系统**：维修工技能标签化管理
- **数据统计分析**：丰富的报表和统计功能

## 🛠 技术栈

### 后端框架
- **Spring Boot**: 3.5.3 - 主框架
- **Spring Session**: 会话管理
- **Spring Validation**: 参数校验

### 数据层
- **MySQL**: 8.0+ - 主数据库
- **MyBatis-Plus**: 3.5.5 - ORM框架
- **HikariCP**: 数据库连接池

### 文档与工具
- **Knife4j**: 4.4.0 - API文档生成
- **Lombok**: 代码简化
- **Hutool**: 工具类库
- **Jackson**: JSON处理

### AI集成
- **智谱AI**: glm-z1-airx - 智能工单分配

### 开发工具
- **Maven**: 3.6+ - 项目构建
- **JDK**: 17+ - 运行环境

## 📋 功能模块

### 🔐 用户管理
- **多角色注册/登录/注销**：支持学生、维修工、管理员三种用户类型
- **用户信息管理**：个人信息修改、密码更新
- **权限控制**：~~基于角色的细粒度权限管理~~
- **Session认证**：安全的会话管理机制

### 📝 工单管理
- **智能创建**：学生可创建维修工单，支持图片上传
- **AI智能分配**：基于维修工技能和工作负载自动推荐
- **状态流转**：待处理 → 处理中 → 已完成 → 已评价
- **操作日志**：完整记录工单处理过程
- **评价系统**：5星评价机制，提升服务质量
- **游标分页**：高性能的分页查询

### 🔧 维修类别管理
- **类别管理**：维修类别的增删改查
- **状态控制**：类别启用/禁用状态管理
- **技能关联**：与维修工技能系统联动

### 📦 物料管理
- **库存管理**：实时库存数量跟踪
- **预警机制**：库存不足自动预警
- **使用记录**：详细的物料消耗记录
- **成本统计**：维修成本分析

### 🔔 通知系统
- **实时通知**：工单状态变更即时推送
- **消息分类**：工单、系统、库存等多类型通知
- **已读状态**：消息已读/未读状态管理
- **批量操作**：支持批量标记已读

### 🎯 技能管理系统
- **技能分配**：管理员为维修工分配专业技能
- **技能查询**：支持多维度技能信息查询
- **智能匹配**：基于技能进行工单智能分配

## 🏗 系统架构

### 整体架构
```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   前端应用      │    │   移动端应用    │    │   管理后台      │
│   (Vue.js)      │    │   (小程序)      │    │   (React)       │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         └───────────────────────┼───────────────────────┘
                                 │
                    ┌─────────────────┐
                    │   API Gateway   │
                    │   (Nginx)       │
                    └─────────────────┘
                                 │
                    ┌─────────────────┐
                    │  Spring Boot    │
                    │  应用服务器     │
                    └─────────────────┘
                                 │
         ┌───────────────────────┼───────────────────────┐
         │                       │                       │
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   MySQL 数据库  │    │   Redis 缓存    │    │   智谱AI服务    │
│   (主数据存储)  │    │   (会话/缓存)   │    │   (智能分配)    │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

### 数据库设计

#### 核心数据表 (11张)
| 表名 | 说明 | 主要字段 |
|------|------|----------|
| `general_user` | 统一用户表 | id, account_name, nick_name, user_type |
| `user_student` | 学生扩展信息表 | user_id, dormitory_name |
| `user_maintenance` | 维修工扩展信息表 | user_id |
| `user_admin` | 管理员扩展信息表 | user_id |
| `repair_category` | 维修类别表 | id, category_name, is_active |
| `material` | 物料表 | id, name, stock_count, warning_threshold |
| `work_order` | 工单表 | id, work_order_id, reporter_id, handler_id, status |
| `work_order_log` | 工单日志表 | id, work_order_id, operator_id, operation_type |
| `work_order_material` | 工单物料表 | id, work_order_id, material_id, quantity_used |
| `maintenance_skill` | 维修工技能表 | user_id, category_id |
| `notification` | 通知表 | id, recipient_id, title, content, is_read |

#### 数据库特性
- **外键约束**：确保数据完整性
- **索引优化**：为常用查询字段建立索引
- **逻辑删除**：支持软删除，保留历史数据
- **时间戳**：自动维护创建和更新时间

## 🚀 快速开始

### 环境要求
| 组件 | 版本要求 | 说明 |
|------|----------|------|
| JDK | 17+ | 推荐使用 OpenJDK 17 |
| MySQL | 8.0+ | 支持JSON字段类型 |
| Maven | 3.6+ | 项目构建工具 |
| Redis | 6.0+ | 可选，用于缓存优化 |

### 安装步骤

#### 1. 克隆项目
```bash
git clone <repository-url>
cd Dormitory-repair-report-backend
```

#### 2. 数据库初始化
```bash
# 1. 创建数据库和表结构
mysql -u root -p < sql/creat_table.sql

# 2. 导入测试数据（可选）
mysql -u root -p < sql/init_data.sql
```

#### 3. 配置应用
修改 `src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dormitory_repair_report_backend?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: your_username
    password: your_password

# AI配置（可选）
ai:
  zhipu:
    api-key: your_zhipu_api_key  # 智谱AI API密钥
```

#### 4. 编译和启动
```bash
# 编译项目
mvn clean compile

# 启动应用
mvn spring-boot:run

# 或者打包后运行
mvn clean package
java -jar target/dormitory-repair-report-backend-1.0.0.jar
```

#### 5. 验证安装
- **API文档**：http://localhost:8181/api/doc.html
- **健康检查**：http://localhost:8181/api/health/check
- **应用端口**：8181（可在application.yml中修改）

### 默认账户
| 角色 | 账号 | 密码 | 说明 |
|------|------|------|------|
| 管理员 | admin001 | xiaoh12345678 | 系统管理员 |
| 学生 | student001 | xiaoh12345678 | 测试学生账户 |
| 维修工 | maintenance001 | xiaoh12345678 | 测试维修工账户 |

## 📡 API接口说明

### 🔐 用户认证接口
| 接口 | 方法 | 说明 | 权限 |
|------|------|------|------|
| `/api/user/register` | POST | 用户注册 | 管理员 |
| `/api/user/login` | POST | 用户登录 | 公开 |
| `/api/user/logout` | POST | 用户注销 | 登录用户 |
| `/api/user/get/login` | POST | 获取当前登录用户 | 登录用户 |
| `/api/user/update` | POST | 更新用户信息 | 本人或管理员 |
| `/api/user/update-password` | POST | 修改密码 | 本人 |

### 📝 工单管理接口
| 接口 | 方法 | 说明 | 权限 |
|------|------|------|------|
| `/api/workorder/add` | POST | 创建工单 | 学生、管理员 |
| `/api/workorder/list/page` | POST | 分页查询工单 | 全部用户 |
| `/api/workorder/get` | POST | 获取工单详情 | 全部用户 |
| `/api/workorder/assign` | POST | 分配工单 | 管理员 |
| `/api/workorder/update-status` | POST | 更新工单状态 | 维修工、管理员 |
| `/api/workorder/review` | POST | 评价工单 | 学生、管理员 |
| `/api/workorder/delete` | POST | 删除工单 | 本人或管理员 |
| `/api/workorder/ai-recommend` | POST | AI推荐维修工 | 管理员 |

### 🔧 维修类别接口
| 接口 | 方法 | 说明 | 权限 |
|------|------|------|------|
| `/api/category/add` | POST | 创建维修类别 | 管理员 |
| `/api/category/update` | POST | 更新维修类别 | 管理员 |
| `/api/category/delete` | POST | 删除维修类别 | 管理员 |
| `/api/category/get` | POST | 获取类别详情 | 全部用户 |
| `/api/category/list/page` | POST | 分页查询维修类别 | 全部用户 |
| `/api/category/list/active` | POST | 获取启用的维修类别 | 全部用户 |

### 📦 物料管理接口
| 接口 | 方法 | 说明 | 权限 |
|------|------|------|------|
| `/api/material/add` | POST | 创建物料 | 管理员 |
| `/api/material/update` | POST | 更新物料 | 管理员 |
| `/api/material/delete` | POST | 删除物料 | 管理员 |
| `/api/material/get` | POST | 获取物料详情 | 全部用户 |
| `/api/material/list/page` | POST | 分页查询物料 | 全部用户 |
| `/api/material/list/warning` | POST | 获取库存预警物料 | 管理员 |

### 🎯 技能管理接口
| 接口 | 方法 | 说明 | 权限 |
|------|------|------|------|
| `/api/skill/add` | POST | 添加维修工技能 | 管理员 |
| `/api/skill/remove` | POST | 移除维修工技能 | 管理员 |
| `/api/skill/list` | POST | 查询技能列表 | 管理员 |
| `/api/skill/user/{userId}` | GET | 获取用户技能汇总 | 本人或管理员 |
| `/api/skill/all-maintenance-workers` | POST | 获取所有维修工技能 | 管理员 |

### 🔔 通知管理接口
| 接口 | 方法 | 说明 | 权限 |
|------|------|------|------|
| `/api/notification/list/page` | POST | 分页获取通知 | 登录用户 |
| `/api/notification/read` | POST | 标记通知已读 | 登录用户 |
| `/api/notification/read/all` | POST | 标记所有通知已读 | 登录用户 |
| `/api/notification/unread/count` | POST | 获取未读通知数量 | 登录用户 |

### 🏥 系统监控接口
| 接口 | 方法 | 说明 | 权限 |
|------|------|------|------|
| `/api/health/check` | GET | 健康检查 | 公开 |

## 💡 核心特性

### 1. 🤖 智能工单分配
- **AI推荐算法**：集成智谱AI，基于维修工技能匹配和工作负载智能推荐
- **多模式支持**：支持手动分配和自动分配两种模式
- **实时状态更新**：动态跟踪维修工状态和可用性
- **负载均衡**：避免工单分配不均的问题

### 2. ⚡ 高性能分页
所有分页查询接口均采用游标分页（Seek Method），解决深度分页性能问题：
```sql
SELECT * FROM table WHERE id > #{lastId} ORDER BY id ASC LIMIT #{pageSize}
```
- **大数据支持**：支持百万级数据的快速查询
- **内存优化**：避免传统分页的性能问题
- **一致性保证**：确保分页结果的一致性

### 3. 📋 统一响应格式
```json
{
  "code": 0,        // 状态码：0-成功，其他-失败
  "data": {},       // 响应数据
  "message": "操作成功"  // 响应消息
}
```

### 4. 🔒 安全权限控制
- **多层权限验证**：基于用户类型和操作的细粒度权限控制
- **自动拦截**：登录拦截器自动验证用户身份
- **角色隔离**：不同角色拥有严格隔离的操作权限
- **Session安全**：安全的会话管理和超时控制

### 5. 🛡 异常处理机制
- **全局异常处理**：统一的异常处理和错误响应
- **详细错误信息**：完整的错误码和错误描述
- **日志记录**：完整的异常日志记录和追踪
- **优雅降级**：系统异常时的优雅处理

## 👥 用户角色说明

### 🎓 学生 (userType = 1)
| 功能 | 说明 |
|------|------|
| **工单管理** | 创建维修工单，上传问题图片 |
| **进度跟踪** | 查看自己工单的处理进度 |
| **服务评价** | 对已完成工单进行星级评价 |
| **通知接收** | 接收工单状态变更通知 |
| **个人信息** | 管理个人信息和宿舍地址 |

### 🔧 维修工 (userType = 2)
| 功能 | 说明 |
|------|------|
| **工单处理** | 查看和处理分配给自己的工单 |
| **状态更新** | 实时更新工单处理状态 |
| **物料记录** | 记录维修过程中的物料使用 |
| **技能管理** | 查看自己的技能标签 |
| **工作统计** | 查看个人工作量和评价统计 |

### 👨‍💼 管理员 (userType = 3)
| 功能 | 说明 |
|------|------|
| **用户管理** | 管理学生、维修工账户 |
| **工单分配** | 手动或AI智能分配工单 |
| **类别管理** | 管理维修类别和启用状态 |
| **物料管理** | 管理物料库存和预警设置 |
| **技能管理** | 为维修工分配专业技能 |
| **数据统计** | 查看系统运营数据和报表 |

## 🛠 开发说明

### 项目结构
```
src/main/java/com/xiaoh/dormitoryrepairreportbackend/
├── common/                    # 🔧 通用组件
│   ├── BaseResponse.java      # 统一响应格式
│   ├── ErrorCode.java         # 错误码定义
│   └── UserHolder.java        # 用户上下文
├── config/                    # ⚙️ 配置类
│   ├── WebConfig.java         # Web配置
│   ├── MyBatisPlusConfig.java # MyBatis-Plus配置
│   └── Knife4jConfig.java     # API文档配置
├── constant/                  # 📋 常量定义
│   └── UserConstant.java      # 用户相关常量
├── controller/                # 🎮 控制器层
│   ├── GeneralUserController.java      # 用户管理
│   ├── WorkOrderController.java        # 工单管理
│   ├── RepairCategoryController.java   # 维修类别
│   ├── MaterialController.java         # 物料管理
│   ├── MaintenanceSkillController.java # 技能管理
│   └── NotificationController.java     # 通知管理
├── exception/                 # 🚨 异常处理
│   ├── BusinessException.java # 业务异常
│   └── GlobalExceptionHandler.java # 全局异常处理器
├── interceptor/               # 🛡️ 拦截器
│   ├── LoginInterceptor.java  # 登录拦截器
│   └── RequireRoleInterceptor.java # 权限拦截器
├── mapper/                    # 💾 数据访问层
├── model/                     # 📊 数据模型
│   ├── dto/                   # 数据传输对象
│   │   ├── user/              # 用户相关DTO
│   │   ├── workorder/         # 工单相关DTO
│   │   ├── category/          # 类别相关DTO
│   │   ├── material/          # 物料相关DTO
│   │   ├── skill/             # 技能相关DTO
│   │   └── notification/      # 通知相关DTO
│   └── entity/                # 实体类
└── service/                   # 🏢 业务逻辑层
    ├── impl/                  # 业务逻辑实现
    └── ...Service.java        # 服务接口
```

### 开发规范
- **接口设计**：所有API接口使用POST请求（除健康检查外）
- **参数校验**：使用Jakarta Validation进行参数校验
- **权限控制**：使用@RequireRole注解进行权限控制
- **异常处理**：统一使用BusinessException处理业务异常
- **代码风格**：遵循阿里巴巴Java开发手册
- **文档注解**：完整的Swagger API文档注解

## ⚠️ 已知问题与待改进

### 🐛 已知Bug
| 问题 | 影响 | 优先级 | 状态 |
|------|------|--------|------|
| maintenance_skill表缺少id字段 | 影响游标分页功能 | 中 | 已修复 |
| 图片上传功能未实现 | 工单无法上传图片凭证 | 高 | 待修复 |
| AI推荐接口偶尔超时 | 影响智能分配体验 | 中 | 待修复 |
| 批量操作缺少事务控制 | 数据一致性风险 | 中 | 待修复 |

### 🔄 待改进功能
| 功能 | 说明 | 优先级 | 预期版本 |
|------|------|--------|----------|
| **Redis缓存** | 添加Redis缓存提升性能 | 高 | v1.1.0 |
| **文件上传** | 实现图片上传和存储功能 | 高 | v1.1.0 |
| **消息推送** | WebSocket实时消息推送 | 中 | v1.2.0 |
| **数据统计** | 丰富的统计报表功能 | 中 | v1.2.0 |
| **移动端适配** | 响应式设计和移动端优化 | 中 | v1.3.0 |
| **多租户支持** | 支持多学校部署 | 低 | v2.0.0 |

### 🏗 技术债务
- **代码重构**：部分Controller方法过长，需要拆分
- **单元测试**：测试覆盖率不足，需要补充测试用例
- **性能优化**：数据库查询需要进一步优化
- **安全加固**：需要添加更多安全防护措施
- **监控告警**：缺少完整的监控和告警机制

### 🔧 配置注意事项
1. **数据库配置**：需要根据实际环境修改连接信息
2. **初始化脚本**：首次启动前必须执行数据库初始化脚本
3. **AI配置**：智谱AI功能需要配置有效的API密钥
4. **Session配置**：生产环境建议使用Redis存储Session
5. **文件路径**：图片上传功能需要配置文件存储路径
6. **日志配置**：生产环境需要配置合适的日志级别

### 📈 性能建议
- **数据库索引**：为常用查询字段添加索引
- **连接池**：合理配置数据库连接池大小
- **缓存策略**：对热点数据进行缓存
- **异步处理**：耗时操作使用异步处理
- **分页优化**：大数据量查询使用游标分页

## 📞 联系方式

- **项目维护者**：xiaoh
- **邮箱**：xiaoh@example.com
- **技术支持**：提交Issue到项目仓库
- **文档更新**：2025-07-16

**注意**：以上均为AI编写，请自己辨别