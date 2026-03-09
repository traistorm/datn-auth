alter table master_devices
add column device_model_id bigint(20) default null,
add column device_type_id bigint(20) default null,
add column device_trade_id bigint(20) default null,
add column device_model varchar(255) default null,
add column device_type varchar(255) default null,
add column trade_name varchar(255) default null,
add column order_code varchar(255) default null,
add column replace_serial varchar(50) default null,
add column origin_device_id bigint(20) default null;

alter table dac_transfer_items
add column device_model_id bigint(20) default null,
add column device_type_id bigint(20) default null,
add column device_trade_id bigint(20) default null,
add column device_model varchar(255) default null,
add column device_type varchar(255) default null,
add column trade_name varchar(255) default null;

alter table dac_transfers add column  exported_quantity decimal(15,0) default 0;

alter table dac_orders add column device_model varchar(255) default null;
alter table dac_orders add column device_model_id bigint(20) default null;

alter table dac_orders add column total_order decimal(15,0) default null;
alter table dac_orders add column total_exported decimal(15,0) default null;

alter table dac_request add column device_model_name varchar(255) default null;
alter table dac_request add column device_model_id bigint(20) default null;
alter table dac_request add column accounting_code VARCHAR(255) default null;

alter table dac_request add column customer_id bigint(20) default null;
alter table dac_request add column customer_name varchar(255) default null;

alter table dac_request add column receive_date bigint(20) default null;
alter table dac_request add column real_receive_date bigint(20) default null;

alter table dac_request add column device_type_id int(10) default null;
alter table dac_request add column device_trade_id int(10) default null;
alter table dac_request add column device_type varchar(100) default null;
alter table dac_request add column trade_name varchar(100) default null;
alter table dac_request add column internal_reference varchar(20) default null;

alter table dac_request add column warranty_device decimal(15,0) default 0;
alter table dac_request add column warranty_complete_device decimal(15,0) default 0;
alter table dac_request add column contract_name varchar(255) default null;

drop view if exists warranty_newest;
CREATE VIEW warranty_newest as
select w.* from warranty w
inner join (select max(id) as id from warranty group by serial_number) w2 on w.id = w2.id;

CREATE table warranty_distinct as
select w.* from warranty w
inner join (select max(id) as id from warranty group by serial_number) w2 on w.id = w2.id;

SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for warranty
-- ----------------------------
DROP TABLE IF EXISTS `warranty`;
CREATE TABLE `warranty`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `warranty_code` bigint(20) NULL DEFAULT NULL,
  `additional_req` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `receive_date` bigint(20) NULL DEFAULT NULL,
  `return_date` bigint(20) NULL DEFAULT NULL,
  `warranty_type` int(4) NULL DEFAULT NULL,
  `status` int(4) NULL DEFAULT NULL,
  `serial_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created` int(10) NULL DEFAULT NULL,
  `updated` int(10) NULL DEFAULT NULL,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `active` tinyint(1) NULL DEFAULT NULL,
  `tenant_id` bigint(5) NULL DEFAULT NULL,
  `send_date` bigint(20) NULL DEFAULT NULL,
  `close_date` bigint(20) NULL DEFAULT NULL,
  `internal_reference` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `contract_id` int(10) NULL DEFAULT NULL,
  `device_model_id` int(10) NULL DEFAULT NULL,
  `device_type_id` int(10) NULL DEFAULT NULL,
  `device_trade_id` int(10) NULL DEFAULT NULL,
  `order_id` int(10) NULL DEFAULT NULL,
  `area_id` int(10) NULL DEFAULT NULL,
  `inventory_transfer_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `contract_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `device_model` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `device_type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `trade_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `area_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `order_code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `mac` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `warranty_period` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `replace_serial` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `request_id` bigint(20) NULL DEFAULT NULL,
  `last_ticket` bigint(20) NULL DEFAULT NULL,
  `project` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `serial_number`(`serial_number`) USING BTREE,
  INDEX `receive_date`(`receive_date`) USING BTREE,
  INDEX `return_date`(`return_date`) USING BTREE,
  INDEX `state`(`status`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19790 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;


DROP TABLE IF EXISTS `master_product_manufacturers`;
CREATE TABLE `master_product_manufacturers`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `manufacturer_id` bigint(20) NULL DEFAULT NULL ,
  `product_id` bigint(20) NOT NULL,
  `internal_reference` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `created_by` varchar(45) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `updated_by` varchar(45) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `active` tinyint(4) NULL DEFAULT NULL,
  `type` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0',
  `product_description` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `tenant_id` bigint(20) NULL DEFAULT NULL,
  `dac_product_id` bigint(20) NULL DEFAULT NULL,
  `category_id` bigint(20) NULL DEFAULT NULL,
  `manufacturer_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `device_model` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `device_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `trade_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `device_model_id` bigint(20) NULL DEFAULT NULL,
  `device_type_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `reference`(`internal_reference`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16660 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of master_product_manufacturers
-- ----------------------------
INSERT INTO `master_product_manufacturers` VALUES (3665, 1, 2569, 'HY5NPE5N000001NP', 1538111930979, 1538111930979, NULL, NULL, 1, '0', 'FINAL_PRODUCT,GW240', NULL, NULL, 28, 'VNPT Technology', 'GPON ONT', 'GPON ONT', 'GW240', 23, 24);
INSERT INTO `master_product_manufacturers` VALUES (5390, 1, 3730, 'HY5N2T5N000024NP', 1538111930979, 1538111930979, NULL, NULL, 1, '0', 'FINAL_PRODUCT,GW020_BOB', NULL, NULL, 27, 'VNPT Technology', 'GPON ONT', 'GPON ONT', 'GW020', 23, 24);
INSERT INTO `master_product_manufacturers` VALUES (10744, 1, 10155, 'HY5NSA5N000001NP', 1567647841962, 1567647841962, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,G010', NULL, NULL, 25, 'VNPT Technology', 'GPON ONT', 'GPON ONT', 'G010', 23, 24);
INSERT INTO `master_product_manufacturers` VALUES (12563, 1, 11612, 'HY5N5Z5N000004NP', 1596706561815, 1596706561815, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW240-H,SKYTEL', NULL, NULL, 35, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW240-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (12611, 1, 11651, 'HY5ND35N000030NP', 1599710702710, 1599710702710, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW040V5', NULL, NULL, 31, 'VNPT Technology', 'GPON ONT', 'GPON ONT', 'GW040V5', 23, 24);
INSERT INTO `master_product_manufacturers` VALUES (12636, 1, 11671, 'HY5NPR5N000005NP', 1600340101619, 1600340101619, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW040-Hv3', NULL, NULL, 34, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW040-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (12650, 1, 11684, 'HY5NSU5N000003NP', 1600922762318, 1600922762318, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_INDOOR,HVIP01', NULL, 2, 10, 'VNPT Technology', 'Camera', 'Camera Indoor', 'HVIP01', 5, 6);
INSERT INTO `master_product_manufacturers` VALUES (12867, 1, 11857, 'HYHWML6R000157NP', 1601894160505, 1601894160505, 'admin', NULL, 1, NULL, 'ASSEMBLY,G020', NULL, NULL, 26, 'VNPT Technology', 'GPON ONT', 'GPON ONT', 'G020', 23, 24);
INSERT INTO `master_product_manufacturers` VALUES (13199, 1, 12195, 'HY5NSA5N000003NP', 1607069092974, 1607069092974, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,G010,CMC_TELECOM', NULL, NULL, 25, 'VNPT Technology', 'GPON ONT', 'GPON ONT', 'G010', 23, 24);
INSERT INTO `master_product_manufacturers` VALUES (13366, 1, 12312, 'HY5NSU5N000009NP', 1608783650464, 1608783650464, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_OUTDOOR,HVOF02', NULL, NULL, 17, 'VNPT Technology', 'Camera', 'Camera Outdoor', 'HVOF02', 5, 7);
INSERT INTO `master_product_manufacturers` VALUES (13927, 1, 12699, 'HY5NSU5N000014NP', 1615340452972, 1615340452972, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_OUTDOOR,4K,PTZ,831-T2,V1.0', NULL, NULL, 19, 'VNPT Technology', 'Camera', 'Camera Outdoor', '831-T2', 5, 7);
INSERT INTO `master_product_manufacturers` VALUES (13928, 1, 12700, 'HY5NSU5N000015NP', 1615340752794, 1615340752794, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_OUTDOOR,2K,DOME,R3-F,V1.0', NULL, NULL, 20, 'VNPT Technology', 'Camera', 'Camera Outdoor', 'R3-F', 5, 7);
INSERT INTO `master_product_manufacturers` VALUES (13929, 1, 12701, 'HY5NSU5N000016NP', 1615340812970, 1615340812970, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_OUTDOOR,2K,BULLET,R3-K,V1.0', NULL, NULL, 21, 'VNPT Technology', 'Camera', 'Camera Outdoor', 'R3-K', 5, 7);
INSERT INTO `master_product_manufacturers` VALUES (14032, 1, 12787, 'HY5NPR5N000010NP', 1616034592041, 1616034592041, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW040-Hv3,MOBIFONE', NULL, NULL, 34, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW040-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (14062, 1, 12815, 'HY5NSU5N000018NP', 1616549030934, 1616549030934, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_INDOOR,ONE_HOME,HVIP01', NULL, 2, 10, 'VNPT Technology', 'Camera', 'Camera Indoor', 'HVIP01', 5, 6);
INSERT INTO `master_product_manufacturers` VALUES (14090, 1, 12833, 'HY5NMM5N000002NP', 1617707809513, 1617707809513, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW240-M,USB,VERSION1.0', NULL, NULL, 39, 'VNPT Technology', 'GPON ONT', 'GPON ONT-M', 'GW240-M', 23, 36);
INSERT INTO `master_product_manufacturers` VALUES (14150, 1, 12863, 'HY5NSU5N000019NP', 1619581247539, 1619581247539, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_INDOOR,ONE_HOME,HVIP01,WITHOUT_SDCARD', NULL, NULL, 10, 'VNPT Technology', 'Camera', 'Camera Indoor', 'HVIP01', 5, 6);
INSERT INTO `master_product_manufacturers` VALUES (14746, 1, 13360, 'HY5N5N5N000008NP', 1631246461822, 1631246461822, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,MESH_WIFI_EW12SX,VERSION 1.0', NULL, 1, 8, 'VNPT Technology', 'Mesh', 'Mesh Wifi 5', 'EW12SX', 1, 2);
INSERT INTO `master_product_manufacturers` VALUES (14755, 1, 13366, 'HY5NSU5N000021NP', 1631591462611, 1631591462611, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_OUTDOOR,ONE_VISION,BULLET,SV2MOF01', NULL, NULL, 22, 'VNPT Technology', 'Camera', 'Camera Outdoor', 'SV2MOF01', 5, 7);
INSERT INTO `master_product_manufacturers` VALUES (14872, 1, 13469, 'HY5N5Z5N000007NP', 1632548323236, 1632548323236, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW240-H,V2,BLACK,NON-USB', NULL, NULL, 35, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW240-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (14873, 1, 13470, 'HY5NPR5N000011NP', 1632548342062, 1632548342062, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW040-Hv3,BLACK,NON-USB', NULL, NULL, 34, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW040-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (14874, 1, 13471, 'HY5NC95N000005NP', 1632548402151, 1632548402151, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW020-H,BLACK,NON-USB', NULL, NULL, 33, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW020-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (14891, 1, 13487, 'HY5N5N5N000010NP', 1632799204422, 1632799204422, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,MESH_WIFI6_EW30SX,VERSION 1.0', NULL, NULL, 13, 'VNPT Technology', 'Mesh', 'Mesh Wifi 6', 'EW30SX', 1, 3);
INSERT INTO `master_product_manufacturers` VALUES (15341, 1, 13677, 'HY5NSU5N000033NP', 1640075402356, 1640075402356, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_OUTDOOR,ONE_HOME,BULLET,HVOF03', NULL, 3, 18, 'VNPT Technology', 'Camera', 'Camera Outdoor', 'HVOF03', 5, 7);
INSERT INTO `master_product_manufacturers` VALUES (15378, 1, 13697, 'HY5NSU5N000035NP', 1640929518954, 1640929518954, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_INDOOR,ONE_HOME,HVIP01,MATT', NULL, 2, 10, 'VNPT Technology', 'Camera', 'Camera Indoor', 'HVIP01', 5, 6);
INSERT INTO `master_product_manufacturers` VALUES (15422, 1, 13738, 'HY5N5N5N000011NP', 1642590062388, 1642590062388, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,MESH_WIFI_EW12ST,V1', NULL, NULL, 9, 'VNPT Technology', 'Mesh', 'Mesh Wifi 5', 'EW12ST', 1, 2);
INSERT INTO `master_product_manufacturers` VALUES (15601, 1, 13831, 'HY5N8K5N000001NP', 1645778942057, 1645778942057, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,G040-Hv3_OUTDOOR', NULL, NULL, 34, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW040-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (15650, 1, 13866, 'HY5N5N5N000013NP', 1647425821728, 1647425821728, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,IMAP_WIFI_EW12ST,NON_LNA,VERSION2.0', NULL, NULL, 9, 'VNPT Technology', 'Mesh', 'Mesh Wifi 5', 'EW12ST', 1, 2);
INSERT INTO `master_product_manufacturers` VALUES (15659, 1, 13873, 'HY5NC95N000006NP', 1647599882461, 1647599882461, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW020-H,BLACK,NON-USB,MEKONGNET', NULL, NULL, 33, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW020-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (15729, 1, 13361, 'HYHWML6R000194NP', 1649758141509, 1649758141509, 'admin', NULL, 1, NULL, 'ASSEMBLY,MESH_WIFI_EW12SX,VERSION 1.0', NULL, NULL, 8, 'VNPT Technology', 'Mesh', 'Mesh Wifi 5', 'EW12SX', 1, 2);
INSERT INTO `master_product_manufacturers` VALUES (15810, 1, 13958, 'HY5NSU5N000039NP', 1652925962124, 1652925962124, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,CAMERA_OUTDOOR,ONE_HOME,BULLET,HVOF03,32GB', NULL, NULL, 18, 'VNPT Technology', 'Camera', 'Camera Outdoor', 'HVOF03', 5, 7);
INSERT INTO `master_product_manufacturers` VALUES (15946, 1, 14038, 'HY5NC9DW000007NP', 1658893982417, 1658893982417, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW020-H,BLACK,NON-USB (Hàng chờ xử lý)', NULL, NULL, 33, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW020-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (15947, 1, 14039, 'HYHWMLDW000239NP', 1658894282379, 1658894282379, 'admin', NULL, 1, NULL, 'ASSEMBLY,GW020-H,BLACK ,NON-USB (Hàng chờ xử lý)', NULL, NULL, 33, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW020-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (15948, 1, 14040, 'HY5NPR5N000013NP', 1658915702329, 1658915702329, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW040-Hv3,BOCAU,BLACK', NULL, NULL, 34, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW040-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (16040, 1, 14121, 'HY5N5N5N000016NP', 1660704602853, 1660704602853, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,MESH_WIFI6_EW30SX,VERSION 1.1', NULL, NULL, 13, 'VNPT Technology', 'Mesh', 'Mesh Wifi 6', 'EW30SX', 1, 3);
INSERT INTO `master_product_manufacturers` VALUES (16514, 1, 14235, 'HY5NC95N000010NP', 1664781541872, 1664781541872, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW020-H,STIA,BLACK,NON-USB', NULL, NULL, 33, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW020-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (16657, 1, 14268, 'HY5NC95N000011NP', 1666853702167, 1666853702167, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW020-H,BLACK,NON-USB,HRW', NULL, NULL, 33, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW020-H', 23, 32);
INSERT INTO `master_product_manufacturers` VALUES (16659, 1, 14270, 'HY5N5Z5N000009NP', 1666855262057, 1666855262057, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,GW240-H,V2,BLACK,NON-USB,HRW', NULL, NULL, 35, 'VNPT Technology', 'GPON ONT', 'GPON ONT-H', 'GW240-H', 23, 32);
INSERT INTO `master_product_manufacturers`( `manufacturer_id`, `product_id`, `internal_reference`, `created`, `updated`, `created_by`, `updated_by`, `active`, `type`, `product_description`, `tenant_id`, `dac_product_id`, `category_id`, `manufacturer_name`, `device_model`, `device_type`, `trade_name`, `device_model_id`, `device_type_id`) VALUES ( 1, 13738, 'HY5N5N5N000001NP', 1642590062388, 1642590062388, 'admin', NULL, 1, NULL, 'FINAL_PRODUCT,MESH_WIFI_EW12ST,V1', NULL, NULL, 9, 'VNPT Technology', 'Mesh', 'Mesh Wifi 5', 'EW12ST', 1, 2);

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS `master_contract`;
CREATE TABLE `master_contract`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created` bigint(20) NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `active` tinyint(1) NULL DEFAULT NULL,
  `tenant_id` bigint(20) NULL DEFAULT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL,
  `product_id` bigint(20) NULL DEFAULT NULL,
  `customer_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `customer_id` bigint(20) NULL DEFAULT NULL,
  `implementation_date` bigint(20) NULL DEFAULT NULL,
  `status` int(4) NULL DEFAULT NULL,
  `end_date` bigint(20) NULL DEFAULT NULL,
  `type` tinyint(1) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 248 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

INSERT INTO `dac`.`master_contract`(`id`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `product_id`, `customer_name`, `customer_id`, `implementation_date`, `status`, `end_date`, `type`) VALUES (2, 1635840765045, 1635840765045, 'ducvv@vnpt-technology.vn', NULL, 1, 1, '0107/2021/VNPT TECH-VNPT VNP/WIFI MESH', NULL, 'Vinaphone', 1234, NULL, 1, NULL, 0);
INSERT INTO `dac`.`master_contract`(`id`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `product_id`, `customer_name`, `customer_id`, `implementation_date`, `status`, `end_date`, `type`) VALUES (3, 1635840765045, 1635840765045, 'thuycm@vnpt-technology.vn', NULL, 1, 1, '04/2020/HĐNT/VNPT VINAPHONE-VNPT TECHNOLOGY', NULL, 'Vinaphone', 1234, NULL, 2, NULL, 0);
INSERT INTO `dac`.`master_contract`(`id`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `product_id`, `customer_name`, `customer_id`, `implementation_date`, `status`, `end_date`, `type`) VALUES (4, 1635840765045, 1635840765045, 'thuycm@vnpt-technology.vn', NULL, 1, 1, '1095/TTKD CB-ĐHNV', NULL, 'TRUNG TÂM DỊCH VỤ KỸ THUẬT VNPT TECH', 861, NULL, 2, NULL, 0);
INSERT INTO `dac`.`master_contract`(`id`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `product_id`, `customer_name`, `customer_id`, `implementation_date`, `status`, `end_date`, `type`) VALUES (5, 1635840765045, 1635840765045, 'thuycm@vnpt-technology.vn', NULL, 1, 1, '671/TTKD LCU-ĐHNV', NULL, 'TRUNG TÂM DỊCH VỤ KỸ THUẬT VNPT TECH', 861, NULL, 2, NULL, 0);
INSERT INTO `dac`.`master_contract`(`id`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `product_id`, `customer_name`, `customer_id`, `implementation_date`, `status`, `end_date`, `type`) VALUES (6, 1635840765045, 1635840765045, 'thuycm@vnpt-technology.vn', NULL, 1, 1, '1198/TTKD CB-ĐHNV', NULL, 'TRUNG TÂM DỊCH VỤ KỸ THUẬT VNPT TECH', 861, NULL, 2, NULL, 0);
INSERT INTO `dac`.`master_contract`(`id`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `product_id`, `customer_name`, `customer_id`, `implementation_date`, `status`, `end_date`, `type`) VALUES (7, 1635840765045, 1635840765045, 'thuycm@vnpt-technology.vn', NULL, 1, 1, '01/2021/HĐMS/TTKD PYN-VNPT TECH', NULL, 'TRUNG TÂM DỊCH VỤ KỸ THUẬT VNPT TECH', 861, NULL, 2, NULL, 0);
INSERT INTO `dac`.`master_contract`(`id`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `product_id`, `customer_name`, `customer_id`, `implementation_date`, `status`, `end_date`, `type`) VALUES (8, 1635840765045, 1635840765045, 'thuycm@vnpt-technology.vn', NULL, 1, 1, '190/TTKD VLG.NSTH', NULL, 'TRUNG TÂM DỊCH VỤ KỸ THUẬT VNPT TECH', 861, NULL, 2, NULL, 0);
INSERT INTO `dac`.`master_contract`(`id`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `product_id`, `customer_name`, `customer_id`, `implementation_date`, `status`, `end_date`, `type`) VALUES (9, 1635840765045, 1635840765045, 'thuycm@vnpt-technology.vn', NULL, 1, 1, '267/TTKD HGi-ĐHNV', NULL, 'TRUNG TÂM DỊCH VỤ KỸ THUẬT VNPT TECH', 861, NULL, 2, NULL, 0);
INSERT INTO `dac`.`master_contract`(`id`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `product_id`, `customer_name`, `customer_id`, `implementation_date`, `status`, `end_date`, `type`) VALUES (10, 1635840765045, 1635840765045, 'thuycm@vnpt-technology.vn', NULL, 1, 1, '0301/2022/VNPT TECH-VNPT VNP/ CAMERA', NULL, 'Vinaphone', 1234, NULL, 2, NULL, 0);

DROP TABLE IF EXISTS `master_contract_item`;
CREATE TABLE `master_contract_item`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `contract_id` bigint(20) NULL DEFAULT NULL,
  `device_model_id` bigint(20) NULL DEFAULT NULL,
  `warranty_period` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `total_order` decimal(15, 0) NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `active` tinyint(1) NULL DEFAULT NULL,
  `tenant_id` bigint(20) NULL DEFAULT NULL,
  `device_model_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `total_exported` decimal(15, 0) NULL DEFAULT NULL,
  `device_type_id` int(10) NULL DEFAULT NULL,
  `device_trade_id` int(10) NULL DEFAULT NULL,
  `device_type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `trade_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `internla_reference` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `internal_reference` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `CONTRACT_CAT_FK`(`contract_id`) USING BTREE,
  CONSTRAINT `CONTRACT_CAT_FK` FOREIGN KEY (`contract_id`) REFERENCES `master_contract` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 312 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

INSERT INTO `dac`.`master_contract_item`(`id`, `contract_id`, `device_model_id`, `warranty_period`, `total_order`, `created`, `created_by`, `updated`, `updated_by`, `active`, `tenant_id`, `device_model_name`, `total_exported`, `device_type_id`, `device_trade_id`, `device_type`, `trade_name`, `internla_reference`, `internal_reference`) VALUES (416, 2, 1, 'vô thời hạn', 380407, NULL, NULL, NULL, NULL, NULL, 1, 'Mesh', 286001, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `dac`.`master_contract_item`(`id`, `contract_id`, `device_model_id`, `warranty_period`, `total_order`, `created`, `created_by`, `updated`, `updated_by`, `active`, `tenant_id`, `device_model_name`, `total_exported`, `device_type_id`, `device_trade_id`, `device_type`, `trade_name`, `internla_reference`, `internal_reference`) VALUES (417, 3, 5, 'vô thời hạn', 2432, NULL, NULL, NULL, NULL, NULL, 1, 'Camera', 2432, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `dac`.`master_contract_item`(`id`, `contract_id`, `device_model_id`, `warranty_period`, `total_order`, `created`, `created_by`, `updated`, `updated_by`, `active`, `tenant_id`, `device_model_name`, `total_exported`, `device_type_id`, `device_trade_id`, `device_type`, `trade_name`, `internla_reference`, `internal_reference`) VALUES (418, 4, 5, 'vô thời hạn', 49, NULL, NULL, NULL, NULL, NULL, 1, 'Camera', 49, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `dac`.`master_contract_item`(`id`, `contract_id`, `device_model_id`, `warranty_period`, `total_order`, `created`, `created_by`, `updated`, `updated_by`, `active`, `tenant_id`, `device_model_name`, `total_exported`, `device_type_id`, `device_trade_id`, `device_type`, `trade_name`, `internla_reference`, `internal_reference`) VALUES (419, 5, 5, 'vô thời hạn', 10, NULL, NULL, NULL, NULL, NULL, 1, 'Camera', 10, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `dac`.`master_contract_item`(`id`, `contract_id`, `device_model_id`, `warranty_period`, `total_order`, `created`, `created_by`, `updated`, `updated_by`, `active`, `tenant_id`, `device_model_name`, `total_exported`, `device_type_id`, `device_trade_id`, `device_type`, `trade_name`, `internla_reference`, `internal_reference`) VALUES (420, 6, 5, 'vô thời hạn', 43, NULL, NULL, NULL, NULL, NULL, 1, 'Camera', 43, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `dac`.`master_contract_item`(`id`, `contract_id`, `device_model_id`, `warranty_period`, `total_order`, `created`, `created_by`, `updated`, `updated_by`, `active`, `tenant_id`, `device_model_name`, `total_exported`, `device_type_id`, `device_trade_id`, `device_type`, `trade_name`, `internla_reference`, `internal_reference`) VALUES (421, 7, 5, 'vô thời hạn', 9, NULL, NULL, NULL, NULL, NULL, 1, 'Camera', 9, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `dac`.`master_contract_item`(`id`, `contract_id`, `device_model_id`, `warranty_period`, `total_order`, `created`, `created_by`, `updated`, `updated_by`, `active`, `tenant_id`, `device_model_name`, `total_exported`, `device_type_id`, `device_trade_id`, `device_type`, `trade_name`, `internla_reference`, `internal_reference`) VALUES (422, 8, 5, 'vô thời hạn', 11, NULL, NULL, NULL, NULL, NULL, 1, 'Camera', 11, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `dac`.`master_contract_item`(`id`, `contract_id`, `device_model_id`, `warranty_period`, `total_order`, `created`, `created_by`, `updated`, `updated_by`, `active`, `tenant_id`, `device_model_name`, `total_exported`, `device_type_id`, `device_trade_id`, `device_type`, `trade_name`, `internla_reference`, `internal_reference`) VALUES (423, 9, 5, 'vô thời hạn', 10, NULL, NULL, NULL, NULL, NULL, 1, 'Camera', 10, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `dac`.`master_contract_item`(`id`, `contract_id`, `device_model_id`, `warranty_period`, `total_order`, `created`, `created_by`, `updated`, `updated_by`, `active`, `tenant_id`, `device_model_name`, `total_exported`, `device_type_id`, `device_trade_id`, `device_type`, `trade_name`, `internla_reference`, `internal_reference`) VALUES (424, 10, 5, 'vô thời hạn', 6231, NULL, NULL, NULL, NULL, NULL, 1, 'Camera', 6231, NULL, NULL, NULL, NULL, NULL, NULL);

DROP TABLE IF EXISTS `master_companies`;
CREATE TABLE `master_companies`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '\n',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `city` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `country_id` int(11) NULL DEFAULT NULL,
  `type` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `address_line_1` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `address_line_2` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `alias` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `company_code` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `phone_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `fax_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `image_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `rating` int(11) NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contact_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contact_phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contact_email` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contact_position` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contact_title` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `old_id` int(11) NULL DEFAULT NULL,
  `active` tinyint(4) NULL DEFAULT 1,
  `delivery_address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `tenant_id` bigint(20) NULL DEFAULT NULL,
  `parent_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1267 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of master_companies
-- ----------------------------
INSERT INTO `master_companies` VALUES (836, 'BAN GIÁM ĐỐC ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200025, 'admin', 1538791200025, NULL, NULL, NULL, NULL, NULL, NULL, 11, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (837, 'VĂN PHÒNG TỔNG HỢP ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200035, 'admin', 1538791200035, NULL, NULL, NULL, NULL, NULL, NULL, 12, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (838, 'TRUNG TÂM DỊCH VỤ CHUNG  ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200044, 'admin', 1538791200044, NULL, NULL, NULL, NULL, NULL, NULL, 13, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (839, 'PMC  ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200058, 'admin', 1538791200058, NULL, NULL, NULL, NULL, NULL, NULL, 14, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (840, 'BAN TÀI CHÍNH - KẾ TOÁN ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200069, 'admin', 1538791200069, NULL, NULL, NULL, NULL, NULL, NULL, 15, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (841, 'BAN DOANH THÁC ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200078, 'admin', 1538791200078, NULL, NULL, NULL, NULL, NULL, NULL, 16, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (842, 'TRUNG TÂM HTKT VÀ VẬN HÀNH KHAI THÁC HỆ THỐNG (TASC)  ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200087, 'admin', 1538791200087, NULL, NULL, NULL, NULL, NULL, NULL, 17, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (843, 'TRUNG TÂM KINH DOANH VÀ PTTT (BC)  ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200096, 'admin', 1538791200096, NULL, NULL, NULL, NULL, NULL, NULL, 18, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (844, 'TT KINH DOANH SẢN PHẨM CÔNG NGHỆ  ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200105, 'admin', 1538791200105, NULL, NULL, NULL, NULL, NULL, NULL, 19, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (845, 'TT PHÁT TRIỂN THỊ TRƯỜNG DOANH NGHIỆP  ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200118, 'admin', 1538791200118, NULL, NULL, NULL, NULL, NULL, NULL, 20, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (846, 'TRUNG TÂM NGHIÊN CỨU PHÁT TRIỂN VÀ TÍCH HỢP HỆ THỐNG MẠNG  ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200128, 'admin', 1538791200128, NULL, NULL, NULL, NULL, NULL, NULL, 21, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (847, 'PHÒNG CHẤT LƯỢNG  ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200138, 'admin', 1538791200138, NULL, NULL, NULL, NULL, NULL, NULL, 22, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (848, 'TRUNG TÂM MIMOTECH  ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200148, 'admin', 1538791200148, NULL, NULL, NULL, NULL, NULL, NULL, 23, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (849, 'BAN CÔNG NGHIỆP ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200157, 'admin', 1538791200157, NULL, NULL, NULL, NULL, NULL, NULL, 24, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (850, 'BAN PHÁT CHẾ VÀ KIỂM SOÁT NỘI BỘ ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200169, 'admin', 1538791200169, NULL, NULL, NULL, NULL, NULL, NULL, 25, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (851, 'TRUNG TÂM CÔNG NGHỆ ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200178, 'admin', 1538791200178, NULL, NULL, NULL, NULL, NULL, NULL, 26, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (852, 'TRUNG TÂM GIẢI PHÁP VÀ PHÁT TRIỂN PHẦN MỀM ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200187, 'admin', 1538791200187, NULL, NULL, NULL, NULL, NULL, NULL, 27, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (853, 'TRUNG TÂM NGHIÊN CỨU VÀ PHÁT TRIỂN - CHI NHÁNH TP.HCM ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200196, 'admin', 1538791200196, NULL, NULL, NULL, NULL, NULL, NULL, 28, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (854, 'HỘI ĐỒNG QUẢN TRỊ VÀ BAN KIỂM SOÁT ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200206, 'admin', 1538791200206, NULL, NULL, NULL, NULL, NULL, NULL, 29, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (855, 'BAN GIÁM ĐỐC VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200216, 'admin', 1538791200216, NULL, NULL, NULL, NULL, NULL, NULL, 30, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (856, 'VĂN PHÒNG ĐẠI DIỆN TP.HCM VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200225, 'admin', 1538791200225, NULL, NULL, NULL, NULL, NULL, NULL, 31, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (857, 'BAN QUẢN LÝ DỰ ÁN ĐẦU TƯ VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200267, 'admin', 1538791200267, NULL, NULL, NULL, NULL, NULL, NULL, 32, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (858, 'BAN QLDA PHÁT TRIỂN SẢN PHẨM CÔNG NGHỆ VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200276, 'admin', 1538791200276, NULL, NULL, NULL, NULL, NULL, NULL, 33, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (859, 'TRUNG TÂM CUNG ỨNG VẬT TƯ LINH KIỆN (SCC) VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200284, 'admin', 1538791200284, NULL, NULL, NULL, NULL, NULL, NULL, 34, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (860, 'TRUNG TÂM KINH DOANH QUỐC TẾ (IBC) VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200298, 'admin', 1538791200298, NULL, NULL, NULL, NULL, NULL, NULL, 35, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (861, 'TRUNG TÂM DỊCH VỤ KỸ THUẬT VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200307, 'admin', 1538791200307, NULL, NULL, NULL, NULL, NULL, NULL, 36, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (862, 'TRUNG TÂM NGHIÊN CỨU PHÁT TRIỂN CÔNG NGHỆ IoT VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200316, 'admin', 1538791200316, NULL, NULL, NULL, NULL, NULL, NULL, 37, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (863, 'NHÀ MÁY ĐIỆN TỬ SỐ 1 VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200325, 'admin', 1538791200325, NULL, NULL, NULL, NULL, NULL, NULL, 38, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (864, 'BAN GIÁM ĐỐC VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200334, 'admin', 1538791200334, NULL, NULL, NULL, NULL, NULL, NULL, 39, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (865, 'Ban Hành chính Tổng hợp VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200342, 'admin', 1538791200342, NULL, NULL, NULL, NULL, NULL, NULL, 40, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (866, 'BAN TÀI CHÍNH - KẾ TOÁN VNPT TECH VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200352, 'admin', 1538791200352, NULL, NULL, NULL, NULL, NULL, NULL, 41, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (867, 'Phòng Đầu tư VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200361, 'admin', 1538791200361, NULL, NULL, NULL, NULL, NULL, NULL, 42, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (868, 'Ban Kinh doanh VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200393, 'admin', 1538791200393, NULL, NULL, NULL, NULL, NULL, NULL, 43, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (869, 'Trung tâm Nội dung số VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200401, 'admin', 1538791200401, NULL, NULL, NULL, NULL, NULL, NULL, 44, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (870, 'Ban Dịch vụ Kỹ thuật VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200410, 'admin', 1538791200410, NULL, NULL, NULL, NULL, NULL, NULL, 45, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (871, 'Trung tâm Nghiên cứu và Phát triển VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200418, 'admin', 1538791200418, NULL, NULL, NULL, NULL, NULL, NULL, 46, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (872, 'Phòng Phát triển Dịch vụ - Trực thuôc Trung tâm R & D VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200428, 'admin', 1538791200428, NULL, NULL, NULL, NULL, NULL, NULL, 47, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (873, 'Trung tâm VNPT WIFI/TVOD VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200437, 'admin', 1538791200437, NULL, NULL, NULL, NULL, NULL, NULL, 48, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (874, 'Trung tâm Khách hàng Doanh nghiệp VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200446, 'admin', 1538791200446, NULL, NULL, NULL, NULL, NULL, NULL, 49, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (875, 'Chi nhánh công ty - Trung tâm nội dung số VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200455, 'admin', 1538791200455, NULL, NULL, NULL, NULL, NULL, NULL, 50, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (876, 'BAN GIÁM ĐỐC TELEQ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200464, 'admin', 1538791200464, NULL, NULL, NULL, NULL, NULL, NULL, 51, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (877, 'VĂN PHÒNG TỔNG HỢP TELEQ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200480, 'admin', 1672299333314, 'admin', NULL, NULL, NULL, NULL, NULL, 52, 1, NULL, 1, NULL);
INSERT INTO `master_companies` VALUES (878, 'BAN TÀI CHÍNH - KẾ TOÁN  TELEQ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200493, 'admin', 1538791200493, NULL, NULL, NULL, NULL, NULL, NULL, 53, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (879, 'TRUNG TÂM KINH DOANH (BC) TELEQ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200502, 'admin', 1538791200502, NULL, NULL, NULL, NULL, NULL, NULL, 54, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (880, 'TRUNG TÂM KINH DOANH SẢN PHẨM CÔNG NGHỆ (TBC) TELEQ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200511, 'admin', 1538791200511, NULL, NULL, NULL, NULL, NULL, NULL, 55, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (881, 'TRUNG TÂM DỊCH VỤ KỸ THUẬT TELEQ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200519, 'admin', 1538791200519, NULL, NULL, NULL, NULL, NULL, NULL, 56, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (882, 'BAN CHỈ HUY CÔNG TRƯỜNG TELEQ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200529, 'admin', 1538791200529, NULL, NULL, NULL, NULL, NULL, NULL, 57, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (883, 'BAN TÀI CHÍNH - KẾ TOÁN TELEQ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200539, 'admin', 1538791200539, NULL, NULL, NULL, NULL, NULL, NULL, 58, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (884, 'TRUNG TÂM KINH DOANH VÀ PTTT (BC) VNPT-TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200549, 'admin', 1538791200549, NULL, NULL, NULL, NULL, NULL, NULL, 59, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (885, 'BAN CÔNG NGHIỆP VNPT TECH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200558, 'admin', 1538791200558, NULL, NULL, NULL, NULL, NULL, NULL, 60, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (886, 'BAN KINH DOANH - MARKETING VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200567, 'admin', 1538791200567, NULL, NULL, NULL, NULL, NULL, NULL, 61, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (887, 'NHÀ MÁY ĐIỆN TỬ SỐ 2', NULL, NULL, NULL, 'dep', 'NMDT2-Hòa Lạc', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200576, 'admin', 1538791200576, NULL, NULL, NULL, NULL, NULL, NULL, 62, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (888, 'Kho Hoàng Quốc Việt', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200584, 'admin', 1538791200584, NULL, NULL, NULL, NULL, NULL, NULL, 63, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (889, 'Kho Hòa Lạc', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200593, 'admin', 1538791200593, NULL, NULL, NULL, NULL, NULL, NULL, 64, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (890, 'Công Ty TNHH VKX', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200602, 'admin', 1538791200602, NULL, NULL, NULL, NULL, NULL, NULL, 65, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (891, 'CHI NHÁNH CÔNG TY TNHH THIẾT BỊ VIỄN THÔNG ANSV - TRUNG TÂM KINH DOANH (TBC)', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200611, 'admin', 1538791200611, NULL, NULL, NULL, NULL, NULL, NULL, 66, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (892, 'Công ty TNHH Cung cấp giải pháp dịch vụ giá trị gia tăng- VIVAS', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200620, 'admin', 1538791200620, NULL, NULL, NULL, NULL, NULL, NULL, 68, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (893, 'Công ty TNHH Thiết bị Viễn Thông ANSV', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200639, 'admin', 1538791200639, NULL, NULL, NULL, NULL, NULL, NULL, 69, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (894, 'Shenzhen Wanzhisheng Electronic Technology Co,.Ltd', NULL, NULL, NULL, 'dep', 'Building C, Fuying No.2 Industrial zone, Fuyuan 2nd Road, Tangwei Village, Fuyong sub-district, shenzhen', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200648, 'admin', 1538791200648, NULL, NULL, NULL, NULL, NULL, NULL, 70, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (895, 'Shenzhen Lide New Material Co., Ltd', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200657, 'admin', 1538791200657, NULL, NULL, NULL, NULL, NULL, NULL, 71, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (896, 'Trung tâm Công Nghệ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200669, 'admin', 1538791200669, NULL, NULL, NULL, NULL, NULL, NULL, 72, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (897, 'Công ty TNHH Sản xuất Thiết bị Viễn Thông TELEQ', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200679, 'admin', 1538791200679, NULL, NULL, NULL, NULL, NULL, NULL, 73, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (898, 'Công ty TNHH Thương Mại và Dịch vụ PVN', NULL, NULL, NULL, 'dep', 'Thôn Vệ, Xã Nam Hồng, Đông Anh, Hà Nội', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200687, 'admin', 1538791200687, NULL, NULL, NULL, NULL, NULL, NULL, 74, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (899, 'Công ty TNHH Đầu tư và phát triển công nghệ CNC Hà Nội', NULL, NULL, NULL, 'dep', 'Đội 3, xã Thượng Mỗ, huyện Đan Phượng, TP Hà Nội', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200697, 'admin', 1538791200697, NULL, NULL, NULL, NULL, NULL, NULL, 75, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (900, 'vipha', NULL, NULL, NULL, 'dep', 'Công ty TNHH Công nghệ Điện tử Vipha', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200713, 'admin', 1538791200713, NULL, NULL, NULL, NULL, NULL, NULL, 76, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (901, 'Công ty VINECO', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538791200723, 'admin', 1538791200723, NULL, NULL, NULL, NULL, NULL, NULL, 77, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (996, 'Trung tâm kinh doanh sản phẩm công nghệ (VNPTTech)', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1547711525071, 'admin', 1547711525071, NULL, NULL, NULL, NULL, NULL, NULL, 79, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1036, 'Ban Quản lý Chương trình cung cấp dịch vụ viễn thông công ích', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1560760742552, 'admin', 1560760742552, NULL, NULL, NULL, NULL, NULL, NULL, 80, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1037, 'VNPT Hồ Chí Minh (Trung tâm cung ứng vật tư)', NULL, NULL, NULL, 'dep', '12/1 - Nguyễn Thị Minh Khai - Q1 - Tp. HCM', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538109056920, 'admin', 1538109056920, 'admin', 'Hồ Minh Kiệt', '0838207004', 'info@vnpttphcm.com.vn', 'Phó GĐ phụ trách', NULL, 1, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1038, 'Công ty Dịch vụ Vật tư - VNPT Hà Nội', NULL, NULL, NULL, 'dep', '811 - Giải Phóng - P. Giáp Bát - Q. Hoàng Mai', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538109056920, 'admin', 1538109056920, 'admin', 'Lê Đức Lâm', '0436686868', 'contact@vnpt-hanoi.com.vn', 'Giám đốc', NULL, 2, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1039, 'Ban QLDACTTT 2 - Viễn thông Hà Nội', NULL, NULL, NULL, 'dep', '75 - Đinh Tiên Hoàng - Hoàn Kiếm - Hà Nội', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538109056920, 'admin', 1538109056920, 'admin', 'Nguyễn Giang Tô', '0436686868', 'contact@vnpt-hanoi.com.vn', 'Ban QLDACTTT 2', NULL, 3, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1040, 'Ban Quản lý Chương trình cung cấp dịch vụ viễn thông công ích', NULL, NULL, NULL, 'dep', 'Tầng 4 Tòa nhà Cục tần số vô tuyến điện, 115 Trần Duy Hưng, Cầu Giấy, Hà Nội', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1538109056920, 'admin', 1538109056920, 'admin', 'LÊ VĂN LIỄU', '0000000000000', 'levanlieu@ansv.vn', 'Nhân viên ban DO', NULL, 4, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1062, 'Trung tâm SSDC', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1569570001820, 'admin', 1569570001820, NULL, NULL, NULL, NULL, NULL, NULL, 80, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1083, 'Trung tâm công nghệ điện tử (HEC)', NULL, NULL, NULL, 'dep', 'Trung tâm công nghệ điện tử (HEC)', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1579144261926, 'admin', 1579144261926, NULL, NULL, NULL, NULL, NULL, NULL, 81, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1100, 'Trung tâm sản phẩm và Giải pháp_SPC', NULL, NULL, NULL, 'dep', 'Trung tâm sản phẩm và Giải pháp_SPC', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1583981941788, 'admin', 1583981941788, NULL, NULL, NULL, NULL, NULL, NULL, 82, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1101, 'Trung tâm Công nghệ Phần mềm_STC', NULL, NULL, NULL, 'dep', 'Trung tâm sản phẩm và Giải pháp_SPC', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1583981941925, 'admin', 1583981941925, NULL, NULL, NULL, NULL, NULL, NULL, 83, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1102, 'Trung tâm công nghệ điện tử_HEC', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1583981942043, 'admin', 1583981942043, NULL, NULL, NULL, NULL, NULL, NULL, 84, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1106, 'Trung tâm kinh doanh sản phẩm giải pháp công nghệ ECB', NULL, NULL, NULL, 'dep', 'trung tâm kinh doanh sản phẩm giải pháp công nghệ ECB', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1586229541978, 'admin', 1586229541978, NULL, NULL, NULL, NULL, NULL, NULL, 85, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1167, 'Trung tâm Vận hành khai thác hệ thống', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1605578995561, 'admin', 1605578995561, NULL, NULL, NULL, NULL, NULL, NULL, 86, 1, NULL, NULL, NULL);
INSERT INTO `master_companies` VALUES (1211, 'BAN CHẤT LƯỢNG + TRUNG TÂM KINH DOANH', NULL, NULL, NULL, 'dep', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1620287866289, 'admin', 1672367213648, 'admin', NULL, NULL, NULL, NULL, NULL, 86, 1, NULL, 1, NULL);
INSERT INTO `master_companies` VALUES (1234, 'Vinaphone', NULL, NULL, NULL, 'dep', NULL, NULL, 'Vinaphone', 'Vinaphone', NULL, NULL, NULL, NULL, 1600067944713, 'admin', 1672366552281, 'admin', NULL, NULL, NULL, NULL, NULL, 999, 1, NULL, 1, NULL);
INSERT INTO `master_companies` VALUES (1237, 'Vinaphone Hà Nội', NULL, NULL, NULL, 'location', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1670401303201, 'admin', 1670489235420, 'admin', NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 1, 1241);
INSERT INTO `master_companies` VALUES (1238, 'ABC', NULL, NULL, NULL, 'location', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1670484442828, 'admin', 1670484442828, 'admin', NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 1, 1237);
INSERT INTO `master_companies` VALUES (1247, 'ANN1', NULL, NULL, NULL, 'location', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1670489962631, 'admin', 1670489962631, 'admin', NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 1, 1246);
INSERT INTO `master_companies` VALUES (1248, 'ANN2', NULL, NULL, NULL, 'location', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1670490025717, 'admin', 1670490025717, 'admin', NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 1, 1246);
INSERT INTO `master_companies` VALUES (1252, 'NNA1', NULL, NULL, NULL, 'location', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1670490299292, 'admin', 1670490299292, 'admin', NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 1, 1251);
INSERT INTO `master_companies` VALUES (1253, 'NNA2', NULL, NULL, NULL, 'location', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1670490310111, 'admin', 1670490310111, 'admin', NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 1, 1251);
INSERT INTO `master_companies` VALUES (1255, 'Vinaphone HN', NULL, NULL, NULL, 'location', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1671094066130, 'admin', 1671094066130, 'admin', NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 1, 1234);
INSERT INTO `master_companies` VALUES (1265, 'PHÁT TRIỂN THỊ TRƯỜNG (ANSV)', NULL, NULL, NULL, 'dep', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1672367080566, 'admin', 1672368194846, 'admin', NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 1, NULL);

DROP TABLE IF EXISTS `master_category`;
CREATE TABLE `master_category`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `internal_reference` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `active` tinyint(1) NULL DEFAULT NULL,
  `tenant_id` bigint(20) NULL DEFAULT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `parent_id` bigint(20) NULL DEFAULT NULL,
  `level` int(5) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 50 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of master_category
-- ----------------------------
INSERT INTO `master_category` VALUES (1, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'Mesh', NULL, 1);
INSERT INTO `master_category` VALUES (2, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'Mesh Wifi 5', 1, 2);
INSERT INTO `master_category` VALUES (3, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'Mesh Wifi 6', 1, 2);
INSERT INTO `master_category` VALUES (5, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'Camera', NULL, 1);
INSERT INTO `master_category` VALUES (6, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'Camera Indoor', 5, 2);
INSERT INTO `master_category` VALUES (7, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'Camera Outdoor', 5, 2);
INSERT INTO `master_category` VALUES (8, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'EW12SX', 2, 3);
INSERT INTO `master_category` VALUES (9, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'EW12ST', 2, 3);
INSERT INTO `master_category` VALUES (10, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'HVIP01', 6, 3);
INSERT INTO `master_category` VALUES (11, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'EW12S/SG', 2, 3);
INSERT INTO `master_category` VALUES (12, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'EW12C/CG', 2, 3);
INSERT INTO `master_category` VALUES (13, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'EW30SX', 3, 3);
INSERT INTO `master_category` VALUES (14, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'HVIP02', 6, 3);
INSERT INTO `master_category` VALUES (15, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'HVIP03', 6, 3);
INSERT INTO `master_category` VALUES (16, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'HVOF01', 7, 3);
INSERT INTO `master_category` VALUES (17, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'HVOF02', 7, 3);
INSERT INTO `master_category` VALUES (18, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'HVOF03', 7, 3);
INSERT INTO `master_category` VALUES (19, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '831-T2', 7, 3);
INSERT INTO `master_category` VALUES (20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'R3-F', 7, 3);
INSERT INTO `master_category` VALUES (21, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'R3-K', 7, 3);
INSERT INTO `master_category` VALUES (22, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'SV2MOF01', 7, 3);
INSERT INTO `master_category` VALUES (23, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GPON ONT', NULL, 1);
INSERT INTO `master_category` VALUES (24, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GPON ONT S', 23, 2);
INSERT INTO `master_category` VALUES (25, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'G010', 24, 3);
INSERT INTO `master_category` VALUES (26, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'G020', 24, 3);
INSERT INTO `master_category` VALUES (27, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW020', 24, 3);
INSERT INTO `master_category` VALUES (28, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW240', 24, 3);
INSERT INTO `master_category` VALUES (29, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW040', 24, 3);
INSERT INTO `master_category` VALUES (30, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW041', 24, 3);
INSERT INTO `master_category` VALUES (31, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW040V5', 24, 3);
INSERT INTO `master_category` VALUES (32, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GPON ONT-H', 23, 2);
INSERT INTO `master_category` VALUES (33, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW020-H', 32, 3);
INSERT INTO `master_category` VALUES (34, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW040-H', 32, 3);
INSERT INTO `master_category` VALUES (35, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW240-H', 32, 3);
INSERT INTO `master_category` VALUES (36, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GPON ONT-M', 23, 2);
INSERT INTO `master_category` VALUES (37, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW020-M', 36, 3);
INSERT INTO `master_category` VALUES (38, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW040-M', 36, 3);
INSERT INTO `master_category` VALUES (39, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'GW240-M', 36, 3);
INSERT INTO `master_category` VALUES (40, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'XGSPON', 23, 2);
INSERT INTO `master_category` VALUES (41, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'XSW240', 40, 3);
INSERT INTO `master_category` VALUES (42, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'XSW250', 40, 3);
INSERT INTO `master_category` VALUES (43, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'STB', NULL, 1);
INSERT INTO `master_category` VALUES (44, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'SMB 2', 43, 2);
INSERT INTO `master_category` VALUES (45, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'SMB 2 B2B', 44, 3);
INSERT INTO `master_category` VALUES (46, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'SMB 2 ATV', 44, 3);
INSERT INTO `master_category` VALUES (47, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'SMB 3', 43, 2);
INSERT INTO `master_category` VALUES (48, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'SMB 3 B2B', 47, 3);
INSERT INTO `master_category` VALUES (49, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'SMB 3 ATV', 47, 3);

ALTER TABLE `dac_request` ADD COLUMN `contract_id` bigint(20)  ;
ALTER TABLE `dac_orders` ADD COLUMN  `accounting_code` varchar(50) COMMENT 'Mã kế toán' ;
ALTER TABLE `dac_orders` ADD COLUMN `end_order_date` bigint(20) COMMENT 'Ngày kết thúc đơn hàng' ;

update master_devices a, master_product_manufacturers b
set a.device_trade_id = b.category_id
where a.product_name = b.internal_reference;

update master_devices a,
(select a.id as trade_id,a.name as trade_name, b.id as device_type_id, b.name as device_type, c.id as device_model_id, c.name as device_model  from master_category a
left join master_category b on a.parent_id = b.id
left join master_category c on b.parent_id = c.id
where a.`level` = 3) b
set a.trade_name= b.trade_name, a.device_type_id = b.device_type_id, a.device_type =b.device_type, a.device_model_id = b.device_model_id, a.device_model = b.device_model
where a.device_trade_id = b.trade_id;

update dac_transfer_items a, master_product_manufacturers b
set a.device_trade_id = b.category_id, a.trade_name = b.trade_name,
a.device_type_id = b.device_type_id,a.device_type = b.device_type,
a.device_model_id = b.device_model_id,a.device_model = b.device_model
where a.internal_reference = b.internal_reference;

update master_devices a, dac_orders b
set a.order_code = b.code
where a.order_id = b.id;

update dac_request a, master_contract b
set a.contract_name  = b.name
where a.contract_id = b.id;

update master_devices set state =1 where active_date is not null;


INSERT INTO `base_privileges`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'report_warranty', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Báo cáo thiết bị bảo hành', 'priv_Quản lý_Báo cáo_Báo cáo thiết bị bảo hành', 0, 0);

INSERT INTO `base_privileges`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'chart', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Thống kê', 'priv_Quản lý_Báo cáo_Thống kê', 0, 0);

INSERT INTO `base_privileges`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'chart', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Thống kê', 'priv_Quản lý_Báo cáo_Thống kê', 0, 0);


INSERT INTO `base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'contract_view', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xem hợp đồng', 'priv_Quản lý_Đơn hàng_Xem hợp đồng', 0, 0);
INSERT INTO `base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'contract_create', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Tạo hợp đồng', 'priv_Quản lý_Đơn hàng_Tạo hợp đồng', 0, 0);
INSERT INTO `base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'contract_edit', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Sửa hợp đồng', 'priv_Quản lý_Đơn hàng_Sửa hợp đồng', 0, 0);
INSERT INTO `base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'contract_delete', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xóa hợp đồng', 'priv_Quản lý_Đơn hàng_Xóa hợp đồng', 0, 0);

INSERT INTO `base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'department_view', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xem khách hàng', 'priv_Quản lý_Đơn hàng_Xem khách hàng', 0, 0);
INSERT INTO `base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'department_create', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Tạo khách hàng', 'priv_Quản lý_Đơn hàng_Tạo khách hàng', 0, 0);
INSERT INTO `base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'department_edit', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Sửa khách hàng', 'priv_Quản lý_Đơn hàng_Sửa khách hàng', 0, 0);
INSERT INTO `base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'department_delete', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xóa khách hàng', 'priv_Quản lý_Đơn hàng_Xóa khách hàng', 0, 0);

insert into dac_orders (code,contract_id,contract_name)
select  distinct(code), contract_id, contract_name from dac_transfers where order_id is null;

update dac_transfers a, dac_orders b
set a.order_id = b.id
where a.code = b.code and a.order_id is null;

update dac_transfer_items a, dac_transfers b
set a.order_id = b.order_id
where a.transfer_id = b.id;

insert into dac_request (order_id, contract_id, area_id, area_name, device_model_id, order_quantity, exported_quantity)
select order_id, contract_id, area_id, area_name, device_model_id, order_quantity, exported_quantity
from dac_transfer_items where contract_id = 2;

update dac_request a, dac_orders b
set a.order_code = b.code
where a.order_id = b.id;

update dac_request a, master_contract b
set a.contract_name = b.name
where a.contract_id = b.id;

update dac_request a, master_category b
set a.device_model_name = b.name
where a.device_model_id = b.id;

update dac_orders set project = '0107/2021/VNPT TECH-VNPT VNP/WIFI MESH', project_id = 2 where contract_id = 2;

delete from dac_request where contract_id = 2;

insert into dac_request (order_id, contract_id, area_id, area_name,
device_model_id,device_model_name, device_type_id, device_type,
device_trade_id, trade_name,accounting_code,
order_quantity, exported_quantity)
select order_id, contract_id, area_id, area_name, device_model_id,device_model,
device_type_id, device_type, device_trade_id, trade_name,accounting_code,
sum(order_quantity) order_quantity, sum(exported_quantity) exported_quantity
from dac_transfer_items where contract_id = 2
group by order_id, contract_id, area_id, area_name, device_model_id,device_model, device_type_id, device_type, device_trade_id, trade_name,accounting_code;

update dac_request a, dac_orders b
set a.order_code = b.code
where a.order_id = b.id;

update dac_request a, master_contract b
set a.contract_name = b.name
where a.contract_id = b.id;

update dac_orders a,
(select order_id, sum(exported_quantity) as total_exported, sum(order_quantity) as total_order from dac_request where contract_id = 2 group by order_id) b
set a.total_order = b.total_order, a.total_exported = b.total_exported
where a.id = b.order_id and a.contract_id = 2;

DROP TABLE IF EXISTS `dac_export_history`;
CREATE TABLE `dac_export_history`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `active` tinyint(4) NULL DEFAULT 1,
  `tenant_id` int(5) NULL DEFAULT 0,
  `date` bigint(20) NULL DEFAULT NULL,
  `quantity` decimal(15, 0) NULL DEFAULT NULL,
  `area_id` int(5) NULL DEFAULT NULL,
  `area_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contract_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contract_id` int(20) NULL DEFAULT NULL,
  `device_model_id` int(10) NULL DEFAULT NULL,
  `device_model` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `device_type_id` int(10) NULL DEFAULT NULL,
  `device_trade_id` int(10) NULL DEFAULT NULL,
  `device_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `trade_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `customer_id` int(10) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `date_idx`(`date`) USING BTREE,
  INDEX `area_id_idx`(`area_id`) USING BTREE,
  INDEX `contract_id_idx`(`contract_id`) USING BTREE,
  INDEX `model`(`device_model_id`, `device_type_id`, `device_trade_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 67561 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

DROP TABLE IF EXISTS `dac_active_history`;
CREATE TABLE `dac_active_history`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `active` tinyint(4) NULL DEFAULT 1,
  `tenant_id` int(5) NULL DEFAULT 0,
  `date` bigint(20) NULL DEFAULT NULL,
  `quantity` decimal(15, 0) NULL DEFAULT NULL,
  `area_id` int(5) NULL DEFAULT NULL,
  `area_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contract_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contract_id` int(20) NULL DEFAULT NULL,
  `device_model_id` int(10) NULL DEFAULT NULL,
  `device_model` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `device_type_id` int(10) NULL DEFAULT NULL,
  `device_trade_id` int(10) NULL DEFAULT NULL,
  `device_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `trade_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `customer_id` int(10) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `date_idx`(`date`) USING BTREE,
  INDEX `area_id_idx`(`area_id`) USING BTREE,
  INDEX `contract_id_idx`(`contract_id`) USING BTREE,
  INDEX `model`(`device_model_id`, `device_type_id`, `device_trade_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 67057 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;
