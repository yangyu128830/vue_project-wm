-- 创建数据库
CREATE DATABASE IF NOT EXISTS vue_project;
USE vue_project;

-- 创建用户表
CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    phone VARCHAR(20) UNIQUE NOT NULL,
    name VARCHAR(50),
    password VARCHAR(100),
    avatar VARCHAR(200),
    wechat VARCHAR(50),
    email VARCHAR(50),
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 创建会员积分表
CREATE TABLE IF NOT EXISTS member_points (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    points INT DEFAULT 0,
    level VARCHAR(20) DEFAULT 'poor',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 创建奖品表
CREATE TABLE IF NOT EXISTS prizes (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    levels VARCHAR(100) NOT NULL,
    description TEXT,
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 插入示例数据
INSERT INTO users (phone, name, password) VALUES 
('13800138001', '张三', '123456'),
('13800138002', '李四', '123456'),
('13800138003', '王五', '123456'),
('13800138004', '赵六', '123456');

INSERT INTO member_points (user_id, points, level) VALUES 
(1, 95, 'excellent'),
(2, 85, 'good'),
(3, 75, 'general'),
(4, 55, 'poor');

INSERT INTO prizes (name, levels, description) VALUES 
('豪华大礼包', '优秀', '等级优秀会员专享豪华大礼包'),
('精美小礼品', '优秀,良好', '等级优秀和良好会员专享精美小礼品'),
('积分兑换券', '优秀,良好,一般', '等级优秀、良好和一般会员专享积分兑换券'),
('参与奖', '优秀,良好,一般,较差', '所有会员均可领取参与奖');