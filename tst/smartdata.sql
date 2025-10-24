/*
 Navicat Premium Dump SQL

 Source Server         : mall
 Source Server Type    : MySQL
 Source Server Version : 90001 (9.0.1)
 Source Host           : localhost:3306
 Source Schema         : smartdata

 Target Server Type    : MySQL
 Target Server Version : 90001 (9.0.1)
 File Encoding         : 65001

 Date: 24/10/2025 11:34:44
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for bigscreen_data
-- ----------------------------
DROP TABLE IF EXISTS `bigscreen_data`;
CREATE TABLE `bigscreen_data` (
  `id` int NOT NULL AUTO_INCREMENT,
  `update_time` datetime DEFAULT NULL,
  `service1_count` int DEFAULT NULL,
  `service2_count` int DEFAULT NULL,
  `service3_count` int DEFAULT NULL,
  `service4_count` int DEFAULT NULL,
  `service5_count` int DEFAULT NULL,
  `service6_count` int DEFAULT NULL,
  `service1_ratio` float DEFAULT NULL,
  `service2_ratio` float DEFAULT NULL,
  `service3_ratio` float DEFAULT NULL,
  `service4_ratio` float DEFAULT NULL,
  `service5_ratio` float DEFAULT NULL,
  `service6_ratio` float DEFAULT NULL,
  `order_total` int DEFAULT NULL,
  `order_daily` int DEFAULT NULL,
  `order_doing` int DEFAULT NULL,
  `order_done` int DEFAULT NULL,
  `out_rate` float DEFAULT NULL,
  `sport_rate` float DEFAULT NULL,
  `in_rate` float DEFAULT NULL,
  `attitude_score` float DEFAULT NULL,
  `review_score` float DEFAULT NULL,
  `medical_score` float DEFAULT NULL,
  `nurse_score` float DEFAULT NULL,
  `my_attitude_score` float DEFAULT NULL,
  `my_review_score` float DEFAULT NULL,
  `my_medical_score` float DEFAULT NULL,
  `my_nurse_score` float DEFAULT NULL,
  `day1` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `day2` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `day3` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `day4` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `day5` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `day6` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `day7` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city1` int DEFAULT NULL,
  `city2` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city3` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city4` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city5` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city6` int DEFAULT NULL,
  `city7` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city8` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city9` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city10` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city11` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city12` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city13` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city14` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city15` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city16` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city17` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city18` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city19` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city20` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city21` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city22` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city23` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city24` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city25` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city26` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city27` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city28` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city29` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city30` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city31` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city32` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city33` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  `city34` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin;

-- ----------------------------
-- Records of bigscreen_data
-- ----------------------------
BEGIN;
INSERT INTO `bigscreen_data` (`id`, `update_time`, `service1_count`, `service2_count`, `service3_count`, `service4_count`, `service5_count`, `service6_count`, `service1_ratio`, `service2_ratio`, `service3_ratio`, `service4_ratio`, `service5_ratio`, `service6_ratio`, `order_total`, `order_daily`, `order_doing`, `order_done`, `out_rate`, `sport_rate`, `in_rate`, `attitude_score`, `review_score`, `medical_score`, `nurse_score`, `my_attitude_score`, `my_review_score`, `my_medical_score`, `my_nurse_score`, `day1`, `day2`, `day3`, `day4`, `day5`, `day6`, `day7`, `city1`, `city2`, `city3`, `city4`, `city5`, `city6`, `city7`, `city8`, `city9`, `city10`, `city11`, `city12`, `city13`, `city14`, `city15`, `city16`, `city17`, `city18`, `city19`, `city20`, `city21`, `city22`, `city23`, `city24`, `city25`, `city26`, `city27`, `city28`, `city29`, `city30`, `city31`, `city32`, `city33`, `city34`) VALUES (1, '2025-06-26 15:20:44', 246, 157, 79, 221, 141, 129, 0.226, 0.13, 0.1203, 0.1956, 0.1713, 0.1567, 8222, 666, 333, 788, 0.12, 0.66, 0.74, 6400, 2.54, 6.29, 9.1, 11580, 2.98, 8.74, 6.1, '3600', '4000', '11000', '9000', '5630', '9076', '10090', 2358, '3420', '5512', '7542', '4521', 3641, '1207', '6412', '2435', '7541', '1245', '2245', '6740', '5012', '3540', '8712', '5487', '3825', '2588', '7512', '5569', '6287', '1258', '2307', '8743', '2584', '3478', '7752', '5110', '4569', '3214', '2588', '2542', '7522');
COMMIT;

-- ----------------------------
-- Table structure for in_count_daily
-- ----------------------------
DROP TABLE IF EXISTS `in_count_daily`;
CREATE TABLE `in_count_daily` (
  `id` int NOT NULL AUTO_INCREMENT,
  `day` date DEFAULT NULL,
  `count` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin;

-- ----------------------------
-- Records of in_count_daily
-- ----------------------------
BEGIN;
INSERT INTO `in_count_daily` (`id`, `day`, `count`) VALUES (1, '2025-06-26', 16);
COMMIT;

-- ----------------------------
-- Table structure for nurse_dynamic
-- ----------------------------
DROP TABLE IF EXISTS `nurse_dynamic`;
CREATE TABLE `nurse_dynamic` (
  `id` int NOT NULL AUTO_INCREMENT,
  `dynamic_time` datetime DEFAULT NULL,
  `nurse_name` varchar(32) COLLATE utf8mb3_bin DEFAULT NULL,
  `content` varchar(255) COLLATE utf8mb3_bin DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin;

-- ----------------------------
-- Records of nurse_dynamic
-- ----------------------------
BEGIN;
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (1, '2025-06-26 15:20:44', '护工1', '护工1 正在为老人49做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (2, '2025-06-26 15:15:44', '护工2', '护工2 正在为老人80做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (3, '2025-06-26 15:10:44', '护工3', '护工3 正在为老人79做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (4, '2025-06-26 15:05:44', '护工4', '护工4 正在为老人75做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (5, '2025-06-26 15:00:44', '护工5', '护工5 正在为老人63做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (6, '2025-06-26 14:55:44', '护工6', '护工6 正在为老人70做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (7, '2025-06-26 14:50:44', '护工7', '护工7 正在为老人30做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (8, '2025-06-26 14:45:44', '护工8', '护工8 正在为老人80做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (9, '2025-06-26 14:40:44', '护工9', '护工9 正在为老人39做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (10, '2025-06-26 14:35:44', '护工10', '护工10 正在为老人20做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (11, '2025-06-26 14:30:44', '护工11', '护工11 正在为老人27做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (12, '2025-06-26 14:25:44', '护工12', '护工12 正在为老人37做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (13, '2025-06-26 14:20:44', '护工13', '护工13 正在为老人50做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (14, '2025-06-26 14:15:44', '护工14', '护工14 正在为老人44做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (15, '2025-06-26 14:10:44', '护工15', '护工15 正在为老人19做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (16, '2025-06-26 14:05:44', '护工16', '护工16 正在为老人95做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (17, '2025-06-26 14:00:44', '护工17', '护工17 正在为老人59做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (18, '2025-06-26 13:55:44', '护工18', '护工18 正在为老人53做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (19, '2025-06-26 13:50:44', '护工19', '护工19 正在为老人16做健康检查');
INSERT INTO `nurse_dynamic` (`id`, `dynamic_time`, `nurse_name`, `content`) VALUES (20, '2025-06-26 13:45:44', '护工20', '护工20 正在为老人76做健康检查');
COMMIT;

-- ----------------------------
-- Table structure for nurse_track
-- ----------------------------
DROP TABLE IF EXISTS `nurse_track`;
CREATE TABLE `nurse_track` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `status` varchar(20) NOT NULL,
  `location` varchar(100) DEFAULT NULL,
  `progress` int DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `detail` json DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of nurse_track
-- ----------------------------
BEGIN;
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (1, '李玉珍', '工作中', '恒康养老院3号楼2层', 75, '2024-03-20 10:30:00', '{\"tasks\": [{\"desc\": \"为老人进行晨间护理，包括洗漱、穿衣等基本生活照料\", \"name\": \"晨间护理\", \"time\": \"07:00-08:30\", \"status\": \"已完成\", \"location\": \"3号楼2层201室\"}, {\"desc\": \"指导老人进行康复训练，包括步行训练和本节活动\", \"name\": \"康复训练\", \"time\": \"09:00-10:30\", \"status\": \"已完成\", \"location\": \"康复训练室\"}, {\"desc\": \"按时提醒老人服药，并记录用药情况\", \"name\": \"用药指导\", \"time\": \"10:30-11:30\", \"status\": \"进行中\", \"location\": \"3号楼2层\"}, {\"desc\": \"协助老人进行午餐、午休护理\", \"name\": \"午间护理\", \"time\": \"11:30-13:00\", \"status\": \"未开始\", \"location\": \"3号楼餐厅\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (2, '王建国', '工作中', '康复中心', 60, '2024-03-20 10:25:00', '{\"tasks\": [{\"desc\": \"为术后老人进行伤口护理和换药\", \"name\": \"术后护理\", \"time\": \"07:30-08:30\", \"status\": \"已完成\", \"location\": \"康复中心201室\"}, {\"desc\": \"协助老人洗漱、穿衣、进餐\", \"name\": \"生活照料\", \"time\": \"09:00-10:00\", \"status\": \"已完成\", \"location\": \"康复中心食堂\"}, {\"desc\": \"带领老人进行康复锻炼\", \"name\": \"康复训练\", \"time\": \"10:00-11:00\", \"status\": \"进行中\", \"location\": \"康复训练室\"}, {\"desc\": \"测量血压、血糖等健康指标\", \"name\": \"健康监测\", \"time\": \"11:00-12:00\", \"status\": \"未开始\", \"location\": \"康复中心医务室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (3, '张丽华', '休息中', '4号楼3层', 45, '2024-03-20 10:15:00', '{\"tasks\": [{\"desc\": \"为失智老人进行早间照护\", \"name\": \"失智照护\", \"time\": \"07:00-08:00\", \"status\": \"已完成\", \"location\": \"4号楼3层\"}, {\"desc\": \"与老人谈心，进行心理疏导\", \"name\": \"心理疏导\", \"time\": \"08:30-09:30\", \"status\": \"进行中\", \"location\": \"心理咨询室\"}, {\"desc\": \"协助老人进餐\", \"name\": \"饮食照料\", \"time\": \"10:00-11:00\", \"status\": \"未开始\", \"location\": \"4号楼餐厅\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (4, '陈志强', '工作中', '2号楼', 80, '2024-03-20 10:35:00', '{\"tasks\": [{\"desc\": \"为重症老人进行翻身、拍背等护理\", \"name\": \"重症护理\", \"time\": \"06:30-08:00\", \"status\": \"已完成\", \"location\": \"2号楼重症区\"}, {\"desc\": \"带领老人进行康复训练\", \"name\": \"康复训练\", \"time\": \"08:30-09:30\", \"status\": \"已完成\", \"location\": \"康复训练室\"}, {\"desc\": \"为老人进行推拿、艾灸等中医康复\", \"name\": \"中医康复\", \"time\": \"10:00-11:00\", \"status\": \"进行中\", \"location\": \"2号楼中医室\"}, {\"desc\": \"为老人讲解健康知识\", \"name\": \"健康宣教\", \"time\": \"11:30-12:00\", \"status\": \"未开始\", \"location\": \"2号楼活动室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (5, '钟丽娜', '工作中', '15舍406', 65, '2024-03-20 10:40:00', '{\"tasks\": [{\"desc\": \"巡视各房间，查看老人状况\", \"name\": \"晨间巡视\", \"time\": \"07:00-08:00\", \"status\": \"已完成\", \"location\": \"1号楼各房间\"}, {\"desc\": \"带领老人做康复操\", \"name\": \"康复训练\", \"time\": \"09:00-10:30\", \"status\": \"进行中\", \"location\": \"康复训练室\"}, {\"desc\": \"测量老人健康指标\", \"name\": \"健康监测\", \"time\": \"11:00-12:00\", \"status\": \"未开始\", \"location\": \"1号楼医务室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (6, '俞子琦', '休息中', '科教南404', 70, '2024-03-20 10:20:00', '{\"tasks\": [{\"desc\": \"协助老人洗漱、穿衣\", \"name\": \"生活照料\", \"time\": \"07:30-08:30\", \"status\": \"已完成\", \"location\": \"休息室\"}, {\"desc\": \"带领老人做康复训练\", \"name\": \"康复训练\", \"time\": \"09:00-10:00\", \"status\": \"进行中\", \"location\": \"康复训练室\"}, {\"desc\": \"讲解健康知识\", \"name\": \"健康宣教\", \"time\": \"10:30-11:00\", \"status\": \"未开始\", \"location\": \"休息室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (7, '梁佳琪', '休息中', '15舍406的床上', 55, '2024-03-20 10:45:00', '{\"tasks\": [{\"desc\": \"为老人进行晨间护理\", \"name\": \"晨间护理\", \"time\": \"07:00-08:00\", \"status\": \"已完成\", \"location\": \"2号楼\"}, {\"desc\": \"带领老人做康复训练\", \"name\": \"康复训练\", \"time\": \"09:00-10:00\", \"status\": \"进行中\", \"location\": \"康复训练室\"}, {\"desc\": \"测量健康指标\", \"name\": \"健康监测\", \"time\": \"10:30-11:00\", \"status\": \"未开始\", \"location\": \"2号楼医务室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (8, '杨桂芳', '工作中', '康复中心', 85, '2024-03-20 10:50:00', '{\"tasks\": [{\"desc\": \"带领老人做康复训练\", \"name\": \"康复训练\", \"time\": \"08:00-09:00\", \"status\": \"已完成\", \"location\": \"康复中心\"}, {\"desc\": \"讲解健康知识\", \"name\": \"健康宣教\", \"time\": \"09:30-10:30\", \"status\": \"进行中\", \"location\": \"康复中心活动室\"}, {\"desc\": \"协助老人午餐\", \"name\": \"午间护理\", \"time\": \"11:00-12:00\", \"status\": \"未开始\", \"location\": \"康复中心食堂\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (9, '吴俊杰', '工作中', '4号楼3层', 90, '2024-03-20 10:55:00', '{\"tasks\": [{\"desc\": \"巡视各房间\", \"name\": \"晨间巡视\", \"time\": \"07:00-08:00\", \"status\": \"已完成\", \"location\": \"4号楼3层\"}, {\"desc\": \"带领老人做康复操\", \"name\": \"康复训练\", \"time\": \"08:30-09:30\", \"status\": \"已完成\", \"location\": \"康复训练室\"}, {\"desc\": \"测量健康指标\", \"name\": \"健康监测\", \"time\": \"10:00-11:00\", \"status\": \"进行中\", \"location\": \"4号楼医务室\"}, {\"desc\": \"讲解健康知识\", \"name\": \"健康宣教\", \"time\": \"11:30-12:00\", \"status\": \"未开始\", \"location\": \"4号楼活动室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (10, '李秀兰', '工作中', '康复中心2楼', 65, '2024-03-20 10:40:00', '{\"tasks\": [{\"desc\": \"为老人进行晨间护理，包括洗漱、穿衣等\", \"name\": \"晨间护理\", \"time\": \"07:00-08:00\", \"status\": \"已完成\", \"location\": \"康复中心2楼201室\"}, {\"desc\": \"带领老人做康复操\", \"name\": \"康复训练\", \"time\": \"09:00-10:30\", \"status\": \"进行中\", \"location\": \"康复训练室\"}, {\"desc\": \"测量老人健康指标\", \"name\": \"健康监测\", \"time\": \"11:00-12:00\", \"status\": \"未开始\", \"location\": \"康复中心医务室\"}]}');
COMMIT;

-- ----------------------------
-- Table structure for province_age_stat
-- ----------------------------
DROP TABLE IF EXISTS `province_age_stat`;
CREATE TABLE `province_age_stat` (
  `id` int NOT NULL AUTO_INCREMENT,
  `province` varchar(32) COLLATE utf8mb3_bin DEFAULT NULL,
  `age_60below` int DEFAULT NULL,
  `age_70_80` int DEFAULT NULL,
  `ratio_60_70` float DEFAULT NULL,
  `ratio_70_80` float DEFAULT NULL,
  `ratio_80up` float DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin;

-- ----------------------------
-- Records of province_age_stat
-- ----------------------------
BEGIN;
INSERT INTO `province_age_stat` (`id`, `province`, `age_60below`, `age_70_80`, `ratio_60_70`, `ratio_70_80`, `ratio_80up`) VALUES (1, '北京', 1583, 728, 0.147135, 0.162109, 0.458333);
INSERT INTO `province_age_stat` (`id`, `province`, `age_60below`, `age_70_80`, `ratio_60_70`, `ratio_70_80`, `ratio_80up`) VALUES (2, '上海', 794, 3387, 0.156422, 0.0741449, 0.735948);
INSERT INTO `province_age_stat` (`id`, `province`, `age_60below`, `age_70_80`, `ratio_60_70`, `ratio_70_80`, `ratio_80up`) VALUES (3, '广东', 993, 3401, 0.15726, 0.173873, 0.600137);
INSERT INTO `province_age_stat` (`id`, `province`, `age_60below`, `age_70_80`, `ratio_60_70`, `ratio_70_80`, `ratio_80up`) VALUES (4, '四川', 881, 2297, 0.189742, 0.114852, 0.60793);
INSERT INTO `province_age_stat` (`id`, `province`, `age_60below`, `age_70_80`, `ratio_60_70`, `ratio_70_80`, `ratio_80up`) VALUES (5, '山东', 1097, 2230, 0.224827, 0.0919748, 0.578299);
INSERT INTO `province_age_stat` (`id`, `province`, `age_60below`, `age_70_80`, `ratio_60_70`, `ratio_70_80`, `ratio_80up`) VALUES (6, '江苏', 588, 4023, 0.0466276, 0.168293, 0.704186);
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
