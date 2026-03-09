alter table base_attachments add column description varchar(255) default null;
alter table base_attachments add column time_group_id bigint(20) default null;
alter table base_attachments add column time_group varchar(50) default null;
-- order contract_name
-- request area_name, internal_reference
ALTER TABLE `master_contract` ADD COLUMN `total_quantity` decimal(15,0) COMMENT 'Tổng số lượng sản phẩm' ;
ALTER TABLE `master_contract` ADD COLUMN `exported_quantity` decimal(15,0) COMMENT 'Tổng số lượng sản phẩm đã xuất' ;
ALTER TABLE `master_contract` ADD COLUMN `description` varchar(255)  COMMENT 'Mô tả';

ALTER TABLE `dac_transfers` ADD COLUMN `department_representative` varchar(255)  COMMENT 'Đại diện phòng';
ALTER TABLE `dac_transfers` ADD COLUMN `warehouse_representative` varchar(255)  COMMENT 'Đại diện kho',
ALTER TABLE `dac_transfers` ADD COLUMN `bill_maker` varchar(255)  COMMENT 'Người lập phiếu';

alter table master_product_manufacturers add column quantity decimal(15,0) default 0;
alter table master_area add column dms_area_name varchar(100) default null;
alter table master_area add column dms_agent_id bigint(20) default null;
alter table master_area add column mesh_area_name varchar(100) default null;
alter table master_area add column mesh_area_id bigint(20) default null;
alter table master_category add column warranty_time int(5) default 0;
alter table master_category add column root_id bigint(20) default 0;
ALTER TABLE `master_devices` ADD COLUMN `gpon` varchar(255) ;

alter table master_devices add column dms_synced tinyint(1) default 0;
alter table master_devices add column one_synced tinyint(1) default 0;


INSERT INTO `dac`.`base_privileges`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('receiver_view', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xem danh sách', 'priv_Quản lý_Báo cáo tự động_Xem danh sách', 0, 0);

INSERT INTO `dac`.`base_privileges`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('receiver_create', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Tạo báo cáo tự động', 'priv_Quản lý_Báo cáo tự động_Tạo báo cáo tự động', 0, 0);

INSERT INTO `dac`.`base_privileges`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('receiver_edit', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Sửa báo cáo tự động', 'priv_Quản lý_Báo cáo tự động_Sửa báo cáo tự động', 0, 0);

INSERT INTO `dac`.`base_privileges`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('receiver_delete', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xóa báo cáo tự động', 'priv_Quản lý_Báo cáo tự động_Xóa báo cáo tự động', 0, 0);

INSERT INTO `dac`.`base_privileges`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('receiver_manual', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Chủ động gửi báo cáo', 'priv_Quản lý_Báo cáo tự động_Chủ động gửi báo cáo', 0, 0);

INSERT INTO `dac`.`base_privileges`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'report_control', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Báo cáo đối soát', 'priv_Quản lý_Báo cáo_Báo cáo  đối soát', 0, 0);


alter table master_contract add column liquidate_quantity decimal(15,0) default 0;
alter table dac_request add column liquidate_quantity decimal(15,0) default 0;
alter table dac_orders add column liquidate_quantity decimal(15,0) default 0;
ALTER TABLE `master_companies` ADD COLUMN `tax_code` varchar(255) ;

update master_devices set dms_synced = 1, one_synced =1 ;
update master_contract a,
(select sum(total_order) total_order, contract_id from master_contract_item group by contract_id) b
set a.total_quantity = b.total_order
where a.id = b.contract_id

DROP TABLE IF EXISTS `dac_active_in_day`;
CREATE TABLE `dac_active_in_day`  (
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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

DROP TABLE IF EXISTS `dac_export_in_day`;
CREATE TABLE `dac_export_in_day`  (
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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

CREATE TABLE `ont_device` (
                              `serial_number` varchar(255) DEFAULT NULL,
                              `model_name` varchar(255) DEFAULT NULL,
                              `area_name` varchar(255) DEFAULT NULL,
                              `activate_time` bigint(20) DEFAULT NULL,
                              `id` bigint(20) NOT NULL AUTO_INCREMENT,
                              `created` bigint(20) DEFAULT NULL,
                              `updated` bigint(20) DEFAULT NULL,
                              `created_by` varchar(255) DEFAULT NULL,
                              `updated_by` varchar(255) DEFAULT NULL,
                              `tenant_id` bigint(20) DEFAULT NULL,
                              `active` tinyint(1) DEFAULT NULL,
                              PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for master_area
-- ----------------------------
DROP TABLE IF EXISTS `master_area`;
CREATE TABLE `master_area`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `code` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `active` tinyint(1) NULL DEFAULT NULL,
  `tenant_id` bigint(20) NULL DEFAULT NULL,
  `dms_area_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `dms_agent_id` bigint(20) NULL DEFAULT NULL,
  `mesh_area_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `mesh_area_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of master_area
-- ----------------------------
INSERT INTO `master_area` VALUES (1, 'An Giang', 'AGG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - An Giang', 474, 'An Giang', 78);
INSERT INTO `master_area` VALUES (2, 'Vũng Tàu', 'VTU', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT Bà Rịa - Vũng Tàu', 481, 'Bà Rịa - Vũng Tàu', 10);
INSERT INTO `master_area` VALUES (3, 'Bắc Giang', 'BGG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Bắc Giang', 486, 'Bắc Giang', 11);
INSERT INTO `master_area` VALUES (4, 'Bắc Cạn', 'BKN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Bắc Kạn', 351, 'Bắc Kạn', 12);
INSERT INTO `master_area` VALUES (5, 'Bắc Ninh', 'BNH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Bắc Ninh', 379, 'Bắc Ninh', 13);
INSERT INTO `master_area` VALUES (6, 'Bình Định', 'BDH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Bình Định', 502, 'Bình Định', 14);
INSERT INTO `master_area` VALUES (7, 'Bến Tre', 'BTE', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Bến Tre', 487, 'Bến Tre', 15);
INSERT INTO `master_area` VALUES (8, 'Bình Dương', 'BDG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Bình Dương', 500, 'Bình Dương', 16);
INSERT INTO `master_area` VALUES (9, 'Bình Phước', 'BPC', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Bình Phước', 503, 'Bình Phước', 17);
INSERT INTO `master_area` VALUES (10, 'Bình Thuận', 'BTN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Bình Thuận', 488, 'Bình Thuận', 72);
INSERT INTO `master_area` VALUES (11, 'Bạc Liêu', 'BLU', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Bạc Liêu', 470, 'Bạc Liêu', 18);
INSERT INTO `master_area` VALUES (12, 'Cao Bằng', 'CBG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Cao Bằng', 380, 'Cao Bằng', 19);
INSERT INTO `master_area` VALUES (13, 'Cần Thơ', 'CTO', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Cần Thơ', 490, 'Cần Thơ', 20);
INSERT INTO `master_area` VALUES (14, 'Cà Mau', 'CMU', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Cà Mau', 489, 'Cà mau', 21);
INSERT INTO `master_area` VALUES (15, 'TP. Đà Nẵng', 'DNG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Đà Nẵng', 391, 'TP Đà Nẵng', 22);
INSERT INTO `master_area` VALUES (16, 'Đắc Lắc', 'DLC', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Đắk Lắk', 478, 'Đắc Lắc', 23);
INSERT INTO `master_area` VALUES (17, 'Đồng Nai', 'DNI', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Đồng Nai', 476, 'Đồng Nai', 24);
INSERT INTO `master_area` VALUES (18, 'Đồng Tháp', 'DTP', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Đồng Tháp', 491, 'Đồng Tháp', 25);
INSERT INTO `master_area` VALUES (19, 'Gia Lai', 'GLI', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Gia Lai', 346, 'Gia Lai', 26);
INSERT INTO `master_area` VALUES (20, 'Hà Giang', 'HGG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Hà Giang', 485, 'Hà Giang', 27);
INSERT INTO `master_area` VALUES (21, 'Hà Nội', 'HNI', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Hà Nội', 382, 'Hà Nội', 4);
INSERT INTO `master_area` VALUES (22, 'Điện Biên', 'DBN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Điện Biên', 352, 'Điện Biên', 28);
INSERT INTO `master_area` VALUES (23, 'Hà Tĩnh', 'HTH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Hà Tĩnh', 492, 'Hà Tĩnh', 29);
INSERT INTO `master_area` VALUES (24, 'Hưng Yên', 'HYN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Hưng Yên', 494, 'Hưng Yên', 30);
INSERT INTO `master_area` VALUES (25, 'Hà Nam', 'HNM', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Hà Nam', 385, 'Hà Nam', 31);
INSERT INTO `master_area` VALUES (26, 'Hải Phòng', 'HPG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Hải Phòng', 479, 'Hải Phòng', 6);
INSERT INTO `master_area` VALUES (27, 'Hải Dương', 'HDG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Hải Dương', 392, 'Hải Dương', 7);
INSERT INTO `master_area` VALUES (28, 'TP Hồ Chí Minh', 'HCM', NULL, NULL, NULL, NULL, NULL, NULL, 'VNPT TP Hồ Chí Minh', 115, 'TP Hồ Chí Minh', 5);
INSERT INTO `master_area` VALUES (29, 'Khánh Hoà', 'KHA', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Khánh Hòa', 447, 'Khánh Hòa', 32);
INSERT INTO `master_area` VALUES (30, 'Kiên Giang', 'KGG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Kiên Giang', 501, 'Kiên Giang', 33);
INSERT INTO `master_area` VALUES (31, 'Kon Tum', 'KTM', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Kon Tum', 495, 'Kon Tum', 34);
INSERT INTO `master_area` VALUES (32, 'Lai Châu', 'LCU', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Lai Châu', 465, 'Lai Châu', 35);
INSERT INTO `master_area` VALUES (33, 'Lạng Sơn', 'LSN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Lạng Sơn', 381, 'Lạng Sơn', 36);
INSERT INTO `master_area` VALUES (34, 'Lào Cai', 'LCI', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Lào Cai', 345, 'Lào Cai', 37);
INSERT INTO `master_area` VALUES (35, 'Lâm Đồng', 'LDG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Lâm Đồng', 384, 'Lâm Đồng', 38);
INSERT INTO `master_area` VALUES (36, 'Long An', 'LAN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Long An', 496, 'Long An', 39);
INSERT INTO `master_area` VALUES (37, 'Nam Định', 'NDH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Nam Định', 353, 'Nam Định', 8);
INSERT INTO `master_area` VALUES (38, 'Nghệ An', 'NAN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Nghệ An', 477, 'Nghệ An', 40);
INSERT INTO `master_area` VALUES (39, 'Ninh Bình', 'NBH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Ninh Bình', 350, 'Ninh Bình', 41);
INSERT INTO `master_area` VALUES (40, 'Ninh Thuận', 'NTN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Ninh Thuận', 386, 'Ninh Thuận', 42);
INSERT INTO `master_area` VALUES (41, 'Phú Yên', 'PYN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Phú Yên', 484, 'Phú Yên', 43);
INSERT INTO `master_area` VALUES (42, 'Quảng Bình', 'QBH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Quảng Bình', 403, 'Quảng Bình', 44);
INSERT INTO `master_area` VALUES (43, 'Quảng Nam', 'QNM', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Quảng Nam', 363, 'Quảng Nam', 45);
INSERT INTO `master_area` VALUES (44, 'Quảng Ngãi', 'QNI', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Quảng Ngãi', 497, 'Quảng Ngãi', 46);
INSERT INTO `master_area` VALUES (45, 'Quảng Ninh', 'QNH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Quảng Ninh', 449, 'Quảng Ninh', 47);
INSERT INTO `master_area` VALUES (46, 'Quảng Trị', 'QTI', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Quảng Trị', 354, 'Quảng Trị', 48);
INSERT INTO `master_area` VALUES (47, 'Sóc Trăng', 'STG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Sóc Trăng', 472, 'Sóc Trăng', 49);
INSERT INTO `master_area` VALUES (49, 'Sơn La', 'SLA', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Sơn La', 498, 'Sơn La', 50);
INSERT INTO `master_area` VALUES (50, 'Tây Ninh', 'TNH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Tây Ninh', 475, 'Tây Ninh', 51);
INSERT INTO `master_area` VALUES (51, 'Thái Bình', 'TBH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Thái Bình', 471, 'Thái Bình', 52);
INSERT INTO `master_area` VALUES (52, 'Thanh Hoá', 'THA', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Thanh Hóa', 455, 'Thanh Hóa', 53);
INSERT INTO `master_area` VALUES (53, 'Huế', 'HUE', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Thừa Thiên Huế', 448, 'Huế', 54);
INSERT INTO `master_area` VALUES (54, 'Tiền Giang', 'TGG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Tiền Giang', 482, 'Tiền Giang', 55);
INSERT INTO `master_area` VALUES (55, 'Trà Vinh', 'TVH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Trà Vinh', 473, 'Trà Vinh', 56);
INSERT INTO `master_area` VALUES (56, 'Tuyên Quang', 'TQG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Tuyên Quang', 499, 'Tuyên Quang', 57);
INSERT INTO `master_area` VALUES (57, 'Vĩnh Long', 'VLG', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Vĩnh Long', 483, 'Vĩnh Long', 58);
INSERT INTO `master_area` VALUES (58, 'Vĩnh Phúc', 'VPC', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Vĩnh Phúc', 393, 'Vĩnh Phúc', 59);
INSERT INTO `master_area` VALUES (59, 'Phú Thọ', 'PTO', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Phú Thọ', 387, 'Phú Thọ', 60);
INSERT INTO `master_area` VALUES (60, 'Yên Bái', 'YBI', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Yên Bái', 450, 'Yên Bái', 61);
INSERT INTO `master_area` VALUES (61, 'Thái Nguyên', 'TNN', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Thái Nguyên', 451, 'Thái Nguyên', 62);
INSERT INTO `master_area` VALUES (64, 'Đắc Nông', 'DNO', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Đắk Nông', 369, 'Đắc Nông', 63);
INSERT INTO `master_area` VALUES (65, 'Hòa Bình', 'HBH', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Hòa Bình', 383, 'Hòa Bình', 64);
INSERT INTO `master_area` VALUES (66, 'Hậu Giang', 'HGI', NULL, NULL, NULL, NULL, NULL, NULL, 'TTKD VNPT - Hậu Giang', 493, 'Hậu Giang', 65);
INSERT INTO `master_area` VALUES (99, 'Tất cả', 'ALL', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'All', 1);

SET FOREIGN_KEY_CHECKS = 1;

drop table warranty_distinct;
alter table warranty add column project_id bigint(20) default null;
update warranty a, master_devices b
set a.project_id = b.project_id
where a.serial_number = b.serial;
