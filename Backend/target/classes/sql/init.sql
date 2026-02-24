-- 创建数据库 (如果不存在)
CREATE DATABASE IF NOT EXISTS warehouse_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE warehouse_db;

-- 创建角色表
CREATE TABLE IF NOT EXISTS `sys_role` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `role_name` varchar(50) NOT NULL COMMENT '角色名称',
  `role_code` varchar(20) NOT NULL COMMENT '角色编码',
  `description` varchar(200) DEFAULT NULL COMMENT '角色描述',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- 创建权限表
CREATE TABLE IF NOT EXISTS `sys_permission` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `permission_name` varchar(50) NOT NULL COMMENT '权限名称',
  `permission_code` varchar(20) NOT NULL COMMENT '权限编码',
  `description` varchar(200) DEFAULT NULL COMMENT '权限描述',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_permission_code` (`permission_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='权限表';

-- 创建用户表
CREATE TABLE IF NOT EXISTS `sys_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `nickname` varchar(50) DEFAULT NULL COMMENT '昵称',
  `role_id` bigint(20) DEFAULT NULL COMMENT '角色ID',
  `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 创建操作日志表
CREATE TABLE IF NOT EXISTS `sys_operation_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(20) DEFAULT NULL COMMENT '用户ID',
  `username` varchar(50) DEFAULT NULL COMMENT '用户名',
  `operation` varchar(100) NOT NULL COMMENT '操作内容',
  `ip_address` varchar(50) DEFAULT NULL COMMENT 'IP地址',
  `operation_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

-- 创建仓库信息表
CREATE TABLE IF NOT EXISTS `warehouse_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `warehouse_name` varchar(100) NOT NULL COMMENT '仓库名称',
  `location` varchar(200) DEFAULT NULL COMMENT '仓库位置',
  `capacity` int(11) DEFAULT NULL COMMENT '仓库容量',
  `status` varchar(20) DEFAULT '正常' COMMENT '仓库状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='仓库信息表';

-- 创建仓位信息表
CREATE TABLE IF NOT EXISTS `warehouse_location` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `warehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库ID',
  `location_code` varchar(50) NOT NULL COMMENT '仓位编码',
  `location_name` varchar(100) NOT NULL COMMENT '仓位名称',
  `capacity` int(11) DEFAULT NULL COMMENT '仓位容量',
  `status` varchar(20) DEFAULT '空闲' COMMENT '仓位状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_location_code` (`location_code`),
  KEY `idx_warehouse_id` (`warehouse_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='仓位信息表';

-- 创建农产品品类表
CREATE TABLE IF NOT EXISTS `product_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `product_name` varchar(100) NOT NULL COMMENT '产品名称',
  `category` varchar(50) DEFAULT NULL COMMENT '产品类别',
  `unit` varchar(20) DEFAULT NULL COMMENT '计量单位',
  `price` decimal(10,2) DEFAULT NULL COMMENT '价格',
  `shelf_life` int(11) DEFAULT NULL COMMENT '保质期',
  `storage_condition` varchar(200) DEFAULT NULL COMMENT '存储条件',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='农产品品类表';

-- 创建合作主体表
CREATE TABLE IF NOT EXISTS `partner_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `partner_name` varchar(100) NOT NULL COMMENT '主体名称',
  `partner_type` varchar(20) DEFAULT NULL COMMENT '主体类型',
  `contact` varchar(50) DEFAULT NULL COMMENT '联系人',
  `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `address` varchar(200) DEFAULT NULL COMMENT '地址',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='合作主体表';

-- 创建入库单表
CREATE TABLE IF NOT EXISTS `inbound_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_no` varchar(50) NOT NULL COMMENT '入库单号',
  `supplier_id` bigint(20) DEFAULT NULL COMMENT '供应商ID',
  `warehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库ID',
  `total_quantity` int(11) DEFAULT NULL COMMENT '总数量',
  `total_amount` decimal(10,2) DEFAULT NULL COMMENT '总金额',
  `status` varchar(20) DEFAULT '待审核' COMMENT '入库状态',
  `inbound_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '入库时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_supplier_id` (`supplier_id`),
  KEY `idx_warehouse_id` (`warehouse_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='入库单表';

-- 创建入库单明细表
CREATE TABLE IF NOT EXISTS `inbound_order_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_id` bigint(20) DEFAULT NULL COMMENT '入库单ID',
  `product_id` bigint(20) DEFAULT NULL COMMENT '产品ID',
  `quantity` int(11) DEFAULT NULL COMMENT '入库数量',
  `unit_price` decimal(10,2) DEFAULT NULL COMMENT '单价',
  `total_amount` decimal(10,2) DEFAULT NULL COMMENT '总金额',
  `batch_no` varchar(50) DEFAULT NULL COMMENT '批次号',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='入库单明细表';

-- 创建库存表
CREATE TABLE IF NOT EXISTS `stock_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `product_id` bigint(20) DEFAULT NULL COMMENT '产品ID',
  `warehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库ID',
  `location_id` bigint(20) DEFAULT NULL COMMENT '仓位ID',
  `batch_no` varchar(50) DEFAULT NULL COMMENT '批次号',
  `quantity` int(11) DEFAULT NULL COMMENT '库存数量',
  `status` varchar(20) DEFAULT '正常' COMMENT '库存状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  KEY `idx_product_id` (`product_id`),
  KEY `idx_warehouse_id` (`warehouse_id`),
  KEY `idx_location_id` (`location_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存表';

-- 创建出库单表
CREATE TABLE IF NOT EXISTS `outbound_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_no` varchar(50) NOT NULL COMMENT '出库单号',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户ID',
  `warehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库ID',
  `total_quantity` int(11) DEFAULT NULL COMMENT '总数量',
  `total_amount` decimal(10,2) DEFAULT NULL COMMENT '总金额',
  `status` varchar(20) DEFAULT '待审核' COMMENT '出库状态',
  `outbound_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '出库时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_customer_id` (`customer_id`),
  KEY `idx_warehouse_id` (`warehouse_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='出库单表';

-- 创建出库单明细表
CREATE TABLE IF NOT EXISTS `outbound_order_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_id` bigint(20) DEFAULT NULL COMMENT '出库单ID',
  `product_id` bigint(20) DEFAULT NULL COMMENT '产品ID',
  `quantity` int(11) DEFAULT NULL COMMENT '出库数量',
  `unit_price` decimal(10,2) DEFAULT NULL COMMENT '单价',
  `total_amount` decimal(10,2) DEFAULT NULL COMMENT '总金额',
  `batch_no` varchar(50) DEFAULT NULL COMMENT '批次号',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='出库单明细表';

-- 创建库存盘点表
CREATE TABLE IF NOT EXISTS `stock_check` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `check_no` varchar(50) NOT NULL COMMENT '盘点单号',
  `warehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库ID',
  `check_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '盘点时间',
  `status` varchar(20) DEFAULT '待处理' COMMENT '盘点状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_check_no` (`check_no`),
  KEY `idx_warehouse_id` (`warehouse_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存盘点表';

-- 创建损耗记录表
CREATE TABLE IF NOT EXISTS `loss_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `product_id` bigint(20) DEFAULT NULL COMMENT '产品ID',
  `warehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库ID',
  `quantity` int(11) DEFAULT NULL COMMENT '损耗数量',
  `reason` varchar(200) DEFAULT NULL COMMENT '损耗原因',
  `loss_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '损耗时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  KEY `idx_product_id` (`product_id`),
  KEY `idx_warehouse_id` (`warehouse_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='损耗记录表';

-- 插入测试数据
-- 插入角色数据
INSERT INTO `sys_role` (`role_name`, `role_code`, `description`) VALUES
('超级管理员', 'admin', '系统最高权限'),
('仓储管理员', 'warehouse_admin', '仓储管理权限'),
('种植户/供应商', 'supplier', '供应商权限'),
('经销商', 'dealer', '经销商权限')
ON DUPLICATE KEY UPDATE role_name=VALUES(role_name), description=VALUES(description);

-- 插入用户数据
INSERT INTO `sys_user` (`username`, `password`, `nickname`, `role_id`, `phone`) VALUES
('admin', '123456', '超级管理员', 1, '13800138000'),
('warehouse', '123456', '仓储管理员', 2, '13800138001'),
('supplier', '123456', '供应商', 3, '13800138002'),
('dealer', '123456', '经销商', 4, '13800138003')
ON DUPLICATE KEY UPDATE password=VALUES(password), nickname=VALUES(nickname), role_id=VALUES(role_id), phone=VALUES(phone);

-- 插入仓库数据
INSERT INTO `warehouse_info` (`warehouse_name`, `location`, `capacity`, `status`) VALUES
('一号仓库', 'A区', 1000, '正常'),
('二号仓库', 'B区', 2000, '正常'),
('三号仓库', 'C区', 1500, '正常')
ON DUPLICATE KEY UPDATE location=VALUES(location), capacity=VALUES(capacity), status=VALUES(status);

-- 插入产品数据
INSERT INTO `product_info` (`product_name`, `category`, `unit`, `price`, `shelf_life`, `storage_condition`) VALUES
('苹果', '水果', 'kg', 5.00, 30, '冷藏'),
('香蕉', '水果', 'kg', 3.00, 15, '常温'),
('西红柿', '蔬菜', 'kg', 2.50, 10, '冷藏'),
('土豆', '蔬菜', 'kg', 1.50, 60, '常温')
ON DUPLICATE KEY UPDATE category=VALUES(category), unit=VALUES(unit), price=VALUES(price), shelf_life=VALUES(shelf_life), storage_condition=VALUES(storage_condition);

-- 插入合作主体数据
INSERT INTO `partner_info` (`partner_name`, `partner_type`, `contact`, `phone`, `address`) VALUES
('张三种植园', '供应商', '张三', '13900139001', '郊区农场'),
('李四经销商', '经销商', '李四', '13900139002', '市区批发市场'),
('王五物流', '物流商', '王五', '13900139003', '物流园区')
ON DUPLICATE KEY UPDATE partner_type=VALUES(partner_type), contact=VALUES(contact), phone=VALUES(phone), address=VALUES(address);
