/*
 Navicat Premium Dump SQL

 Source Server         : mall
 Source Server Type    : MySQL
 Source Server Version : 90001 (9.0.1)
 Source Host           : localhost:3306
 Source Schema         : ifmanage_design_wzq

 Target Server Type    : MySQL
 Target Server Version : 90001 (9.0.1)
 File Encoding         : 65001

 Date: 24/10/2025 00:43:35
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for accident_record
-- ----------------------------
DROP TABLE IF EXISTS `accident_record`;
CREATE TABLE `accident_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `accident` varchar(50) DEFAULT NULL COMMENT '事故',
  `detail` varchar(255) DEFAULT NULL COMMENT '原因',
  `acc_time` varchar(22) DEFAULT NULL COMMENT '年月',
  `loss` bigint DEFAULT NULL COMMENT '损失',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of accident_record
-- ----------------------------
BEGIN;
INSERT INTO `accident_record` (`id`, `accident`, `detail`, `acc_time`, `loss`) VALUES (2, '火灾', '某位老人在寝室抽烟，烟头点燃了被褥', '2005-06', 10);
INSERT INTO `accident_record` (`id`, `accident`, `detail`, `acc_time`, `loss`) VALUES (3, '火灾', '某位老人在寝室抽烟，烟头点燃了被褥', '2006-06', 10);
INSERT INTO `accident_record` (`id`, `accident`, `detail`, `acc_time`, `loss`) VALUES (4, '火灾', '某位老人在寝室抽烟，烟头点燃了被褥', '2007-06', 10);
INSERT INTO `accident_record` (`id`, `accident`, `detail`, `acc_time`, `loss`) VALUES (5, '火灾', '某位老人在寝室抽烟，烟头点燃了被褥', '2008-06', 10);
INSERT INTO `accident_record` (`id`, `accident`, `detail`, `acc_time`, `loss`) VALUES (6, '火灾', '某位老人在寝室抽烟，烟头点燃了被褥', '2009-06', 10);
INSERT INTO `accident_record` (`id`, `accident`, `detail`, `acc_time`, `loss`) VALUES (7, '水灾', '某位老人在寝室抽烟，烟头点燃了被褥', '2010-06', 10);
COMMIT;

-- ----------------------------
-- Table structure for admin_info
-- ----------------------------
DROP TABLE IF EXISTS `admin_info`;
CREATE TABLE `admin_info` (
  `admin_id` bigint NOT NULL AUTO_INCREMENT COMMENT '管理员编号',
  `admin_login` varchar(22) DEFAULT NULL COMMENT '登录名',
  `admin_pwd` varchar(22) DEFAULT '123' COMMENT '密码',
  `admin_name` varchar(22) DEFAULT NULL COMMENT '用户名',
  `admin_tel` bigint DEFAULT '18380565975' COMMENT '电话',
  `admin_sex` varchar(6) DEFAULT '男' COMMENT '性别',
  `power` smallint DEFAULT '1' COMMENT '权限',
  `department` varchar(50) DEFAULT NULL COMMENT '科室',
  `specialty` varchar(100) DEFAULT NULL COMMENT '主治方向',
  PRIMARY KEY (`admin_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=435 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of admin_info
-- ----------------------------
BEGIN;
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (1, 'admin1', '123', '张三', 18380565977, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (2, 'admin2', '123', '王二', 18380565975, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (3, 'admin3', '123', '王八', 18380565975, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (4, 'admin4', '123', '王霸', 18380565975, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (5, 'admin5', '123', '王爸', 18380565975, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (6, 'admin6', '123', '王五', 18380565975, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (7, 'admin7', '123', '王谦', 15567286423, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (8, 'admin8', '123', '王大', 15567286423, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (9, 'admin9', '123', '王谦', 15567286423, '女', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (10, 'admin10', '123', '王世柯', 18563487560, '女', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (11, 'admin11', '123', '何首乌', 18563487560, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (12, 'admin15', '123', '大号', 15567286423, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (13, 'admin16', '123', '王谦', 15567286423, '女', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (14, 'admin18', '123', '王谦', 18563487560, '女', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (15, 'doctor1', '123456', '张医生', 13800000001, '男', 1, '呼吸内科', '呼吸道疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (16, 'doctor2', '123456', '李医生', 13800000002, '女', 1, '心血管内科', '高血压/冠心病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (17, 'doctor3', '123456', '王医生', 13800000003, '男', 1, '内分泌科', '糖尿病/甲状腺');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (18, 'doctor4', '123456', '赵医生', 13800000004, '女', 1, '神经内科', '头痛/脑血管病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (19, 'doctor401', '123456', '李医生', 13800000401, '女', 1, '心血管内科', '高血压、冠心病、心律失常');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (20, 'doctor402', '123456', '王医生', 13800000402, '男', 1, '心血管内科', '心力衰竭、心肌炎');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (21, 'doctor403', '123456', '赵医生', 13800000403, '女', 1, '心血管内科', '动脉硬化、心脏病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (22, 'doctor404', '123456', '钱医生', 13800000404, '男', 1, '内分泌科', '糖尿病、甲亢、甲减');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (23, 'doctor405', '123456', '孙医生', 13800000405, '女', 1, '内分泌科', '肥胖、骨质疏松');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (24, 'doctor406', '123456', '周医生', 13800000406, '男', 1, '内分泌科', '痛风、肾上腺疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (25, 'doctor407', '123456', '吴医生', 13800000407, '女', 1, '神经内科', '头痛、脑梗、癫痫');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (26, 'doctor408', '123456', '郑医生', 13800000408, '男', 1, '神经内科', '帕金森、中风');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (27, 'doctor409', '123456', '冯医生', 13800000409, '女', 1, '神经内科', '面瘫、眩晕');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (28, 'doctor410', '123456', '陈医生', 13800000410, '男', 1, '消化内科', '胃炎、肝炎、消化道出血');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (29, 'doctor411', '123456', '褚医生', 13800000411, '女', 1, '消化内科', '消化性溃疡、腹泻');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (30, 'doctor412', '123456', '卫医生', 13800000412, '男', 1, '消化内科', '肝硬化、胰腺炎');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (31, 'doctor413', '123456', '蒋医生', 13800000413, '女', 1, '肾内科', '肾炎、肾病综合征');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (32, 'doctor414', '123456', '沈医生', 13800000414, '男', 1, '肾内科', '尿毒症、肾结石');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (33, 'doctor415', '123456', '韩医生', 13800000415, '女', 1, '肾内科', '肾功能不全、蛋白尿');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (34, 'doctor416', '123456', '杨医生', 13800000416, '男', 1, '骨科', '骨折、关节炎、腰椎病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (35, 'doctor417', '123456', '朱医生', 13800000417, '女', 1, '骨科', '颈椎病、骨质疏松');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (36, 'doctor418', '123456', '秦医生', 13800000418, '男', 1, '骨科', '滑膜炎、骨肿瘤');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (37, 'doctor419', '123456', '尤医生', 13800000419, '女', 1, '儿科', '小儿感冒、发热、腹泻');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (38, 'doctor420', '123456', '许医生', 13800000420, '男', 1, '儿科', '小儿哮喘、肺炎');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (39, 'doctor421', '123456', '何医生', 13800000421, '女', 1, '儿科', '新生儿黄疸、抽搐');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (40, 'doctor422', '123456', '吕医生', 13800000422, '男', 1, '外科', '阑尾炎、疝气、胆结石');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (41, 'doctor423', '123456', '施医生', 13800000423, '女', 1, '外科', '乳腺增生、甲状腺结节');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (42, 'doctor424', '123456', '张医生', 13800000424, '男', 1, '外科', '肛裂、痔疮、外伤');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (43, 'doctor425', '123456', '李医生', 13800000425, '女', 1, '皮肤科', '湿疹、荨麻疹、银屑病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (44, 'doctor426', '123456', '王医生', 13800000426, '男', 1, '皮肤科', '皮炎、痤疮、带状疱疹');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (45, 'doctor427', '123456', '赵医生', 13800000427, '女', 1, '皮肤科', '脱发、白癜风、瘙痒症');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (46, 'doctor428', '123456', '钱医生', 13800000428, '男', 1, '妇产科', '月经不调、妊娠、妇科炎症');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (47, 'doctor429', '123456', '孙医生', 13800000429, '女', 1, '妇产科', '多囊卵巢、乳腺疾病');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (48, 'doctor430', '123456', '周医生', 13800000430, '男', 1, '妇产科', '子宫肌瘤、宫颈炎');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (49, 'doctor431', '123456', '吴医生', 13800000431, '女', 1, '精神科', '抑郁症、焦虑症、失眠');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (50, 'doctor432', '123456', '郑医生', 13800000432, '男', 1, '精神科', '精神分裂症、躁郁症');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (51, 'doctor433', '123456', '冯医生', 13800000433, '女', 1, '精神科', '强迫症、恐惧症');
INSERT INTO `admin_info` (`admin_id`, `admin_login`, `admin_pwd`, `admin_name`, `admin_tel`, `admin_sex`, `power`, `department`, `specialty`) VALUES (434, NULL, '123', NULL, 18380565975, '男', 1, NULL, NULL);
COMMIT;

-- ----------------------------
-- Table structure for appointment
-- ----------------------------
DROP TABLE IF EXISTS `appointment`;
CREATE TABLE `appointment` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `usr_id` bigint DEFAULT NULL,
  `usr_name` varchar(50) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `doctor_id` bigint DEFAULT NULL,
  `doctor_name` varchar(50) DEFAULT NULL,
  `diagnosis` varchar(255) DEFAULT NULL,
  `warning` varchar(255) DEFAULT NULL,
  `diseases` varchar(255) DEFAULT NULL,
  `symptoms` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `handle_time` datetime DEFAULT NULL,
  `symptom` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of appointment
-- ----------------------------
BEGIN;
INSERT INTO `appointment` (`id`, `usr_id`, `usr_name`, `status`, `doctor_id`, `doctor_name`, `diagnosis`, `warning`, `diseases`, `symptoms`, `create_time`, `handle_time`, `symptom`) VALUES (31, 1, '王二', '已处理', 3, '王八', '初步判断为感染性疾病，伴有发热症状。', '【健康预警】\n患者姓名：王二的爹\n既往病史：高血压,冠心病\n当前症状：咳嗽,发热\n护理建议：如有高血压、糖尿病等慢性病，注意按时服药，饮食清淡，避免剧烈运动。\n如有特殊护理需求请遵医嘱。', '高血压,冠心病', '咳嗽,发热', '2025-06-29 09:53:28', '2025-06-29 10:31:21', 'sgiuswgcuydsgckuydsgkcudfg');
INSERT INTO `appointment` (`id`, `usr_id`, `usr_name`, `status`, `doctor_id`, `doctor_name`, `diagnosis`, `warning`, `diseases`, `symptoms`, `create_time`, `handle_time`, `symptom`) VALUES (32, 1, '王二', '已处理', 1, '张三', '初步判断为感染性疾病，伴有发热症状。', NULL, '高血压', '发热', '2025-06-29 10:40:06', '2025-06-29 11:18:18', '121323t5u34p8otyew89fy');
INSERT INTO `appointment` (`id`, `usr_id`, `usr_name`, `status`, `doctor_id`, `doctor_name`, `diagnosis`, `warning`, `diseases`, `symptoms`, `create_time`, `handle_time`, `symptom`) VALUES (33, 1, '王二', '已处理', 1, '张三', '初步判断为感染性疾病，伴有发热症状。', '【健康预警】\n患者姓名：王二的爹\n既往病史：高血压,冠心病\n当前症状：咳嗽,发热\n护理建议：如有高血压、糖尿病等慢性病，注意按时服药，饮食清淡，避免剧烈运动。\n如有特殊护理需求请遵医嘱。', '高血压,冠心病', '咳嗽,发热', '2025-06-29 12:55:27', '2025-07-01 10:13:59', '13e4rt5y6uj6');
INSERT INTO `appointment` (`id`, `usr_id`, `usr_name`, `status`, `doctor_id`, `doctor_name`, `diagnosis`, `warning`, `diseases`, `symptoms`, `create_time`, `handle_time`, `symptom`) VALUES (36, 1, '王二', '已处理', 1, '张三', '初步判断为感染性疾病，伴有发热症状。', '【健康预警】\n患者姓名：王二的爹\n既往病史：高血压,冠心病\n当前症状：咳嗽,发热,乏力,头痛\n护理建议：如有高血压、糖尿病等慢性病，注意按时服药，饮食清淡，避免剧烈运动。\n如有特殊护理需求请遵医嘱。', '高血压,冠心病', '咳嗽,发热,乏力,头痛', '2025-07-01 10:23:39', '2025-07-01 10:24:48', 'hwiuchawoikechu');
INSERT INTO `appointment` (`id`, `usr_id`, `usr_name`, `status`, `doctor_id`, `doctor_name`, `diagnosis`, `warning`, `diseases`, `symptoms`, `create_time`, `handle_time`, `symptom`) VALUES (37, 12, 'young', '已处理', 1, '张三', '初步判断为感染性疾病，伴有发热症状。', '【健康预警】\n患者姓名：young的\n既往病史：高血压,冠心病\n当前症状：咳嗽,发热\n护理建议：如有高血压、糖尿病等慢性病，注意按时服药，饮食清淡，避免剧烈运动。\n如有特殊护理需求请遵医嘱。', '高血压,冠心病', '咳嗽,发热', '2025-07-08 17:42:00', '2025-07-09 14:20:35', '2');
INSERT INTO `appointment` (`id`, `usr_id`, `usr_name`, `status`, `doctor_id`, `doctor_name`, `diagnosis`, `warning`, `diseases`, `symptoms`, `create_time`, `handle_time`, `symptom`) VALUES (39, 12, 'young', '已处理', 16, '李医生', '初步判断为心肺功能异常，建议进一步检查。', '【健康预警】\n患者姓名：young的\n既往病史：高血压,冠心病\n当前症状：头痛,乏力,胸闷\n护理建议：如有高血压、糖尿病等慢性病，注意按时服药，饮食清淡，避免剧烈运动。\n如有特殊护理需求请遵医嘱。', '高血压,冠心病', '头痛,乏力,胸闷', '2025-07-10 18:37:25', '2025-07-10 18:44:56', '头晕乏力，感觉心跳很快');
INSERT INTO `appointment` (`id`, `usr_id`, `usr_name`, `status`, `doctor_id`, `doctor_name`, `diagnosis`, `warning`, `diseases`, `symptoms`, `create_time`, `handle_time`, `symptom`) VALUES (47, 12, 'young', '已处理', 1, '张三', '初步判断为感染性疾病，伴有发热症状。', '【健康预警】\n患者姓名：young的\n既往病史：高血压,心律失常,冠心病\n当前症状：咳嗽,发热,头痛\n护理建议：如有高血压、糖尿病等慢性病，注意按时服药，饮食清淡，避免剧烈运动。\n如有特殊护理需求请遵医嘱。', '高血压,心律失常,冠心病', '咳嗽,发热,头痛', '2025-07-11 18:01:39', '2025-07-11 18:03:00', '111');
COMMIT;

-- ----------------------------
-- Table structure for check_in
-- ----------------------------
DROP TABLE IF EXISTS `check_in`;
CREATE TABLE `check_in` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `cost` double NOT NULL COMMENT '入住费用',
  `year` varchar(20) DEFAULT NULL COMMENT '年份',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of check_in
-- ----------------------------
BEGIN;
INSERT INTO `check_in` (`id`, `cost`, `year`) VALUES (1, 20000, '2019');
INSERT INTO `check_in` (`id`, `cost`, `year`) VALUES (2, 21000, '2020');
INSERT INTO `check_in` (`id`, `cost`, `year`) VALUES (3, 22000, '2021');
INSERT INTO `check_in` (`id`, `cost`, `year`) VALUES (4, 23000, '2022');
COMMIT;

-- ----------------------------
-- Table structure for dormitory_allocation
-- ----------------------------
DROP TABLE IF EXISTS `dormitory_allocation`;
CREATE TABLE `dormitory_allocation` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `dormitory` varchar(20) DEFAULT NULL COMMENT '宿舍',
  `living` smallint DEFAULT '0' COMMENT '0无人居住 1有人居住',
  `name` varchar(22) DEFAULT '---' COMMENT '老人姓名',
  `status` varchar(10) DEFAULT '未预约' COMMENT '预约状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of dormitory_allocation
-- ----------------------------
BEGIN;
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (1, 'A-001', 1, '王二的爹', '已结算');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (2, 'A-002', 1, '张三的妈', '已结算');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (3, 'A-101', 1, '李四的姥', '已结算');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (4, 'B-001', 1, '贺涵的爹', '已结算');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (5, 'B-200', 1, '周松的爹', '已结算');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (6, 'B-201', 1, '黄宇豪的妈', '已结算');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (7, 'A-202', 1, '雷浩的妈', '已结算');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (8, 'C-303', 1, '我不是很ok', '已结算');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (9, 'C-306', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (10, 'C-505', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (11, 'C-505', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (12, 'D-601', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (13, 'D-602', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (14, 'D-603', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (15, 'A-003', 1, 'young的', '已结算');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (17, 'A-005', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (18, 'B-202', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (19, 'B-203', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (20, 'C-307', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (21, 'C-308', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (22, 'D-604', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (23, 'D-605', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (24, 'D-606', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (25, 'A-006', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (26, 'A-007', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (27, 'A-008', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (28, 'A-009', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (29, 'A-010', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (30, 'A-011', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (31, 'B-204', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (32, 'B-205', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (33, 'B-206', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (34, 'B-207', 0, '---', '未预约');
INSERT INTO `dormitory_allocation` (`id`, `dormitory`, `living`, `name`, `status`) VALUES (35, 'B-208', 0, '---', '未预约');
COMMIT;

-- ----------------------------
-- Table structure for dormitory_appointment
-- ----------------------------
DROP TABLE IF EXISTS `dormitory_appointment`;
CREATE TABLE `dormitory_appointment` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `dormitory` varchar(20) NOT NULL COMMENT '寝室门牌号',
  `type` varchar(20) NOT NULL COMMENT '寝室类型',
  `usr_name` varchar(50) NOT NULL COMMENT '预约人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '预约时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records of dormitory_appointment
-- ----------------------------
BEGIN;
INSERT INTO `dormitory_appointment` (`id`, `dormitory`, `type`, `usr_name`, `create_time`) VALUES (1, 'A-003', 'A', 'young的', '2025-07-09 13:23:21');
INSERT INTO `dormitory_appointment` (`id`, `dormitory`, `type`, `usr_name`, `create_time`) VALUES (2, 'A-004', 'A', 'young的', '2025-07-10 18:10:11');
COMMIT;

-- ----------------------------
-- Table structure for feedback
-- ----------------------------
DROP TABLE IF EXISTS `feedback`;
CREATE TABLE `feedback` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `attitude` int NOT NULL COMMENT '服务态度评分',
  `env` int NOT NULL COMMENT '环境卫生评分',
  `care` int NOT NULL COMMENT '护理质量评分',
  `food` int NOT NULL COMMENT '饮食满意度评分',
  `facility` int NOT NULL COMMENT '设施设备评分',
  `safe` int NOT NULL COMMENT '安全管理评分',
  `best` varchar(32) DEFAULT NULL COMMENT '最满意的服务',
  `recommend` varchar(8) DEFAULT NULL COMMENT '是否推荐',
  `suggest` varchar(255) DEFAULT NULL COMMENT '建议与意见',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '提交时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb3 COMMENT='服务评价表';

-- ----------------------------
-- Records of feedback
-- ----------------------------
BEGIN;
INSERT INTO `feedback` (`id`, `user_id`, `attitude`, `env`, `care`, `food`, `facility`, `safe`, `best`, `recommend`, `suggest`, `create_time`) VALUES (1, 1, 5, 5, 5, 5, 5, 5, '护理质量', '是', 'wu', '2025-07-05 20:04:25');
INSERT INTO `feedback` (`id`, `user_id`, `attitude`, `env`, `care`, `food`, `facility`, `safe`, `best`, `recommend`, `suggest`, `create_time`) VALUES (2, 1, 5, 5, 5, 5, 5, 5, '服务态度', '是', '无', '2025-07-05 20:07:15');
INSERT INTO `feedback` (`id`, `user_id`, `attitude`, `env`, `care`, `food`, `facility`, `safe`, `best`, `recommend`, `suggest`, `create_time`) VALUES (3, 1, 5, 5, 5, 5, 5, 5, '服务态度', '是', '无', '2025-07-05 20:09:02');
INSERT INTO `feedback` (`id`, `user_id`, `attitude`, `env`, `care`, `food`, `facility`, `safe`, `best`, `recommend`, `suggest`, `create_time`) VALUES (4, 1, 5, 5, 5, 5, 5, 5, '服务态度', '是', '95\n', '2025-07-05 20:09:35');
INSERT INTO `feedback` (`id`, `user_id`, `attitude`, `env`, `care`, `food`, `facility`, `safe`, `best`, `recommend`, `suggest`, `create_time`) VALUES (5, 1, 5, 5, 5, 5, 5, 5, '服务态度', '是', '无', '2025-07-05 20:12:46');
INSERT INTO `feedback` (`id`, `user_id`, `attitude`, `env`, `care`, `food`, `facility`, `safe`, `best`, `recommend`, `suggest`, `create_time`) VALUES (6, 1, 5, 5, 4, 4, 4, 4, '服务态度', '是', '9', '2025-07-05 20:14:21');
INSERT INTO `feedback` (`id`, `user_id`, `attitude`, `env`, `care`, `food`, `facility`, `safe`, `best`, `recommend`, `suggest`, `create_time`) VALUES (7, 1, 4, 4, 4, 4, 4, 4, '服务态度', '是', 'q', '2025-07-05 20:16:15');
COMMIT;

-- ----------------------------
-- Table structure for go_out
-- ----------------------------
DROP TABLE IF EXISTS `go_out`;
CREATE TABLE `go_out` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号记录',
  `event` varchar(50) DEFAULT NULL COMMENT '外出事件',
  `event_time` varchar(22) DEFAULT NULL COMMENT '日期',
  `back_time` varchar(22) DEFAULT NULL COMMENT '归来时间',
  `name` varchar(22) DEFAULT NULL COMMENT '姓名',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of go_out
-- ----------------------------
BEGIN;
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (1, '广场舞', '2021-04-07', '2021-04-07', '张三的妈');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (2, '广场舞', '2021-04-02', '2021-04-02', '李四的姥');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (4, '广场舞', '2021-04-12', '2021-04-12', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (5, '广场舞', '2021-04-11', '2021-04-11', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (6, '广场舞', '2021-04-10', '2021-04-10', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (7, '广场舞', '2021-04-09', '2021-04-09', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (10, '广场舞', '2021-04-01', '2021-04-01', '李太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (11, '广场舞', '2021-04-01', '2021-04-01', '雷浩的妈');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (12, '广场舞', '2021-04-02', '2021-04-02', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (13, '广场舞', '2021-04-03', '2021-04-03', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (14, '广场舞', '2021-04-04', '2021-04-04', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (15, '广场舞', '2021-04-05', '2021-04-05', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (16, '广场舞', '2021-04-06', '2021-04-06', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (17, '广场舞', '2021-04-14', '2021-04-14', '王太');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (19, '吃一大坨屎', '---', '---', '我不是很ok');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (20, '子琦吃粑粑', '2025-06-30 00:02:30', '2025-06-30 00:03:00', '张三的妈');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (21, '111', '2025-07-02 00:00:00', '2025-07-08 00:00:00', '王二的爹');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (22, '跳广场舞', '2025-07-10 17:38:40', '2025-07-10 22:00:00', 'young的');
INSERT INTO `go_out` (`id`, `event`, `event_time`, `back_time`, `name`) VALUES (23, '1', '2025-07-11 17:27:36', '2025-07-11 21:00:00', 'young的');
COMMIT;

-- ----------------------------
-- Table structure for health_intervention
-- ----------------------------
DROP TABLE IF EXISTS `health_intervention`;
CREATE TABLE `health_intervention` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '干预方案编号',
  `name` varchar(20) DEFAULT NULL COMMENT '老人姓名',
  `diet_suggestion` text COMMENT '饮食建议',
  `exercise_plan` text COMMENT '运动计划',
  `intervention_goal` varchar(255) DEFAULT NULL COMMENT '干预目标',
  `effectiveness_score` int DEFAULT '0' COMMENT '干预效果评分(0-100)',
  `adjustment_notes` text COMMENT '调整说明',
  `create_time` varchar(50) DEFAULT NULL COMMENT '创建时间',
  `update_time` varchar(50) DEFAULT NULL COMMENT '更新时间',
  `status` varchar(20) DEFAULT '进行中' COMMENT '状态：进行中、已完成、已暂停',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of health_intervention
-- ----------------------------
BEGIN;
INSERT INTO `health_intervention` (`id`, `name`, `diet_suggestion`, `exercise_plan`, `intervention_goal`, `effectiveness_score`, `adjustment_notes`, `create_time`, `update_time`, `status`) VALUES (2, '张三的妈', '增加蛋白质摄入，多食用鱼类、瘦肉。控制碳水化合物，少食甜食。', '每日轻度有氧运动20分钟，进行手部康复训练。', '改善心脏功能，控制心率', 80, '心率趋于稳定，效果良好', '2021-05-01', '2021-06-01', '进行中');
INSERT INTO `health_intervention` (`id`, `name`, `diet_suggestion`, `exercise_plan`, `intervention_goal`, `effectiveness_score`, `adjustment_notes`, `create_time`, `update_time`, `status`) VALUES (3, '李四的姥', '严格控制糖分摄入，多食用粗粮和绿叶蔬菜。定时监测血糖。', '每日餐后散步15分钟，进行血糖监测。', '控制血糖在正常范围', 60, '血糖控制仍需加强，调整饮食方案', '2021-05-01', '2021-06-01', '进行中');
INSERT INTO `health_intervention` (`id`, `name`, `diet_suggestion`, `exercise_plan`, `intervention_goal`, `effectiveness_score`, `adjustment_notes`, `create_time`, `update_time`, `status`) VALUES (4, '周松的爹', '严格控制糖分摄入，多食用粗粮和绿叶蔬菜。', '餐后进行轻度运动，定时监测血糖。', '控制血糖在正常范围；', 90, '系统自动生成的初始方案，请根据实际情况调整。', '2025-07-01 09:21:31', '2025-07-01 09:21:42', '进行中');
INSERT INTO `health_intervention` (`id`, `name`, `diet_suggestion`, `exercise_plan`, `intervention_goal`, `effectiveness_score`, `adjustment_notes`, `create_time`, `update_time`, `status`) VALUES (5, '我不是很ok。', '适当增加营养摄入，多食用富含蛋白质的食物。适当增加碳水化合物摄入，定时进餐。增加营养摄入，适当补充维生素。控制总热量摄入，增加蔬菜水果比例。', '进行适度运动，增强体质。避免空腹运动，运动前适当进食。进行适度有氧运动，增强心肺功能。增加有氧运动时间，每日至少30分钟。', '提高血压至正常范围；维持血糖稳定；改善心率至正常范围；减重至健康范围；', 95, '系统自动生成的初始方案，请根据实际情况调整。', '2025-07-08 00:56:44', '2025-07-08 00:56:59', '进行中');
INSERT INTO `health_intervention` (`id`, `name`, `diet_suggestion`, `exercise_plan`, `intervention_goal`, `effectiveness_score`, `adjustment_notes`, `create_time`, `update_time`, `status`) VALUES (11, '王二的爹', '适当增加营养摄入，多食用富含蛋白质的食物。低盐饮食，多食用富含钾的食物。', '进行适度运动，增强体质。进行降压运动，如慢走、游泳。', '提高血压至正常范围；稳定血压控制；', 75, '系统自动生成的初始方案，请根据实际情况调整。', '2025-07-11 18:04:37', '2025-07-11 18:04:46', '进行中');
COMMIT;

-- ----------------------------
-- Table structure for health_records
-- ----------------------------
DROP TABLE IF EXISTS `health_records`;
CREATE TABLE `health_records` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号记录',
  `name` varchar(20) DEFAULT NULL COMMENT '姓名',
  `sex` varchar(6) DEFAULT '男' COMMENT '性别',
  `born` varchar(50) DEFAULT NULL COMMENT '出生',
  `height` double DEFAULT NULL COMMENT '身高',
  `weight` double DEFAULT NULL COMMENT '体重',
  `blood_type` varchar(20) DEFAULT NULL COMMENT '血型',
  `allergy` varchar(20) DEFAULT NULL COMMENT '过敏',
  `heart_rate` double DEFAULT NULL COMMENT '心率 60～100次/分',
  `blood_pressure` double DEFAULT NULL COMMENT '血压 90～139mmHg',
  `blood_sugar` double DEFAULT NULL COMMENT '血糖 3.92～7.0mmol/L',
  `smoke` varbinary(6) DEFAULT '否' COMMENT '吸烟',
  `create_time` varchar(50) DEFAULT NULL COMMENT '更新时间',
  `blood_pevl` varchar(100) DEFAULT NULL,
  `blood_sevl` varchar(100) DEFAULT NULL,
  `heart_evl` varchar(100) DEFAULT NULL,
  `alle_evl` varchar(100) DEFAULT NULL,
  `smoke_evl` varchar(100) DEFAULT NULL,
  `advice` varchar(60) DEFAULT NULL,
  `bmi` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of health_records
-- ----------------------------
BEGIN;
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (1, '王二的爹', '男', '2020-02', 150.6, 53.2, 'O', '无', 67, 88, 6, 0xE698AF, '2025-07-02', '血压正常，为预防建议低盐低脂饮食，多吃蔬果补钙钾，多快走；控体重；规律作息；定期测血压，每年体检。', '血糖正常，均衡饮食，控精制糖，多蔬果；多运动；规律作息，避免熬夜；定期测血糖，关注血脂血压，每年体检防糖尿病。', '心率正常，建议不要熬夜与情绪波动；适度运动；低盐低脂饮食；定期测心率，每年体检。', '暂时无过敏源，有类似反应及时就医，以后检查出后及时更新', '远离二手烟环境，劝阻家人戒烟；宣传吸烟危害，保持室内通风；若接触烟雾后咳嗽、不适，及时检查呼吸道，维护自身健康。', '每日监测基础指标，少食多餐控盐糖，每周 150 分钟中等强度运动。', '体重正常，保持全谷物、瘦肉饮食，每日每公斤体重摄入 1.0~1.2g 蛋白质，每周 150 分钟有氧运动搭配力量训练。');
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (2, '张三的妈', '女', '2021-03', 155.5, 54.2, 'A', '无', 77, 139, 5.6, 0xE590A6, '2025-07-01', '高血压', '血糖正常', '心率正常', '无过敏源', '血压过高，吸烟可能导致心脑血管疾病，请减少吸烟', '', NULL);
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (3, '李四的姥', '女', '2021-01', 172.8, 44.2, 'B', '无', 88, 100, 6.4, 0xE590A6, '2021-05-01', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (4, '贺涵的爹', '男', '2020-12', 160, 48.6, 'O', '无', 102, 105, 5.9, 0xE590A6, '2021-05-01', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (5, '周松的爹', '男', '2021-05', 155.8, 66.5, 'A', '无', 87, 110, 8.6, 0xE590A6, '2021-05-01', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (6, '黄宇豪的妈', '女', '2020-04', 160, 100, 'O', '芒果', 0, 0, 2, 0xE698AF, '2021-05-01', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (7, '雷浩的妈', '女', '2021-05-01', 160.3, 55.3, 'O', '无', 66, 90, 123, 0xE698AF, '2021-06-04', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (8, '111', '男', '1950-02', 160, 75, 'A', '无', 89, 90, 5.5, 0xE698AF, '2025-06-26', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (9, '我不是很ok。', '女', '1', 1, 1, '1', '1', 1, 1, 1, 0xE590A6, '2025-06-27', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (18, '王五', '男', '1950-02', 160, 80, 'O', '草莓', 89, 90, 5.5, 0xE698AF, '2025-07-01', '血压正常', '血糖正常', '心率正常', '对草莓过敏，请勿食用或接触草莓', '请减少吸烟', '多减肥', NULL);
INSERT INTO `health_records` (`id`, `name`, `sex`, `born`, `height`, `weight`, `blood_type`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `smoke`, `create_time`, `blood_pevl`, `blood_sevl`, `heart_evl`, `alle_evl`, `smoke_evl`, `advice`, `bmi`) VALUES (19, 'young的', '女', '2005-11-07', 160.5, 50, 'O', '无', 74, 100, 6, 0xE590A6, '2025-07-08', '高血压,建议低盐饮食，多蔬果；多中等强度运动；遵医嘱服药，勿擅自停药；每日测血压；出现头痛、胸闷等及时就医。', '血糖正常，均衡饮食，控精制糖，多蔬果；多运动；规律作息，避免熬夜；定期测血糖，关注血脂血压，每年体检防糖尿病。', '心率正常，建议不要熬夜与情绪波动；适度运动；低盐低脂饮食；定期测心率，每年体检。', '暂时无过敏源，有类似反应及时就医，以后检查出后及时更新', '尽早戒烟，减少二手烟暴露；多吃蔬果补充维生素，定期查肺功能、心血管指标；出现咳嗽、胸闷及时就医。', '注意休息，多饮水，多吃膳食纤维丰富的食物', '体重正常，保持全谷物、瘦肉饮食，每日每公斤体重摄入 1.0~1.2g 蛋白质，每周 150 分钟有氧运动搭配力量训练。');
COMMIT;

-- ----------------------------
-- Table structure for high_risk
-- ----------------------------
DROP TABLE IF EXISTS `high_risk`;
CREATE TABLE `high_risk` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '档案编号',
  `name` varchar(22) DEFAULT NULL COMMENT '姓名',
  `tel` bigint DEFAULT NULL COMMENT '电话',
  `high_case` varchar(22) DEFAULT NULL COMMENT '病例',
  `sex` varchar(6) DEFAULT NULL,
  `born` varchar(50) DEFAULT NULL,
  `allergy` varchar(20) DEFAULT NULL,
  `heart_rate` double DEFAULT NULL,
  `blood_pressure` double DEFAULT NULL,
  `blood_sugar` double DEFAULT NULL,
  `symptoms` varchar(255) DEFAULT NULL COMMENT '当前症状',
  `temperature` varchar(20) DEFAULT NULL COMMENT '体温',
  `diagnosis` varchar(255) DEFAULT NULL COMMENT '初步诊断',
  `suggestion` varchar(255) DEFAULT NULL COMMENT '医生建议',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of high_risk
-- ----------------------------
BEGIN;
INSERT INTO `high_risk` (`id`, `name`, `tel`, `high_case`, `sex`, `born`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `symptoms`, `temperature`, `diagnosis`, `suggestion`, `remark`) VALUES (36, '王二的爹', 15696699394, '高血压,冠心病', '男', '5岁', '无', 88, 88, 6, '咳嗽,发热,乏力,头痛', '40', '初步判断为感染性疾病，伴有发热症状。', '多吃六味地黄丸', '我u成丢吃i u来滴水成冰葫芦的我给出');
INSERT INTO `high_risk` (`id`, `name`, `tel`, `high_case`, `sex`, `born`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `symptoms`, `temperature`, `diagnosis`, `suggestion`, `remark`) VALUES (37, 'young的', 13927990681, '高血压,冠心病', '女', '20岁', '无', 90, 100, 6, '咳嗽,发热', '38.5', '初步判断为感染性疾病，伴有发热症状。', '多吃六味地黄丸', '注意身体，多喝水，及时服用降压药');
INSERT INTO `high_risk` (`id`, `name`, `tel`, `high_case`, `sex`, `born`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `symptoms`, `temperature`, `diagnosis`, `suggestion`, `remark`) VALUES (39, 'young的', 13927990681, '高血压,冠心病', '女', '20岁', '无', 90, 100, 6, '头痛,乏力,胸闷', '38', '初步判断为心肺功能异常，建议进一步检查。', '1.心率偏快，平时需要带手环进行心率监测，有不适需立即到医院进行检查并服用相应药物；\n2.饭后及时服用降压药；\n3.注意日常多运动。', '警听医嘱。');
INSERT INTO `high_risk` (`id`, `name`, `tel`, `high_case`, `sex`, `born`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `symptoms`, `temperature`, `diagnosis`, `suggestion`, `remark`) VALUES (43, 'young的', 13927990681, '1', '女', '20岁', '1', 1, 100, 6, '1', '1', '1', '1', '1');
INSERT INTO `high_risk` (`id`, `name`, `tel`, `high_case`, `sex`, `born`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `symptoms`, `temperature`, `diagnosis`, `suggestion`, `remark`) VALUES (44, 'young的', 13927990681, '', '女', '20岁', '', NULL, 100, 6, '', '', '', '', '');
INSERT INTO `high_risk` (`id`, `name`, `tel`, `high_case`, `sex`, `born`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `symptoms`, `temperature`, `diagnosis`, `suggestion`, `remark`) VALUES (45, 'young的', 13927990681, '', '女', '20岁', '', NULL, 100, 6, '', '', '', '', '');
INSERT INTO `high_risk` (`id`, `name`, `tel`, `high_case`, `sex`, `born`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `symptoms`, `temperature`, `diagnosis`, `suggestion`, `remark`) VALUES (46, 'young的', 13927990681, '', '女', '20岁', '', NULL, 100, 6, '', '', '', '', '');
INSERT INTO `high_risk` (`id`, `name`, `tel`, `high_case`, `sex`, `born`, `allergy`, `heart_rate`, `blood_pressure`, `blood_sugar`, `symptoms`, `temperature`, `diagnosis`, `suggestion`, `remark`) VALUES (47, 'young的', 13927990681, '高血压,心律失常,冠心病', '女', '20岁', '无', 88, 100, 6, '咳嗽,发热,头痛', '38', '初步判断为感染性疾病，伴有发热症状。', '区', '无');
COMMIT;

-- ----------------------------
-- Table structure for medication
-- ----------------------------
DROP TABLE IF EXISTS `medication`;
CREATE TABLE `medication` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '药品编号',
  `medication` varchar(50) DEFAULT NULL COMMENT '药名',
  `create_time` date DEFAULT NULL COMMENT '生产时间',
  `expiration_time` date DEFAULT NULL COMMENT '过期时间',
  `cost` double DEFAULT NULL COMMENT '价格',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of medication
-- ----------------------------
BEGIN;
INSERT INTO `medication` (`id`, `medication`, `create_time`, `expiration_time`, `cost`) VALUES (1, '速效救心丸', '2021-01-05', '2021-12-01', 100);
INSERT INTO `medication` (`id`, `medication`, `create_time`, `expiration_time`, `cost`) VALUES (2, '止疼药', '2021-01-05', '2021-12-01', 50);
INSERT INTO `medication` (`id`, `medication`, `create_time`, `expiration_time`, `cost`) VALUES (3, '风寒止咳颗粒', '2021-01-05', '2021-12-01', 20.5);
INSERT INTO `medication` (`id`, `medication`, `create_time`, `expiration_time`, `cost`) VALUES (4, '阿莫西林胶囊', '2021-01-05', '2021-12-01', 50);
INSERT INTO `medication` (`id`, `medication`, `create_time`, `expiration_time`, `cost`) VALUES (5, '斯达舒', '2021-01-05', '2021-12-01', 23);
INSERT INTO `medication` (`id`, `medication`, `create_time`, `expiration_time`, `cost`) VALUES (6, '阿胶', '2021-01-05', '2021-12-01', 200);
COMMIT;

-- ----------------------------
-- Table structure for message
-- ----------------------------
DROP TABLE IF EXISTS `message`;
CREATE TABLE `message` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint DEFAULT NULL,
  `user_type` varchar(20) DEFAULT NULL,
  `title` varchar(100) DEFAULT NULL,
  `content` text,
  `is_read` tinyint DEFAULT '0',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `type` varchar(32) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of message
-- ----------------------------
BEGIN;
INSERT INTO `message` (`id`, `user_id`, `user_type`, `title`, `content`, `is_read`, `create_time`, `type`) VALUES (1, 1, 'admin', '新挂号预约', '您有新的挂号预约，请尽快处理！', 1, '2025-07-11 14:40:50', NULL);
INSERT INTO `message` (`id`, `user_id`, `user_type`, `title`, `content`, `is_read`, `create_time`, `type`) VALUES (2, 1, 'admin', '新挂号预约', '您有新的挂号预约，请尽快处理！', 1, '2025-07-11 16:44:24', NULL);
INSERT INTO `message` (`id`, `user_id`, `user_type`, `title`, `content`, `is_read`, `create_time`, `type`) VALUES (3, 1, 'admin', '新挂号预约', '您有新的挂号预约，请尽快处理！', 0, '2025-07-11 16:50:09', NULL);
INSERT INTO `message` (`id`, `user_id`, `user_type`, `title`, `content`, `is_read`, `create_time`, `type`) VALUES (4, 1, 'admin', '新挂号预约', '您有新的挂号预约，请尽快处理！', 0, '2025-07-11 16:52:41', NULL);
INSERT INTO `message` (`id`, `user_id`, `user_type`, `title`, `content`, `is_read`, `create_time`, `type`) VALUES (5, 12, 'user', '挂号预约已处理', '张三医生处理了您的挂号预约！', 0, '2025-07-11 16:53:16', NULL);
INSERT INTO `message` (`id`, `user_id`, `user_type`, `title`, `content`, `is_read`, `create_time`, `type`) VALUES (6, 1, 'admin', '新挂号预约', '您有新的挂号预约，请尽快处理！', 0, '2025-07-11 18:01:39', NULL);
INSERT INTO `message` (`id`, `user_id`, `user_type`, `title`, `content`, `is_read`, `create_time`, `type`) VALUES (7, 12, 'user', '挂号预约已处理', '张三医生处理了您的挂号预约！', 0, '2025-07-11 18:02:57', NULL);
INSERT INTO `message` (`id`, `user_id`, `user_type`, `title`, `content`, `is_read`, `create_time`, `type`) VALUES (8, 12, 'user', '挂号预约已处理', '张三医生处理了您的挂号预约！', 0, '2025-07-11 18:03:00', NULL);
COMMIT;

-- ----------------------------
-- Table structure for monthly_catering
-- ----------------------------
DROP TABLE IF EXISTS `monthly_catering`;
CREATE TABLE `monthly_catering` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `mon_name` varchar(20) DEFAULT NULL COMMENT '菜肴',
  `cost` int DEFAULT NULL COMMENT '费用',
  `mon_time` varchar(22) DEFAULT NULL COMMENT '日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=119 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of monthly_catering
-- ----------------------------
BEGIN;
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (1, '酸菜鱼', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (3, '清蒸鱼', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (4, '水煮肉片', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (5, '小炒肉', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (6, '蒜苗回锅肉', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (7, '土豆肉丝', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (8, '炒白菜', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (10, '东坡肉', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (11, '尖椒肉丝', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (12, '烤肉', 88, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (13, '炒黄瓜', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (14, '烤肉', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (15, '烤肉', 66, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (16, '燕麦粥', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (17, '鸡蛋羹', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (18, '清炒西兰花', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (19, '番茄炒蛋', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (20, '蒸南瓜', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (21, '红烧豆腐', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (22, '小米粥', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (23, '水煮青菜', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (24, '玉米排骨汤', 15, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (25, '蒸鲈鱼', 18, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (26, '紫菜蛋花汤', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (27, '凉拌苦瓜', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (28, '红烧茄子', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (29, '蒸鸡胸肉', 15, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (30, '炒三丝', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (31, '木耳炒肉', 12, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (32, '冬瓜虾仁汤', 15, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (33, '蒸南瓜', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (34, '炒菠菜', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (35, '牛奶', 5, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (36, '全麦面包', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (37, '水果沙拉', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (38, '红枣银耳羹', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (39, '蒸玉米', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (43, '玉米粥', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (44, '南瓜粥', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (45, '豆浆', 5, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (46, '花卷', 5, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (47, '小笼包', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (48, '鸡蛋三明治', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (49, '牛肉面', 12, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (50, '青菜肉丝面', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (51, '虾仁炒饭', 12, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (52, '什锦炒饭', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (53, '红烧排骨', 18, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (54, '宫保鸡丁', 12, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (55, '鱼香肉丝', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (56, '麻婆豆腐', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (57, '西红柿炖牛腩', 16, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (58, '糖醋里脊', 12, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (59, '蒜蓉西兰花', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (60, '清炒油麦菜', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (61, '凉拌海带丝', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (62, '蒜泥黄瓜', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (63, '红烧鸡翅', 15, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (64, '香菇滑鸡', 13, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (65, '土豆炖牛肉', 15, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (66, '红烧狮子头', 14, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (67, '蒸蛋', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (68, '三色蛋', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (69, '紫薯粥', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (70, '玉米烙', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (71, '炒四季豆', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (72, '蒜蓉生菜', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (73, '西兰花炒虾仁', 14, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (74, '红烧鲫鱼', 15, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (75, '香煎带鱼', 14, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (76, '葱油拌面', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (77, '豆腐脑', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (78, '小米南瓜粥', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (79, '芹菜炒香干', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (80, '蒜香排骨', 15, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (81, '红烧茄子', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (82, '炒苦瓜', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (83, '蒸鲈鱼', 16, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (84, '香菇青菜', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (85, '红烧牛腩', 18, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (86, '番茄豆腐汤', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (87, '鸡丝粥', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (88, '蛋花玉米羹', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (89, '炒三丁', 9, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (90, '蒜蓉娃娃菜', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (91, '紫菜虾皮汤', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (92, '番茄蛋汤', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (93, '冬瓜排骨汤', 12, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (94, '萝卜牛腩汤', 15, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (95, '菌菇鸡汤', 12, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (96, '山药排骨汤', 13, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (97, '海带豆腐汤', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (98, '西湖牛肉羹', 10, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (99, '菠菜豆腐汤', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (100, '莲藕排骨汤', 13, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (101, '黄豆猪蹄汤', 14, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (102, '鸡茸玉米羹', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (103, '丝瓜蛋汤', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (104, '皮蛋瘦肉粥', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (105, '豆沙包', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (106, '葱油花卷', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (107, '芝麻烧饼', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (108, '鸡蛋灌饼', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (109, '豆腐脑', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (110, '南瓜小米粥', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (111, '红枣枸杞粥', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (112, '牛奶燕麦片', 7, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (113, '玉米发糕', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (114, '蛋挞', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (115, '三明治', 8, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (116, '小葱拌豆腐', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (117, '蒸玉米棒', 6, '2025-07');
INSERT INTO `monthly_catering` (`id`, `mon_name`, `cost`, `mon_time`) VALUES (118, '花生豆浆', 6, '2025-07');
COMMIT;

-- ----------------------------
-- Table structure for nurse_consult
-- ----------------------------
DROP TABLE IF EXISTS `nurse_consult`;
CREATE TABLE `nurse_consult` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nurse_id` int NOT NULL,
  `user_id` int NOT NULL,
  `create_time` datetime NOT NULL,
  `content` text COMMENT '咨询内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of nurse_consult
-- ----------------------------
BEGIN;
INSERT INTO `nurse_consult` (`id`, `nurse_id`, `user_id`, `create_time`, `content`) VALUES (1, 2, 1, '2025-06-29 11:38:05', '你好');
COMMIT;

-- ----------------------------
-- Table structure for nurse_info
-- ----------------------------
DROP TABLE IF EXISTS `nurse_info`;
CREATE TABLE `nurse_info` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `age` int DEFAULT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `experience` int DEFAULT NULL,
  `rating` float DEFAULT NULL,
  `reviewcount` int DEFAULT NULL,
  `price` int DEFAULT NULL,
  `status` varchar(10) DEFAULT NULL,
  `tags` varchar(255) DEFAULT NULL,
  `certificates` varchar(255) DEFAULT NULL,
  `description` text,
  `contact` varchar(50) DEFAULT NULL,
  `detail` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of nurse_info
-- ----------------------------
BEGIN;
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (1, '李玉珍', 35, '女', 8, 4.9, 128, 6000, '工作中', '老年护理,康复训练,中风护理', '护士资格证,养老护理员证', '从事护理工作8年，擅长老年人护理和康复训练，有丰富的中风病人护理经验。', '13800000001', '详细介绍：李玉珍，性格温和，责任心强，服务态度好，深受老人和家属好评。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (2, '王建国', 42, '男', 10, 4.8, 156, 6500, '工作中', '术后护理,康复护理,生活照料', '养老护理员证,康复师证书', '具有10年护理经验，专注于术后康复和日常生活照料，耐心细致。', '13800000002', '详细介绍：王建国，工作认真负责，沟通能力强，能为老人提供全方位护理服务。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (3, '张丽华', 38, '女', 6, 4.7, 92, 5800, '休息中', '失智照护,心理疏导,饮食照料', '养老护理员证', '擅长与老年人沟通，具有心理咨询师资格，特别适合需要心理疏导的老人。', '13800000003', '详细介绍：张丽华，善于倾听，乐观开朗，能为老人带来温暖和关怀。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (4, '陈志强', 45, '男', 12, 4.9, 205, 7000, '工作中', '重症护理,康复训练,中医康复', '护士资格证,康复师证书,养老护理员证', '有医院重症监护室工作经验，擅长高难度护理，掌握中医康复技能。', '13800000004', '详细介绍：陈志强，专业能力强，经验丰富，能处理各种突发状况。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (5, '刘德明', 40, '男', 15, 4.6, 88, 6200, '工作中', '康复护理,心理疏导', '护士资格证', '擅长心理疏导和康复护理，经验丰富。', '13800000005', '详细介绍：刘德明，经验丰富，擅长照顾行动不便的老人。\r\n他性格沉稳，做事细致，深受家属信赖。\r\n详细介绍：刘德明，经验丰富，擅长照顾行动不便的老人。\r\n他性格沉稳，做事细致，深受家属信赖。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (6, '赵秀英', 36, '女', 12, 4.8, 110, 6300, '工作中', '生活照料,康复训练', '养老护理员证', '有丰富的生活照料和康复训练经验。', '13800000006', '详细介绍：赵秀英，耐心细致，特别擅长与失智老人沟通。\r\n她工作认真负责，常常主动加班照顾病人。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (7, '孙志远', 39, '男', 14, 4.7, 95, 6400, '工作中', '重症护理,康复训练', '护士资格证,康复师证书', '擅长重症护理和康复训练。', '13800000007', '详细介绍：孙志远，年轻有活力，学习能力强，适应各种护理环境。\r\n他善于观察，能及时发现老人的身体变化。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (8, '杨桂芳', 34, '女', 10, 4.5, 70, 6000, '休息中', '心理疏导,生活照料', '养老护理员证', '心理疏导能力强，生活照料细致。', '13800000008', '详细介绍：杨桂芳，温柔体贴，擅长心理疏导和情绪安抚。\r\n她在护理岗位上已有十余年，经验丰富。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (9, '吴俊杰', 41, '男', 16, 4.9, 130, 7000, '工作中', '康复训练,生活照料', '护士资格证', '康复训练经验丰富，服务态度好。', '13800000009', '详细介绍：吴俊杰，体力好，能胜任较重的护理工作。\r\n他为人诚恳，乐于与老人交流，深受欢迎。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (10, '李秀兰', 37, '女', 13, 4.8, 120, 6500, '工作中', '康复训练,心理疏导', '护士资格证', '康复训练和心理疏导经验丰富。', '13800000010', '详细介绍：李秀兰，做事干净利落，注重卫生和细节。\r\n她对待老人像家人一样，充满爱心和耐心。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (11, '王大伟', 43, '男', 18, 4.7, 140, 7200, '工作中', '重症护理,生活照料', '护士资格证', '重症护理经验丰富，责任心强。', '13800000011', '详细介绍：王大伟，性格开朗，善于调动老人情绪。\r\n他有一定的康复护理经验，能协助进行基础训练。');
INSERT INTO `nurse_info` (`id`, `name`, `age`, `gender`, `experience`, `rating`, `reviewcount`, `price`, `status`, `tags`, `certificates`, `description`, `contact`, `detail`) VALUES (12, '陈美丽', 35, '女', 11, 4.6, 100, 6100, '休息中', '生活照料,康复训练', '养老护理员证', '生活照料细致，康复训练能力强。', '13800000012', '详细介绍：陈美丽，细心周到，擅长照顾长期卧床的病人。\r\n她工作稳定，责任心强，是团队中的骨干力量。');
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
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (5, '刘德明', '工作中', '1号楼', 65, '2024-03-20 10:40:00', '{\"tasks\": [{\"desc\": \"巡视各房间，查看老人状况\", \"name\": \"晨间巡视\", \"time\": \"07:00-08:00\", \"status\": \"已完成\", \"location\": \"1号楼各房间\"}, {\"desc\": \"带领老人做康复操\", \"name\": \"康复训练\", \"time\": \"09:00-10:30\", \"status\": \"进行中\", \"location\": \"康复训练室\"}, {\"desc\": \"测量老人健康指标\", \"name\": \"健康监测\", \"time\": \"11:00-12:00\", \"status\": \"未开始\", \"location\": \"1号楼医务室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (6, '赵秀英', '工作中', '休息室', 70, '2024-03-20 10:20:00', '{\"tasks\": [{\"desc\": \"协助老人洗漱、穿衣\", \"name\": \"生活照料\", \"time\": \"07:30-08:30\", \"status\": \"已完成\", \"location\": \"休息室\"}, {\"desc\": \"带领老人做康复训练\", \"name\": \"康复训练\", \"time\": \"09:00-10:00\", \"status\": \"进行中\", \"location\": \"康复训练室\"}, {\"desc\": \"讲解健康知识\", \"name\": \"健康宣教\", \"time\": \"10:30-11:00\", \"status\": \"未开始\", \"location\": \"休息室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (7, '孙志远', '工作中', '2号楼', 55, '2024-03-20 10:45:00', '{\"tasks\": [{\"desc\": \"为老人进行晨间护理\", \"name\": \"晨间护理\", \"time\": \"07:00-08:00\", \"status\": \"已完成\", \"location\": \"2号楼\"}, {\"desc\": \"带领老人做康复训练\", \"name\": \"康复训练\", \"time\": \"09:00-10:00\", \"status\": \"进行中\", \"location\": \"康复训练室\"}, {\"desc\": \"测量健康指标\", \"name\": \"健康监测\", \"time\": \"10:30-11:00\", \"status\": \"未开始\", \"location\": \"2号楼医务室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (8, '杨桂芳', '休息中', '康复中心', 85, '2024-03-20 10:50:00', '{\"tasks\": [{\"desc\": \"带领老人做康复训练\", \"name\": \"康复训练\", \"time\": \"08:00-09:00\", \"status\": \"已完成\", \"location\": \"康复中心\"}, {\"desc\": \"讲解健康知识\", \"name\": \"健康宣教\", \"time\": \"09:30-10:30\", \"status\": \"进行中\", \"location\": \"康复中心活动室\"}, {\"desc\": \"协助老人午餐\", \"name\": \"午间护理\", \"time\": \"11:00-12:00\", \"status\": \"未开始\", \"location\": \"康复中心食堂\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (9, '吴俊杰', '工作中', '4号楼3层', 90, '2024-03-20 10:55:00', '{\"tasks\": [{\"desc\": \"巡视各房间\", \"name\": \"晨间巡视\", \"time\": \"07:00-08:00\", \"status\": \"已完成\", \"location\": \"4号楼3层\"}, {\"desc\": \"带领老人做康复操\", \"name\": \"康复训练\", \"time\": \"08:30-09:30\", \"status\": \"已完成\", \"location\": \"康复训练室\"}, {\"desc\": \"测量健康指标\", \"name\": \"健康监测\", \"time\": \"10:00-11:00\", \"status\": \"进行中\", \"location\": \"4号楼医务室\"}, {\"desc\": \"讲解健康知识\", \"name\": \"健康宣教\", \"time\": \"11:30-12:00\", \"status\": \"未开始\", \"location\": \"4号楼活动室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (10, '李秀兰', '工作中', '康复中心2楼', 65, '2024-03-20 10:40:00', '{\"tasks\": [{\"desc\": \"为老人进行晨间护理，包括洗漱、穿衣等\", \"name\": \"晨间护理\", \"time\": \"07:00-08:00\", \"status\": \"已完成\", \"location\": \"康复中心2楼201室\"}, {\"desc\": \"带领老人做康复操\", \"name\": \"康复训练\", \"time\": \"09:00-10:30\", \"status\": \"进行中\", \"location\": \"康复训练室\"}, {\"desc\": \"测量老人健康指标\", \"name\": \"健康监测\", \"time\": \"11:00-12:00\", \"status\": \"未开始\", \"location\": \"康复中心医务室\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (11, '王大伟', '工作中', '1号楼护理区', 80, '2024-03-20 10:50:00', '{\"tasks\": [{\"desc\": \"为重症老人进行翻身、拍背等护理\", \"name\": \"重症护理\", \"time\": \"06:30-08:00\", \"status\": \"已完成\", \"location\": \"1号楼护理区\"}, {\"desc\": \"协助老人洗漱、穿衣、进餐\", \"name\": \"生活照料\", \"time\": \"08:30-09:30\", \"status\": \"已完成\", \"location\": \"1号楼食堂\"}, {\"desc\": \"为老人讲解健康知识\", \"name\": \"健康宣教\", \"time\": \"10:00-11:00\", \"status\": \"进行中\", \"location\": \"1号楼活动室\"}, {\"desc\": \"协助老人午餐、午休护理\", \"name\": \"午间护理\", \"time\": \"11:30-12:30\", \"status\": \"未开始\", \"location\": \"1号楼餐厅\"}]}');
INSERT INTO `nurse_track` (`id`, `name`, `status`, `location`, `progress`, `update_time`, `detail`) VALUES (12, '陈美丽', '休息中', '4号楼休息区', 55, '2024-03-20 10:55:00', '{\"tasks\": [{\"desc\": \"与老人谈心，进行心理疏导\", \"name\": \"心理疏导\", \"time\": \"08:00-09:00\", \"status\": \"已完成\", \"location\": \"4号楼心理咨询室\"}, {\"desc\": \"协助老人洗漱、穿衣\", \"name\": \"生活照料\", \"time\": \"09:30-10:30\", \"status\": \"进行中\", \"location\": \"4号楼休息区\"}, {\"desc\": \"测量健康指标\", \"name\": \"健康监测\", \"time\": \"11:00-12:00\", \"status\": \"未开始\", \"location\": \"4号楼医务室\"}]}');
COMMIT;

-- ----------------------------
-- Table structure for nursing
-- ----------------------------
DROP TABLE IF EXISTS `nursing`;
CREATE TABLE `nursing` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `nurse_rank` varchar(20) DEFAULT NULL COMMENT '等级',
  `cost` int DEFAULT NULL COMMENT '费用',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of nursing
-- ----------------------------
BEGIN;
INSERT INTO `nursing` (`id`, `nurse_rank`, `cost`) VALUES (1, '普通', 1000);
INSERT INTO `nursing` (`id`, `nurse_rank`, `cost`) VALUES (2, '初级', 2000);
INSERT INTO `nursing` (`id`, `nurse_rank`, `cost`) VALUES (3, '中级', 3000);
INSERT INTO `nursing` (`id`, `nurse_rank`, `cost`) VALUES (4, '高级', 4000);
INSERT INTO `nursing` (`id`, `nurse_rank`, `cost`) VALUES (5, '特级', 5000);
COMMIT;

-- ----------------------------
-- Table structure for older_info
-- ----------------------------
DROP TABLE IF EXISTS `older_info`;
CREATE TABLE `older_info` (
  `older_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `older_name` varchar(20) DEFAULT NULL COMMENT '姓名',
  `older_sex` varchar(6) DEFAULT '男' COMMENT '性别',
  `older_tel` bigint NOT NULL COMMENT '电话',
  `older_addr` varchar(50) DEFAULT NULL COMMENT '住址',
  `older_idcard` varchar(22) DEFAULT NULL COMMENT '身份证号码',
  `in_time` varchar(50) DEFAULT NULL COMMENT '入住时间',
  `out_time` varchar(50) DEFAULT '---' COMMENT '出院时间',
  PRIMARY KEY (`older_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of older_info
-- ----------------------------
BEGIN;
INSERT INTO `older_info` (`older_id`, `older_name`, `older_sex`, `older_tel`, `older_addr`, `older_idcard`, `in_time`, `out_time`) VALUES (1, '王二的爹', '男', 1236549874, '四川省南充市顺庆区油缘路30号', '510723197711524697', '2021-05-01', '---');
INSERT INTO `older_info` (`older_id`, `older_name`, `older_sex`, `older_tel`, `older_addr`, `older_idcard`, `in_time`, `out_time`) VALUES (2, '张三的妈', '女', 1236549874, '四川省南充市顺庆区油缘路30号', '510723197711524697', '2021-05-01', '---');
INSERT INTO `older_info` (`older_id`, `older_name`, `older_sex`, `older_tel`, `older_addr`, `older_idcard`, `in_time`, `out_time`) VALUES (3, '李四的姥', '女', 1236549874, '四川省南充市顺庆区油缘路30号', '510723197711524697', '2021-05-01', '---');
INSERT INTO `older_info` (`older_id`, `older_name`, `older_sex`, `older_tel`, `older_addr`, `older_idcard`, `in_time`, `out_time`) VALUES (4, '贺涵的爹', '男', 1236549874, '四川省南充市顺庆区油缘路30号', '510723197711524697', '2021-05-01', '---');
INSERT INTO `older_info` (`older_id`, `older_name`, `older_sex`, `older_tel`, `older_addr`, `older_idcard`, `in_time`, `out_time`) VALUES (5, '周松的爹', '男', 1236549874, '四川省南充市顺庆区油缘路30号', '510723197711524697', '2021-05-01', '---');
INSERT INTO `older_info` (`older_id`, `older_name`, `older_sex`, `older_tel`, `older_addr`, `older_idcard`, `in_time`, `out_time`) VALUES (6, '黄宇豪的妈', '女', 1236549874, '四川省南充市顺庆区油缘路30号', '510723197711524697', '2021-05-01', '---');
INSERT INTO `older_info` (`older_id`, `older_name`, `older_sex`, `older_tel`, `older_addr`, `older_idcard`, `in_time`, `out_time`) VALUES (7, '雷浩的妈', '女', 1236549874, '四川省南充市顺庆区油缘路30号', '510723197711524697', '2021-05-01', '---');
INSERT INTO `older_info` (`older_id`, `older_name`, `older_sex`, `older_tel`, `older_addr`, `older_idcard`, `in_time`, `out_time`) VALUES (8, '我不是很ok', '女', 123456789, '厕所', '1234567890-', '2025-06-26', '2025-06-26');
COMMIT;

-- ----------------------------
-- Table structure for root_info
-- ----------------------------
DROP TABLE IF EXISTS `root_info`;
CREATE TABLE `root_info` (
  `id` smallint NOT NULL AUTO_INCREMENT COMMENT '超级管理员',
  `name` varchar(10) DEFAULT NULL COMMENT '登录名',
  `pwd` varchar(20) DEFAULT NULL COMMENT '密码',
  `nick_name` varchar(20) DEFAULT NULL COMMENT '绰号',
  `power` smallint DEFAULT '0' COMMENT '权限',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of root_info
-- ----------------------------
BEGIN;
INSERT INTO `root_info` (`id`, `name`, `pwd`, `nick_name`, `power`) VALUES (1, 'root', '123', '超级管理员', 0);
COMMIT;

-- ----------------------------
-- Table structure for usr_info
-- ----------------------------
DROP TABLE IF EXISTS `usr_info`;
CREATE TABLE `usr_info` (
  `usr_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `usr_login` varchar(22) DEFAULT NULL COMMENT '登录名',
  `usr_name` varchar(22) DEFAULT NULL COMMENT '用户名',
  `usr_sex` varchar(6) DEFAULT '男' COMMENT '性别',
  `usr_pwd` varchar(22) NOT NULL DEFAULT '123' COMMENT '登录密码',
  `usr_tel` bigint DEFAULT NULL COMMENT '电话',
  `older_name` varchar(22) DEFAULT NULL COMMENT '家属',
  `usr_addr` varchar(22) DEFAULT NULL COMMENT '地址',
  `admin_id` bigint DEFAULT NULL COMMENT '创建者id',
  `power` smallint DEFAULT '2' COMMENT '权限',
  PRIMARY KEY (`usr_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of usr_info
-- ----------------------------
BEGIN;
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (1, 'wanger', '王二', '男', '123', 15696699394, '王二的爹', '四川省南充市幸福村', 1, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (2, 'zhangsan', '张三', '男', '123456', 15696699394, '张三的妈', '四川省南充市幸福村', 1, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (3, 'lisi', '李四', '男', '123', 15696699394, '李四的姥', '四川省南充市幸福村', 1, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (4, 'hehan', '贺涵', '男', '123', 15696699394, '贺涵的爹', '四川省南充市幸福村', 1, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (5, 'zhousong', '周松', '男', '123', 15696699394, '周松的爹', '四川省南充市幸福村', 1, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (6, 'huangyuhao', '黄宇豪', '男', '123', 15696699394, '黄宇豪的妈', '四川省南充市幸福村', 1, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (7, 'leihao', '雷浩', '男', '123', 15696699394, '雷浩的妈', '四川省南充市幸福村', 1, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (8, '大郎', '123', '男', '123', 18252369745, '二郎', '住址', NULL, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (10, 'lina', 'lina', '女', '123', 13927990682, '我不是很ok。', '厕所', NULL, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (11, '123', '王一', '男', '123', 16681300880, '王五', '四海', NULL, 2);
INSERT INTO `usr_info` (`usr_id`, `usr_login`, `usr_name`, `usr_sex`, `usr_pwd`, `usr_tel`, `older_name`, `usr_addr`, `admin_id`, `power`) VALUES (12, 'young', 'young', '女', '123', 13927990681, 'young的', '中南大学', NULL, 2);
COMMIT;

-- ----------------------------
-- Table structure for visitor
-- ----------------------------
DROP TABLE IF EXISTS `visitor`;
CREATE TABLE `visitor` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(20) DEFAULT NULL COMMENT '访客姓名',
  `target` varchar(20) DEFAULT NULL COMMENT '访问对象',
  `vi_time` varchar(20) DEFAULT NULL COMMENT '日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of visitor
-- ----------------------------
BEGIN;
INSERT INTO `visitor` (`id`, `name`, `target`, `vi_time`) VALUES (1, '王二', '王二的爹', '2021-05-01');
INSERT INTO `visitor` (`id`, `name`, `target`, `vi_time`) VALUES (2, '李四', '李四的爹', '2021-05-01');
INSERT INTO `visitor` (`id`, `name`, `target`, `vi_time`) VALUES (3, '隔壁老王', '张三的妈', '2021-05-01');
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
