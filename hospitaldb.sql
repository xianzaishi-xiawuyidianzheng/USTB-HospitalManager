/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80011
 Source Host           : localhost:3306
 Source Schema         : hospitaldb

 Target Server Type    : MySQL
 Target Server Version : 80011
 File Encoding         : 65001

 Date: 18/07/2025 03:41:03
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admins
-- ----------------------------
DROP TABLE IF EXISTS `admins`;
CREATE TABLE `admins`  (
  `admin_id` int(11) NOT NULL COMMENT '管理员的唯一标识符',
  `username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '管理员的用户名',
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '管理员的密码',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '管理员的真实姓名',
  `avatar` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '管理员的头像路径或图片名',
  `phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '管理员的电话号码',
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '管理员的电子邮箱',
  PRIMARY KEY (`admin_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '这是管理员信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of admins
-- ----------------------------
INSERT INTO `admins` VALUES (1, 'admin', '12345', '刘磊', 'avatar_admin1.jpg', '13512345678', 'admin@example.com');
INSERT INTO `admins` VALUES (2, 'chenmei12', 'Chen7890', '陈梅', 'avatar_admin2.jpg', '13623456789', 'chenmei@example.com');
INSERT INTO `admins` VALUES (3, 'wangyang23', 'Wang5678', '王洋', 'avatar_admin3.jpg', '13734567890', 'wangyang@example.com');

-- ----------------------------
-- Table structure for announcement
-- ----------------------------
DROP TABLE IF EXISTS `announcement`;
CREATE TABLE `announcement`  (
  `announcement_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '公告的唯一编号',
  `title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '公告标题',
  `imgurl` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '公告内容',
  `creation_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '公告创建时间',
  `creator` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '公告创建人',
  PRIMARY KEY (`announcement_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '公告信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of announcement
-- ----------------------------
INSERT INTO `announcement` VALUES (2, '心内科最新进展', 'upload/202407131fdb4b141c2e4b588463f082ad631d82.jpg', '心内科最新进展', '2024-07-13 13:32:48', '1');
INSERT INTO `announcement` VALUES (4, 'test', 'upload/20250624fc407228e7f741dd81601aefc4781545.jpg', 'test', '2025-06-24 10:18:47', '1');
INSERT INTO `announcement` VALUES (6, '门诊时间调整通知', NULL, '因国庆假期安排，本院门诊时间将于10月1日至10月3日进行调整：\n1. 内科、外科、儿科正常开放（8:00-17:30）\n2. 专科门诊暂停服务\n3. 急诊24小时开放\n10月4日起恢复正常门诊安排，请各位患者合理安排就诊时间。', '2023-10-15 00:00:00', '院办公室');
INSERT INTO `announcement` VALUES (7, '新引进医疗设备公告', NULL, '我院最新引进的西门子3.0T磁共振成像系统（MRI）已正式投入使用。\n设备优势：\n- 扫描速度提升40%\n- 图像分辨率提高30%\n- 检查舒适度大幅提升\n适用于神经系统、骨关节系统、心血管系统等多种疾病的精准诊断。\n有需要的患者可到放射科预约检查。', '2023-10-10 00:00:00', '设备科');
INSERT INTO `announcement` VALUES (8, '秋季健康讲座通知', NULL, '为普及健康知识，提高市民健康素养，我院将于10月20日（周五）下午2:30在门诊楼5楼报告厅举办秋季健康讲座。\n主题：秋冬季节呼吸道疾病预防与保健\n主讲人：呼吸内科主任王教授\n内容涵盖：\n1. 常见呼吸道疾病的预防\n2. 免疫力提升方法\n3. 家庭护理要点\n本次讲座免费开放，欢迎广大市民朋友参加。', '2023-10-05 00:00:00', '健康教育部');
INSERT INTO `announcement` VALUES (9, '医保系统升级通知', NULL, '为提供更优质的医保服务，我院医保结算系统将于10月8日（周日）00:00至06:00进行升级维护。\n在此期间：\n1. 医保实时结算功能暂停\n2. 自费患者正常就诊\n3. 急诊患者先自费结算，待系统恢复后凭票据办理医保结算\n系统升级后，将支持电子医保凭证全流程使用，并新增跨省异地就医实时结算功能。', '2023-09-28 00:00:00', '财务科');
INSERT INTO `announcement` VALUES (10, '专家门诊新增通知', NULL, '为满足患者需求，我院自10月1日起新增以下专家门诊：\n- 神经内科：李主任（每周三上午）\n- 内分泌科：张主任（每周一、四下午）\n- 骨科：赵主任（每周二全天）\n专家门诊实行预约制，请通过以下方式预约：\n1. 医院官方微信公众号\n2. 门诊大厅自助挂号机\n预约电话：xxx-xxxx-xxxx', '2023-09-20 00:00:00', '门诊部');
INSERT INTO `announcement` VALUES (11, '疫情防控温馨提示', NULL, '根据当前疫情防控要求，请来院就诊患者及家属注意：\n1. 进入院区需全程佩戴口罩\n2. 配合体温检测和健康码查验\n3. 发热患者请直接到发热门诊就诊\n4. 排队时保持1米以上距离\n5. 建议提前预约就诊，减少等候时间\n我院已全面做好环境消杀工作，严格执行院感防控措施，保障患者安全就医。', '2023-09-15 00:00:00', '院感科');

-- ----------------------------
-- Table structure for appointments
-- ----------------------------
DROP TABLE IF EXISTS `appointments`;
CREATE TABLE `appointments`  (
  `appointment_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '预约编号',
  `patient_id` int(11) NULL DEFAULT NULL COMMENT '患者编号',
  `doctor_id` int(11) NULL DEFAULT NULL COMMENT '医生编号',
  `appointment_date` date NULL DEFAULT NULL COMMENT '预约的日期',
  `appointment_time` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '预约的具体时间',
  `status` enum('booked','completed','cancelled') CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'booked' COMMENT '已预订、已完成或已取消',
  `createtime` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`appointment_id`) USING BTREE,
  INDEX `patient_id`(`patient_id`) USING BTREE,
  INDEX `doctor_id`(`doctor_id`) USING BTREE,
  CONSTRAINT `appointments_ibfk_1` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `appointments_ibfk_2` FOREIGN KEY (`doctor_id`) REFERENCES `doctors` (`doctor_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 25 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of appointments
-- ----------------------------
INSERT INTO `appointments` VALUES (1, 1, 1, '2025-07-17', '上午', 'booked', NULL);
INSERT INTO `appointments` VALUES (2, 2, 2, '2025-07-18', '上午', 'booked', NULL);
INSERT INTO `appointments` VALUES (3, 3, 1, '2025-07-18', '下午', 'cancelled', NULL);
INSERT INTO `appointments` VALUES (4, 7, 1, '2025-07-18', '上午', 'completed', NULL);
INSERT INTO `appointments` VALUES (5, 6, 1, '2025-07-18', '上午', 'completed', NULL);
INSERT INTO `appointments` VALUES (6, 8, 3, '2025-07-18', '下午', 'booked', NULL);
INSERT INTO `appointments` VALUES (7, 8, 1, '2025-07-18', '上午', 'booked', NULL);
INSERT INTO `appointments` VALUES (8, 8, 2, '2025-07-18', '下午', 'booked', NULL);
INSERT INTO `appointments` VALUES (9, 10, 1, '2025-07-18', '上午', 'booked', NULL);
INSERT INTO `appointments` VALUES (10, 10, 1, '2025-07-18', '上午', 'booked', NULL);
INSERT INTO `appointments` VALUES (11, 3, 1, '2025-07-18', '下午', 'booked', NULL);
INSERT INTO `appointments` VALUES (12, 3, 19, '2025-07-18', '上午', 'completed', NULL);
INSERT INTO `appointments` VALUES (13, 3, 19, '2025-07-18', '下午', 'booked', NULL);
INSERT INTO `appointments` VALUES (14, 3, 2, '2025-07-18', '上午', 'booked', NULL);
INSERT INTO `appointments` VALUES (15, 3, 19, '2025-07-18', '下午', 'booked', '2024-07-15 15:57:16');
INSERT INTO `appointments` VALUES (16, 3, 2, '2025-07-18', '上午', 'booked', '2024-07-15 16:03:48');
INSERT INTO `appointments` VALUES (17, 3, 1, '2025-07-18', '上午', 'booked', '2024-09-30 11:35:56');
INSERT INTO `appointments` VALUES (18, 11, 1, '2025-07-18', '下午', 'completed', '2025-07-17 14:37:46');
INSERT INTO `appointments` VALUES (19, 11, 1, '2025-07-18', '下午', 'completed', '2025-07-17 14:40:17');
INSERT INTO `appointments` VALUES (20, 11, 1, '2025-07-18', '下午', 'completed', '2025-07-17 15:18:14');
INSERT INTO `appointments` VALUES (21, 11, 1, '2025-07-18', '下午', 'cancelled', '2025-07-17 15:47:32');
INSERT INTO `appointments` VALUES (22, 11, 1, '2025-07-18', '下午', 'booked', '2025-07-17 16:16:42');
INSERT INTO `appointments` VALUES (23, 11, 1, '2025-07-18', '下午', 'booked', '2025-07-17 16:18:03');
INSERT INTO `appointments` VALUES (24, 11, 1, '2025-07-18', '下午', 'booked', '2025-07-17 16:28:12');
INSERT INTO `appointments` VALUES (25, 12, 1, '2025-07-18', '上午', 'cancelled', '2025-07-17 19:53:44');
INSERT INTO `appointments` VALUES (26, 12, 1, '2025-07-18', '上午', 'cancelled', '2025-07-17 20:40:49');
INSERT INTO `appointments` VALUES (27, 12, 1, '2025-07-18', '上午', 'booked', '2025-07-17 21:13:39');
INSERT INTO `appointments` VALUES (28, 12, 1, '2025-07-18', '上午', 'booked', '2025-07-17 21:15:48');
INSERT INTO `appointments` VALUES (29, 12, 1, '2025-07-18', '上午', 'completed', '2025-07-17 22:20:25');
INSERT INTO `appointments` VALUES (30, 12, 1, '2025-07-18', '上午', 'completed', '2025-07-18 02:26:43');

-- ----------------------------
-- Table structure for consultation
-- ----------------------------
DROP TABLE IF EXISTS `consultation`;
CREATE TABLE `consultation`  (
  `consultation_id` int(11) NOT NULL COMMENT '就诊编号，自增主键',
  `patient_id` int(11) NULL DEFAULT NULL COMMENT '患者编号',
  `doctor_id` int(11) NULL DEFAULT NULL COMMENT '医生编号',
  `consultation_time` timestamp NULL DEFAULT NULL COMMENT '就诊时间',
  `is_hospital_registered` tinyint(1) NULL DEFAULT NULL COMMENT '是否住院登记',
  `is_hospitalized` tinyint(1) NULL DEFAULT NULL COMMENT '是否住院',
  `medical_advice_case` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '医嘱病例',
  PRIMARY KEY (`consultation_id`) USING BTREE,
  INDEX `patient_id`(`patient_id`) USING BTREE,
  INDEX `doctor_id`(`doctor_id`) USING BTREE,
  CONSTRAINT `consultation_ibfk_1` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `consultation_ibfk_2` FOREIGN KEY (`doctor_id`) REFERENCES `doctors` (`doctor_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of consultation
-- ----------------------------

-- ----------------------------
-- Table structure for departments
-- ----------------------------
DROP TABLE IF EXISTS `departments`;
CREATE TABLE `departments`  (
  `department_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '科室编号',
  `department_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '科室名称',
  `department_pid` int(11) NULL DEFAULT NULL COMMENT '上级科室编号',
  `department_level` int(11) NULL DEFAULT NULL COMMENT '科室级别',
  `department_path` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '科室路径',
  `department_description` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '科室描述',
  PRIMARY KEY (`department_id`) USING BTREE,
  INDEX `department_pid`(`department_pid`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 52 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of departments
-- ----------------------------
INSERT INTO `departments` VALUES (1, '内科', 0, 1, '|1|', '内科主要负责诊治内科系统的各种疾病。');
INSERT INTO `departments` VALUES (2, '外科', 0, 1, '|2|', '外科专注于通过手术等方式治疗各种外科病症。');
INSERT INTO `departments` VALUES (3, '儿科', 0, 1, '|3|', '儿科专门为儿童提供医疗服务。');
INSERT INTO `departments` VALUES (4, '妇产科', 0, 1, '|4|', '妇产科负责女性生殖系统的医疗和生育相关事务。');
INSERT INTO `departments` VALUES (5, '眼科', 0, 1, '|5|', '眼科专注于眼部疾病的诊断和治疗。');
INSERT INTO `departments` VALUES (6, '心内科', 1, 2, '|1||6|', '专注于心脏疾病的诊断与治疗，并获取国家级的认可');
INSERT INTO `departments` VALUES (7, '呼吸内科', 1, 2, '|1||7|', '诊治呼吸系统相关疾病');
INSERT INTO `departments` VALUES (8, '消化内科', 1, 2, '|1||8|', '处理消化系统疾病');
INSERT INTO `departments` VALUES (9, '神经内科', 1, 2, '|1||9|', '专注神经系统病症');
INSERT INTO `departments` VALUES (10, '内分泌科', 1, 2, '|1||10|', '处理内分泌相关问题');
INSERT INTO `departments` VALUES (11, '普外科', 2, 2, '|2||11|', '普通外科相关疾病诊治');
INSERT INTO `departments` VALUES (12, '骨科', 2, 2, '|2||12|', '骨骼相关疾病的治疗');
INSERT INTO `departments` VALUES (13, '泌尿外科', 2, 2, '|2||13|', '泌尿系统疾病的诊疗');
INSERT INTO `departments` VALUES (14, '神经外科', 2, 2, '|2||14|', '神经系统外科疾病');
INSERT INTO `departments` VALUES (15, '儿科呼吸科', 3, 2, '|3||15|', '儿童呼吸系统疾病');
INSERT INTO `departments` VALUES (16, '儿科消化科', 3, 2, '|3||16|', '儿童消化系统疾病');
INSERT INTO `departments` VALUES (17, '妇产科产科', 4, 2, '|4||17|', '产科相关事务');
INSERT INTO `departments` VALUES (18, '妇产科妇科', 4, 2, '|4||18|', '妇科相关疾病');
INSERT INTO `departments` VALUES (19, '眼科屈光科', 5, 2, '|5||19|', '屈光相关问题处理');
INSERT INTO `departments` VALUES (47, '一级科室', 0, 1, '|47|', '一级科室111111');
INSERT INTO `departments` VALUES (48, 'a1', 0, 1, NULL, '1111');
INSERT INTO `departments` VALUES (49, 'a2', 0, 1, '|49|', '122222');
INSERT INTO `departments` VALUES (50, 'b2', 49, 2, '|49||50|', '2121');
INSERT INTO `departments` VALUES (51, 'c1', 0, 1, '|51|', '111');

-- ----------------------------
-- Table structure for doctor_schedule
-- ----------------------------
DROP TABLE IF EXISTS `doctor_schedule`;
CREATE TABLE `doctor_schedule`  (
  `schedule_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '排班记录的唯一标识符',
  `doctor_id` int(11) NULL DEFAULT NULL COMMENT '医生的唯一标识符',
  `date` date NULL DEFAULT NULL COMMENT '排班的日期',
  `shift_time` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '具体的排班时间',
  `department_id` int(11) NULL DEFAULT NULL COMMENT '所属科室的标识符',
  `is_available` tinyint(1) NULL DEFAULT 0 COMMENT '是否可排班0 可排班 1 不可排班',
  `visit_count` int(11) NULL DEFAULT 0 COMMENT '实际就诊数量',
  `sum_count` int(11) NULL DEFAULT NULL COMMENT '号数量',
  `remarks` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注信息',
  PRIMARY KEY (`schedule_id`) USING BTREE,
  INDEX `doctor_id`(`doctor_id`) USING BTREE,
  INDEX `department_id`(`department_id`) USING BTREE,
  CONSTRAINT `doctor_schedule_ibfk_1` FOREIGN KEY (`doctor_id`) REFERENCES `doctors` (`doctor_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `doctor_schedule_ibfk_2` FOREIGN KEY (`department_id`) REFERENCES `departments` (`department_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 181 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '医院医生多天排班表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of doctor_schedule
-- ----------------------------
INSERT INTO `doctor_schedule` VALUES (9, 1, '2025-07-18', '上午', 6, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (10, 1, '2025-07-18', '下午', 6, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (11, 20, '2025-07-18', '上午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (12, 20, '2025-07-18', '下午', 6, 1, 0, 80, NULL);
INSERT INTO `doctor_schedule` VALUES (13, 1, '2025-07-18', '上午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (14, 1, '2025-07-18', '下午', 6, 1, 1, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (15, 20, '2025-07-18', '上午', 6, 1, 0, 80, NULL);
INSERT INTO `doctor_schedule` VALUES (16, 20, '2025-07-18', '下午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (17, 1, '2025-07-18', '上午', 6, 1, 0, 80, NULL);
INSERT INTO `doctor_schedule` VALUES (18, 1, '2025-07-18', '下午', 6, 1, 0, 80, NULL);
INSERT INTO `doctor_schedule` VALUES (19, 20, '2025-07-18', '上午', 6, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (20, 20, '2025-07-18', '下午', 6, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (21, 1, '2025-07-18', '上午', 6, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (22, 1, '2025-07-18', '下午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (23, 20, '2025-07-18', '上午', 6, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (24, 20, '2025-07-18', '下午', 6, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (25, 1, '2025-07-18', '上午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (26, 1, '2025-07-18', '下午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (27, 20, '2025-07-18', '上午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (28, 20, '2025-07-18', '下午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (29, 2, '2025-07-18', '上午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (30, 2, '2025-07-18', '下午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (31, 19, '2025-07-18', '上午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (32, 19, '2025-07-18', '下午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (33, 2, '2025-07-18', '上午', 7, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (34, 2, '2025-07-18', '下午', 7, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (35, 19, '2025-07-18', '上午', 7, 1, 1, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (36, 19, '2025-07-18', '下午', 7, 1, 0, 80, NULL);
INSERT INTO `doctor_schedule` VALUES (37, 2, '2025-07-18', '上午', 7, 1, 2, 80, NULL);
INSERT INTO `doctor_schedule` VALUES (38, 2, '2025-07-18', '下午', 7, 1, 0, 10, NULL);
INSERT INTO `doctor_schedule` VALUES (39, 19, '2025-07-18', '上午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (40, 19, '2025-07-18', '下午', 7, 1, 2, 20, NULL);
INSERT INTO `doctor_schedule` VALUES (41, 2, '2025-07-18', '上午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (42, 2, '2025-07-18', '下午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (43, 19, '2025-07-18', '上午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (44, 19, '2025-07-18', '下午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (45, 1, '2025-07-18', '上午', 6, 1, 1, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (46, 1, '2025-07-18', '下午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (47, 20, '2025-07-18', '上午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (48, 20, '2025-07-18', '下午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (49, 2, '2025-07-18', '上午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (50, 2, '2025-07-18', '下午', 7, 1, 0, 20, NULL);
INSERT INTO `doctor_schedule` VALUES (51, 19, '2025-07-18', '上午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (52, 19, '2025-07-18', '下午', 7, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (53, 1, '2025-07-18', '上午', 6, 1, 0, 50, NULL);
INSERT INTO `doctor_schedule` VALUES (54, 1, '2025-07-18', '下午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (55, 20, '2025-07-18', '上午', 6, 0, 0, NULL, NULL);
INSERT INTO `doctor_schedule` VALUES (56, 20, '2025-07-18', '下午', 6, 0, 0, NULL, NULL);

-- ----------------------------
-- Table structure for doctors
-- ----------------------------
DROP TABLE IF EXISTS `doctors`;
CREATE TABLE `doctors`  (
  `doctor_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '医生的唯一标识符',
  `job_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '医生的工号',
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '医生的密码',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '医生的姓名',
  `avatar` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '医生的头像路径或图片名',
  `phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '医生的电话号码',
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '医生的电子邮箱',
  `introduction` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '医生的简介',
  `registration_fee` decimal(10, 2) NULL DEFAULT NULL COMMENT '挂号费',
  `entry_date` date NULL DEFAULT NULL COMMENT '入职日期',
  `department_id` int(11) NULL DEFAULT NULL COMMENT '所属科室的标识符',
  `professional_title_id` int(11) NULL DEFAULT NULL COMMENT '职称的标识符',
  `state` int(11) NULL DEFAULT 0 COMMENT '0,正常，1删除',
  PRIMARY KEY (`doctor_id`) USING BTREE,
  INDEX `department_id`(`department_id`) USING BTREE,
  INDEX `professional_title_id`(`professional_title_id`) USING BTREE,
  CONSTRAINT `doctors_ibfk_1` FOREIGN KEY (`department_id`) REFERENCES `departments` (`department_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `doctors_ibfk_2` FOREIGN KEY (`professional_title_id`) REFERENCES `professional_titles` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 59 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '医生信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of doctors
-- ----------------------------
INSERT INTO `doctors` VALUES (1, '10001', '123456', '李华', 'upload/201603221527067.png', '13800002222', 'lihua@example.com', '李华医生毕业于知名医科大学，从事心内科临床工作多年。擅长各类心脏疾病的诊断与治疗，如冠心病、心肌病等。在治疗过程中，注重与患者的沟通和心理疏导，深受患者信赖。11111', 60.00, '2024-05-01', 6, 2, 0);
INSERT INTO `doctors` VALUES (2, '10002', '234567', '张华', 'upload/201603221527067.png', '13900002222', 'zhanghua@example.com', '张华医生在呼吸内科领域积累了丰富的经验，熟练掌握各种呼吸系统疾病的诊断和治疗方法，如肺炎、哮喘等。多次参与疑难病症的会诊，以精准的诊断和有效的治疗方案赢得了同行和患者的赞誉。', 80.00, '2019-03-15', 7, 1, 0);
INSERT INTO `doctors` VALUES (3, '10003', '345678', '王强', 'upload/2012122009564745.jpg', '15800003333', 'wangqiang@example.com', '王强医生专注于消化内科，对胃肠道疾病的诊断和治疗有着深入的研究。擅长运用先进的医疗技术和个性化的治疗方案，为患者解决病痛。在学术方面也积极参与科研项目，为消化内科的发展做出了贡献。', 60.00, '2021-07-20', 8, 3, 0);
INSERT INTO `doctors` VALUES (4, '10004', '456789', '赵刚', 'upload/2012121916201285.jpg', '18700004444', 'zhaogang@example.com', '赵刚医生在神经内科领域造诣深厚，能够准确诊断和治疗各种神经系统疾病，如帕金森病、癫痫等。以其严谨的医疗态度和关怀备至的服务，赢得了患者的良好口碑。', 70.00, '2018-11-05', 9, 1, 0);
INSERT INTO `doctors` VALUES (5, '10005', '567890', '孙敏', 'upload/2012121819450318.jpg', '17600005555', 'unmin@example.com', '孙敏医生在内分泌科工作多年，对糖尿病、甲状腺疾病等内分泌疾病的诊治有着丰富的临床经验。注重患者的健康教育和生活方式指导，帮助患者更好地控制病情。', 90.00, '2017-09-12', 10, 2, 0);
INSERT INTO `doctors` VALUES (6, '10006', '678901', '周婷', 'upload/2012121916580751.jpg', '16700006666', 'zhouting@example.com', '周婷医生在普外科有着出色的表现，熟练操作各种普通外科手术，如阑尾切除术、胆囊切除术等。对待患者耐心细致，术后护理指导到位，促进了患者的快速康复。', 100.00, '2022-02-28', 11, 3, 0);
INSERT INTO `doctors` VALUES (7, '10007', '789012', '吴勇', 'upload/2012121911592436.jpg', '15600007777', 'wuyong@example.com', '吴勇医生在骨科领域深耕细作，擅长骨折的治疗和关节疾病的诊治。积极引进新技术、新方法，为患者提供优质的医疗服务，在同行中具有较高的声誉。', 75.00, '2023-01-05', 12, 1, 0);
INSERT INTO `doctors` VALUES (8, '10008', '890123', '郑丽', 'upload/2013070310490228.jpg', '14500008888', 'zhengli@example.com', '郑丽医生专注于泌尿外科，对泌尿系统结石、肿瘤等疾病的诊断和治疗有着丰富的经验。注重患者的隐私保护和心理支持，让患者在治疗过程中感受到温暖和关怀。', 85.00, '2020-11-18', 13, 2, 0);
INSERT INTO `doctors` VALUES (9, '10009', '901234', '王霞', 'upload/2016032608442264.png', '13400009999', 'wangxia@example.com', '王霞医生在神经外科方面表现出色，参与了众多复杂神经外科手术，具备精湛的手术技巧和丰富的临床经验。同时，注重术后患者的康复指导和跟踪治疗。', 65.00, '2019-08-05', 14, 3, 0);
INSERT INTO `doctors` VALUES (10, '10010', '012345', '李娜', 'upload/2015110710563694.jpg', '12300000000', 'lina@example.com', '李娜医生在儿科呼吸科工作，对儿童呼吸道感染、哮喘等疾病的诊治有着独特的见解和方法。善于与患儿及其家属沟通，以亲切和蔼的态度受到患儿和家长的喜爱。', 70.00, '2021-06-30', 15, 1, 0);
INSERT INTO `doctors` VALUES (11, '10011', '123456', '白华', 'upload/201603221527067.png', '13800001111', 'lihua@example.com', '白华医生毕业于知名医科大学，从事心内科临床工作多年。擅长各类心脏疾病的诊断与治疗，如冠心病、心肌病等。在治疗过程中，注重与患者的沟通和心理疏导，深受患者信赖。', 50.00, '2020-05-01', 15, 1, 0);
INSERT INTO `doctors` VALUES (12, '10012', '234567', '张苗', 'upload/2012121721450278.jpg', '13900002222', 'zhanghua@example.com', '张苗医生在呼吸内科领域积累了丰富的经验，熟练掌握各种呼吸系统疾病的诊断和治疗方法，如肺炎、哮喘等。多次参与疑难病症的会诊，以精准的诊断和有效的治疗方案赢得了同行和患者的赞誉。', 80.00, '2019-03-15', 14, 2, 0);
INSERT INTO `doctors` VALUES (13, '10013', '345678', '王菁', 'upload/2012122009564745.jpg', '15800003333', 'wangqiang@example.com', '王菁医生专注于消化内科，对胃肠道疾病的诊断和治疗有着深入的研究。擅长运用先进的医疗技术和个性化的治疗方案，为患者解决病痛。在学术方面也积极参与科研项目，为消化内科的发展做出了贡献。', 60.00, '2021-07-20', 13, 3, 0);
INSERT INTO `doctors` VALUES (14, '10014', '456789', '李刚', 'upload/2012121916201285.jpg', '18700004444', 'zhaogang@example.com', '李刚医生在神经内科领域造诣深厚，能够准确诊断和治疗各种神经系统疾病，如帕金森病、癫痫等。以其严谨的医疗态度和关怀备至的服务，赢得了患者的良好口碑。', 70.00, '2018-11-05', 12, 1, 0);
INSERT INTO `doctors` VALUES (15, '10015', '567890', '赵敏', 'upload/2012121819450318.jpg', '17600005555', 'unmin@example.com', '赵敏医生在内分泌科工作多年，对糖尿病、甲状腺疾病等内分泌疾病的诊治有着丰富的临床经验。注重患者的健康教育和生活方式指导，帮助患者更好地控制病情。', 90.00, '2017-09-12', 11, 2, 0);
INSERT INTO `doctors` VALUES (16, '10016', '678901', '孙婷', 'upload/2012121916580751.jpg', '16700006666', 'zhouting@example.com', '孙婷医生在普外科有着出色的表现，熟练操作各种普通外科手术，如阑尾切除术、胆囊切除术等。对待患者耐心细致，术后护理指导到位，促进了患者的快速康复。', 100.00, '2022-02-28', 10, 3, 0);
INSERT INTO `doctors` VALUES (17, '10017', '789012', '周勇', 'upload/2012121911592436.jpg', '15600007777', 'wuyong@example.com', '周勇医生在骨科领域深耕细作，擅长骨折的治疗和关节疾病的诊治。积极引进新技术、新方法，为患者提供优质的医疗服务，在同行中具有较高的声誉。', 75.00, '2023-01-05', 9, 1, 0);
INSERT INTO `doctors` VALUES (18, '10018', '890123', '张丽', 'upload/2013070310490228.jpg', '14500008888', 'zhengli@example.com', '张丽医生专注于泌尿外科，对泌尿系统结石、肿瘤等疾病的诊断和治疗有着丰富的经验。注重患者的隐私保护和心理支持，让患者在治疗过程中感受到温暖和关怀。', 85.00, '2020-11-18', 8, 2, 0);
INSERT INTO `doctors` VALUES (19, '10019', '901234', '李霞', 'upload/2016032608442264.png', '13400009999', 'wangxia@example.com', '李霞医生在神经外科方面表现出色，参与了众多复杂神经外科手术，具备精湛的手术技巧和丰富的临床经验。同时，注重术后患者的康复指导和跟踪治疗。', 65.00, '2019-08-05', 7, 3, 0);
INSERT INTO `doctors` VALUES (20, '10020', '012345', '张娜', 'upload/2015110710563694.jpg', '12300000000', 'lina@example.com', '张娜医生在儿科呼吸科工作，对儿童呼吸道感染、哮喘等疾病的诊治有着独特的见解和方法。善于与患儿及其家属沟通，以亲切和蔼的态度受到患儿和家长的喜爱。', 70.00, '2021-06-30', 6, 1, 0);

-- ----------------------------
-- Table structure for hospitalization
-- ----------------------------
DROP TABLE IF EXISTS `hospitalization`;
CREATE TABLE `hospitalization`  (
  `hospitalization_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '住院记录的唯一标识符',
  `patient_id` int(11) NULL DEFAULT NULL COMMENT '患者的标识符',
  `room_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '病房号',
  `cost` decimal(10, 2) NULL DEFAULT NULL COMMENT '住院费用',
  `payment_status` enum('paid','unpaid','partially_paid') CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '支付状态（已支付、未支付、部分支付）',
  `is_insured` tinyint(1) NULL DEFAULT NULL COMMENT '是否有保险',
  `hospitalization_status` enum('admitted','discharged','in_progress') CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '住院状态（已入院、已出院、进行中）',
  PRIMARY KEY (`hospitalization_id`) USING BTREE,
  INDEX `patient_id`(`patient_id`) USING BTREE,
  CONSTRAINT `hospitalization_ibfk_1` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '住院信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hospitalization
-- ----------------------------
INSERT INTO `hospitalization` VALUES (1, 11, '10089', 200.00, 'unpaid', 0, 'discharged');
INSERT INTO `hospitalization` VALUES (2, 12, '512', 122.00, 'unpaid', 0, 'in_progress');

-- ----------------------------
-- Table structure for patients
-- ----------------------------
DROP TABLE IF EXISTS `patients`;
CREATE TABLE `patients`  (
  `patient_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '患者的唯一标识符',
  `id_card_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '身份证号码',
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码',
  `pname` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `avatar` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '头像路径或图片名',
  `phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电话号码',
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电子邮箱',
  `balance` decimal(10, 2) NULL DEFAULT NULL COMMENT '账户余额',
  PRIMARY KEY (`patient_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '患者信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of patients
-- ----------------------------
INSERT INTO `patients` VALUES (1, '110101199001011234', 'pass123', '赵一', 'avatar1.jpg', '13012345678', 'zhaoyi@example.com', 500.00);
INSERT INTO `patients` VALUES (2, '110102198505052345', 'pass456', '钱二', 'avatar2.jpg', '13123456789', 'qianer@example.com', 800.00);
INSERT INTO `patients` VALUES (3, '110103199208083456', 'pass789', '孙三', 'avatar3.jpg', '13234567890', 'unsan@example.com', 300.00);
INSERT INTO `patients` VALUES (4, '110104198811114567', 'pass012', '李四', 'avatar4.jpg', '13345678901', 'lisi@example.com', 600.00);
INSERT INTO `patients` VALUES (5, '110105199503035678', 'pass345', '周五', 'avatar5.jpg', '13456789012', 'zhouwu@example.com', 400.00);
INSERT INTO `patients` VALUES (6, '110106198207076789', 'pass678', '吴六', 'avatar6.jpg', '13567890123', 'wuliu@example.com', 700.00);
INSERT INTO `patients` VALUES (7, '110107199809097890', 'pass901', '郑七', 'avatar7.jpg', '13678901234', 'zhengqi@example.com', 200.00);
INSERT INTO `patients` VALUES (8, '110108198612128901', 'pass234', '王八', 'avatar8.jpg', '13789012345', 'wangba@example.com', 900.00);
INSERT INTO `patients` VALUES (9, '110109199304049012', 'pass567', '冯九', 'avatar9.jpg', '13890123456', 'fengjiu@example.com', 350.00);
INSERT INTO `patients` VALUES (10, '110110198906060123', 'pass890', '陈十', 'avatar10.jpg', '13901234567', 'chenshi@example.com', 550.00);
INSERT INTO `patients` VALUES (11, '341225200502198613', '15665589083lth', '用户8613', NULL, '18810593076', NULL, 0.00);
INSERT INTO `patients` VALUES (12, '130903200502200349', '12345', '用户0349', NULL, '18631778605', NULL, 0.00);

-- ----------------------------
-- Table structure for prescriptions
-- ----------------------------
DROP TABLE IF EXISTS `prescriptions`;
CREATE TABLE `prescriptions`  (
  `prescription_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '处方ID（主键）',
  `patient_id` int(11) NOT NULL COMMENT '患者ID（外键，关联patients表）',
  `doctor_id` int(11) NOT NULL COMMENT '开方医生ID（外键，关联doctors表）',
  `treatment_description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '处方内容（药品、剂量等）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '处方创建时间（默认当前时间）',
  `status` tinyint(4) NULL DEFAULT 0 COMMENT '处方状态（0-未取药，1-已取药，2-已过期）',
  `cost` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '处方总金额（可选）',
  `treatment_advice` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `treatment_plan` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`prescription_id`) USING BTREE,
  INDEX `patient_id`(`patient_id`) USING BTREE,
  INDEX `doctor_id`(`doctor_id`) USING BTREE,
  CONSTRAINT `prescriptions_ibfk_1` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `prescriptions_ibfk_2` FOREIGN KEY (`doctor_id`) REFERENCES `doctors` (`doctor_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '处方信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of prescriptions
-- ----------------------------
INSERT INTO `prescriptions` VALUES (1, 1, 1, '阿莫西林胶囊 0.5g*20粒，每日3次，每次1粒', '2025-07-17 15:52:32', 1, 35.50, NULL, NULL);
INSERT INTO `prescriptions` VALUES (2, 2, 2, '布洛芬缓释胶囊 0.3g*12粒，每日2次，每次1粒', '2025-07-17 15:52:32', 1, 28.90, NULL, NULL);
INSERT INTO `prescriptions` VALUES (3, 3, 3, '头孢克肟片 0.1g*10片，每日2次，每次1片', '2025-07-17 15:52:32', 0, 42.30, NULL, NULL);
INSERT INTO `prescriptions` VALUES (4, 4, 4, '小儿感冒颗粒 6g*10袋，每日3次，每次1袋', '2025-07-17 15:52:32', 1, 25.80, NULL, NULL);
INSERT INTO `prescriptions` VALUES (5, 5, 5, '叶酸片 0.4mg*30片，每日1次，每次1片', '2025-07-17 15:52:32', 2, 18.00, NULL, NULL);
INSERT INTO `prescriptions` VALUES (6, 1, 1, '奥美拉唑肠溶胶囊 20mg*14粒，每日1次，每次1粒', '2025-07-17 15:52:32', 0, 56.70, NULL, NULL);
INSERT INTO `prescriptions` VALUES (7, 12, 1, '111', '2025-07-18 03:02:53', 0, 111.00, '111', '111');

-- ----------------------------
-- Table structure for professional_titles
-- ----------------------------
DROP TABLE IF EXISTS `professional_titles`;
CREATE TABLE `professional_titles`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `title_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `description` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `create_by` int(11) NULL DEFAULT NULL COMMENT '创建人，用户id',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `update_by` int(11) NULL DEFAULT NULL COMMENT '修改人，用户id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of professional_titles
-- ----------------------------
INSERT INTO `professional_titles` VALUES (1, '主任医师', '医院中最高级别的医师职称', NULL, NULL, NULL, NULL);
INSERT INTO `professional_titles` VALUES (2, '副主任医师', '仅次于主任医师的职称', NULL, NULL, NULL, NULL);
INSERT INTO `professional_titles` VALUES (3, '主治医师', '具有一定独立诊疗能力的中级职称', NULL, NULL, NULL, NULL);
INSERT INTO `professional_titles` VALUES (4, '住院医师', '处于初级阶段的医师', NULL, NULL, NULL, NULL);
INSERT INTO `professional_titles` VALUES (5, '实习医师', '处于实习阶段，尚未获得正式职称', NULL, NULL, NULL, NULL);

SET FOREIGN_KEY_CHECKS = 1;
