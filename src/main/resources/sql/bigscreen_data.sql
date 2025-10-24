-- 创建bigscreen_data表（如果不存在）
CREATE TABLE IF NOT EXISTS `smartdata`.`bigscreen_data` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_total` int(11) DEFAULT 0 COMMENT '订单总量',
  `order_daily` int(11) DEFAULT 0 COMMENT '今日构建总量',
  `order_doing` int(11) DEFAULT 0 COMMENT '正在编译数量',
  `order_done` int(11) DEFAULT 0 COMMENT '未通过数量',
  `service1_count` int(11) DEFAULT 0 COMMENT '服务1数量',
  `service2_count` int(11) DEFAULT 0 COMMENT '服务2数量',
  `service3_count` int(11) DEFAULT 0 COMMENT '服务3数量',
  `service4_count` int(11) DEFAULT 0 COMMENT '服务4数量',
  `service5_count` int(11) DEFAULT 0 COMMENT '服务5数量',
  `service6_count` int(11) DEFAULT 0 COMMENT '服务6数量',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='大屏数据表';

-- 插入测试数据（如果表为空）
INSERT INTO `smartdata`.`bigscreen_data` (`order_total`, `order_daily`, `order_doing`, `order_done`, `service1_count`, `service2_count`, `service3_count`, `service4_count`, `service5_count`, `service6_count`) 
SELECT 1234, 100, 20, 5, 10, 5, 15, 25, 20, 35
WHERE NOT EXISTS (SELECT 1 FROM `smartdata`.`bigscreen_data` LIMIT 1); 