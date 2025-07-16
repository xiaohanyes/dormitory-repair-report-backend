create database if not exists dormitory_repair_report_backend
    default character set utf8mb4
    collate utf8mb4_general_ci;

use dormitory_repair_report_backend;
-- ----------------------------------------------------------------
-- 第一部分：创建所有表结构
-- ----------------------------------------------------------------

# 1. 统一用户表
CREATE TABLE general_user
(
    `id`           BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    `account_name` VARCHAR(50)                         NOT NULL UNIQUE COMMENT '登录账号',
    `nick_name`    VARCHAR(50)                         NOT NULL COMMENT '用户昵称',
    `password`     VARCHAR(512)                        NOT NULL COMMENT '密码(加密存储)',
    `email`        VARCHAR(50)                         NOT NULL UNIQUE COMMENT '邮箱',
    `phone_number` VARCHAR(20)                         NOT NULL UNIQUE COMMENT '手机号码',
    `user_type`    TINYINT                             NOT NULL COMMENT '用户类型(1:学生, 2:维修工, 3:管理员)',
    `created_at`   TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '创建时间',
    `updated_at`   TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `is_deleted`   TINYINT   DEFAULT 0                 NOT NULL COMMENT '逻辑删除(0:未删除, 1:已删除)',
    INDEX `idx_nick_name` (`nick_name`),
    INDEX `idx_user_type` (`user_type`)
) COMMENT '统一用户表';

# 2. 维修类别表
CREATE TABLE repair_category
(
    `id`            INT PRIMARY KEY AUTO_INCREMENT COMMENT '类别ID',
    `category_name` VARCHAR(50)                         NOT NULL UNIQUE COMMENT '类别名称',
    `description`   VARCHAR(255)                        NULL COMMENT '类别描述',
    `is_active`     TINYINT   DEFAULT 1                 NOT NULL COMMENT '是否启用(0:禁用, 1:启用)',
    `created_at`    TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '创建时间',
    `updated_at`    TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `is_deleted`    TINYINT   DEFAULT 0                 NOT NULL COMMENT '逻辑删除(0:未删除, 1:已删除)'
) COMMENT '报修项目类别定义表';

# 3. 物料表
CREATE TABLE material
(
    `id`                INT PRIMARY KEY AUTO_INCREMENT COMMENT '物料ID',
    `name`              VARCHAR(100)                        NOT NULL COMMENT '物料名称',
    `model`             VARCHAR(100)                        NULL COMMENT '规格型号',
    `unit`              VARCHAR(10)                         NOT NULL COMMENT '单位(个/米/套)',
    `stock_count`       INT                                 NOT NULL DEFAULT 0 COMMENT '库存数量',
    `warning_threshold` INT                                 NOT NULL DEFAULT 10 COMMENT '库存预警值',
    `created_at`        TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '创建时间',
    `updated_at`        TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `is_deleted`        TINYINT   DEFAULT 0                 NOT NULL COMMENT '逻辑删除(0:未删除, 1:已删除)'
) COMMENT '维修物料库存表';

# 4. 学生信息表
CREATE TABLE user_student
(
    `user_id`        BIGINT PRIMARY KEY COMMENT '用户ID',
    `dormitory_name` VARCHAR(50) NOT NULL COMMENT '宿舍地址'
) COMMENT '学生扩展信息表';

# 5. 维修工信息表
CREATE TABLE user_maintenance
(
    `user_id` BIGINT PRIMARY KEY COMMENT '用户ID'
) COMMENT '维修工扩展信息表';

# 6. 维修工技能表
CREATE TABLE maintenance_skill
(
    `user_id`     BIGINT                              NOT NULL COMMENT '维修工用户ID',
    `category_id` INT                                 NOT NULL COMMENT '维修类别ID',
    `created_at`  TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '创建时间',
    `updated_at`  TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`user_id`, `category_id`)
) COMMENT '维修工与技能的多对多关联表';

# 7. 管理员信息表
CREATE TABLE user_admin
(
    `user_id` BIGINT PRIMARY KEY COMMENT '用户ID'
) COMMENT '管理员扩展信息表';

# 8. 工单表
CREATE TABLE work_order
(
    `id`             BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '工单ID',
    `work_order_id`  VARCHAR(64)                         NOT NULL UNIQUE COMMENT '工单编号(业务ID)',
    `reporter_id`    BIGINT                              NOT NULL COMMENT '报修人ID',
    `handler_id`     BIGINT                              NULL COMMENT '处理人ID',
    `category_id`    INT                                 NULL COMMENT '报修类别ID',
    `title`          VARCHAR(255)                        NOT NULL COMMENT '工单标题',
    `description`    VARCHAR(1024)                       NULL COMMENT '问题描述',
    `location`       VARCHAR(512)                        NOT NULL COMMENT '报修地址',
    `images_url`     JSON                                NULL COMMENT '图片凭证(URL数组)',
    `status`         TINYINT                             NOT NULL DEFAULT 1 COMMENT '工单状态(1:待处理, 2:处理中, 3:已完成, 4:已评价, 0:已取消)',
    `rating`         TINYINT                             NULL COMMENT '服务评分(1-5星)',
    `review_comment` VARCHAR(1024)                       NULL COMMENT '服务评价',
    `created_at`     TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '创建时间',
    `updated_at`     TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `is_deleted`     TINYINT   DEFAULT 0                 NOT NULL COMMENT '逻辑删除(0:未删除, 1:已删除)',
    INDEX `idx_status` (`status`),
    INDEX `idx_reporter_id` (`reporter_id`),
    INDEX `idx_handler_id` (`handler_id`),
    INDEX `idx_category_id` (`category_id`)
) COMMENT '维修工单信息表';

# 9. 工单日志表
CREATE TABLE work_order_log
(
    `id`             BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '日志ID',
    `work_order_id`  BIGINT                              NOT NULL COMMENT '工单ID',
    `operator_id`    BIGINT                              NOT NULL COMMENT '操作人ID',
    `operation_type` VARCHAR(50)                         NOT NULL COMMENT '操作类型',
    `content`        TEXT                                NULL COMMENT '操作内容或备注',
    `created_at`     TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '操作时间'
) COMMENT '工单操作流水记录表';

# 10. 工单物料表
CREATE TABLE work_order_material
(
    `id`            BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    `work_order_id` BIGINT                              NOT NULL COMMENT '工单ID',
    `material_id`   INT                                 NOT NULL COMMENT '物料ID',
    `quantity_used` INT                                 NOT NULL COMMENT '使用数量',
    `recorded_by`   BIGINT                              NOT NULL COMMENT '记录人ID',
    `created_at`    TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '记录时间'
) COMMENT '工单物料消耗记录表';

# 11. 通知表
CREATE TABLE notification
(
    `id`           BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '通知ID',
    `recipient_id` BIGINT                              NOT NULL COMMENT '接收人ID',
    `title`        VARCHAR(255)                        NOT NULL COMMENT '通知标题',
    `content`      TEXT                                NOT NULL COMMENT '通知内容',
    `related_type` VARCHAR(50)                         NULL COMMENT '关联业务类型',
    `related_id`   BIGINT                              NULL COMMENT '关联业务ID',
    `is_read`      TINYINT   DEFAULT 0                 NOT NULL COMMENT '是否已读(0:未读, 1:已读)',
    `created_at`   TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '创建时间',
    INDEX `idx_recipient_read_status` (`recipient_id`, `is_read`)
) COMMENT '系统消息通知表';


-- -- ----------------------------------------------------------------
-- -- 第二部分：集中添加外键约束
-- -- ----------------------------------------------------------------

-- 为 `学生信息表` 添加外键
ALTER TABLE user_student
    ADD CONSTRAINT `fk_student_profile_user` FOREIGN KEY (`user_id`) REFERENCES general_user (`id`);

-- 为 `维修工信息表` 添加外键
ALTER TABLE user_maintenance
    ADD CONSTRAINT `fk_maintenance_profile_user` FOREIGN KEY (`user_id`) REFERENCES general_user (`id`);

-- 为 `管理员信息表` 添加外键
ALTER TABLE user_admin
    ADD CONSTRAINT `fk_admin_profile_user` FOREIGN KEY (`user_id`) REFERENCES general_user (`id`);

-- 为 `维修工技能表` 添加外键
ALTER TABLE maintenance_skill
    ADD CONSTRAINT `fk_skill_maintenance` FOREIGN KEY (`user_id`) REFERENCES user_maintenance (`user_id`);
ALTER TABLE maintenance_skill
    ADD CONSTRAINT `fk_skill_category` FOREIGN KEY (`category_id`) REFERENCES repair_category (`id`);

-- 为 `工单表` 添加外键
ALTER TABLE work_order
    ADD CONSTRAINT `fk_work_order_reporter` FOREIGN KEY (`reporter_id`) REFERENCES general_user (`id`);
ALTER TABLE work_order
    ADD CONSTRAINT `fk_work_order_handler` FOREIGN KEY (`handler_id`) REFERENCES general_user (`id`);
ALTER TABLE work_order
    ADD CONSTRAINT `fk_work_order_category` FOREIGN KEY (`category_id`) REFERENCES repair_category (`id`);

-- 为 `工单日志表` 添加外键
ALTER TABLE work_order_log
    ADD CONSTRAINT `fk_log_work_order` FOREIGN KEY (`work_order_id`) REFERENCES work_order (`id`);
ALTER TABLE work_order_log
    ADD CONSTRAINT `fk_log_operator` FOREIGN KEY (`operator_id`) REFERENCES general_user (`id`);

-- 为 `工单物料表` 添加外键
ALTER TABLE work_order_material
    ADD CONSTRAINT `fk_material_usage_work_order` FOREIGN KEY (`work_order_id`) REFERENCES `work_order` (`id`);
ALTER TABLE work_order_material
    ADD CONSTRAINT `fk_material_usage_material` FOREIGN KEY (`material_id`) REFERENCES material (`id`);
ALTER TABLE work_order_material
    ADD CONSTRAINT `fk_material_usage_recorder` FOREIGN KEY (`recorded_by`) REFERENCES general_user (`id`);

-- 为 `通知表` 添加外键
ALTER TABLE notification
    ADD CONSTRAINT `fk_notification_recipient` FOREIGN KEY (`recipient_id`) REFERENCES general_user (`id`);
