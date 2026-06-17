-- TMS 数据库建表脚本
-- @author tjb

CREATE DATABASE IF NOT EXISTS tms DEFAULT CHARSET utf8mb4;
USE tms;

-- 用户表
CREATE TABLE IF NOT EXISTS base_user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(200) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    create_by VARCHAR(50),
    update_by VARCHAR(50)
);

-- 角色表
CREATE TABLE IF NOT EXISTS base_role (
    id INT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(50) NOT NULL,
    role_code VARCHAR(50) NOT NULL UNIQUE,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 用户角色关联表
CREATE TABLE IF NOT EXISTS base_user_role (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    role_id INT NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 司机表
CREATE TABLE IF NOT EXISTS base_driver (
    id INT PRIMARY KEY AUTO_INCREMENT,
    driver_name VARCHAR(50) NOT NULL,
    phone VARCHAR(20),
    license_no VARCHAR(50),
    vehicle_no VARCHAR(20),
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    create_by VARCHAR(50),
    update_by VARCHAR(50)
);

-- 订单表
CREATE TABLE IF NOT EXISTS base_order (
    id INT PRIMARY KEY AUTO_INCREMENT,
    order_no VARCHAR(50) NOT NULL UNIQUE,
    sender_name VARCHAR(50),
    sender_phone VARCHAR(20),
    sender_address VARCHAR(200),
    receiver_name VARCHAR(50),
    receiver_phone VARCHAR(20),
    receiver_address VARCHAR(200),
    goods_name VARCHAR(100),
    weight DECIMAL(10,2),
    volume DECIMAL(10,2),
    status TINYINT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    create_by VARCHAR(50),
    update_by VARCHAR(50)
);

-- 订单明细表
CREATE TABLE IF NOT EXISTS base_order_item (
    id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    goods_name VARCHAR(100),
    quantity INT,
    weight DECIMAL(10,2),
    volume DECIMAL(10,2),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 物流记录表
CREATE TABLE IF NOT EXISTS base_logistics_record (
    id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    driver_id INT,
    action VARCHAR(20),
    remark VARCHAR(500),
    location VARCHAR(200),
    status TINYINT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    create_by VARCHAR(50),
    update_by VARCHAR(50)
);

-- 站点表
CREATE TABLE IF NOT EXISTS base_site (
    id INT PRIMARY KEY AUTO_INCREMENT,
    site_name VARCHAR(100) NOT NULL,
    site_code VARCHAR(50) NOT NULL UNIQUE,
    address VARCHAR(200),
    contact_person VARCHAR(50),
    contact_phone VARCHAR(20),
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    create_by VARCHAR(50),
    update_by VARCHAR(50)
);

-- 仓库表
CREATE TABLE IF NOT EXISTS base_warehouse (
    id INT PRIMARY KEY AUTO_INCREMENT,
    warehouse_name VARCHAR(100) NOT NULL,
    warehouse_code VARCHAR(50) NOT NULL UNIQUE,
    site_id INT,
    address VARCHAR(200),
    capacity DOUBLE,
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    create_by VARCHAR(50),
    update_by VARCHAR(50)
);

-- 文件表
CREATE TABLE IF NOT EXISTS base_file (
    id INT PRIMARY KEY AUTO_INCREMENT,
    original_file_name VARCHAR(200),
    storage_file_name VARCHAR(200),
    storage_prefix VARCHAR(100),
    module_name VARCHAR(50),
    module_primary_key VARCHAR(50),
    file_size BIGINT,
    content_type VARCHAR(100),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    create_by VARCHAR(50),
    update_by VARCHAR(50)
);

-- 应用凭证表 (ERP对接)
CREATE TABLE IF NOT EXISTS base_app_credential (
    id INT PRIMARY KEY AUTO_INCREMENT,
    app_id VARCHAR(50) NOT NULL UNIQUE,
    app_secret VARCHAR(200) NOT NULL,
    app_name VARCHAR(100),
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
