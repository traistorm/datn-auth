/*
 Navicat Premium Data Transfer

 Source Server         : 10.15.12.153
 Source Server Type    : MySQL
 Source Server Version : 50733
 Source Host           : 10.15.12.153:3306
 Source Schema         : dac

 Target Server Type    : MySQL
 Target Server Version : 50733
 File Encoding         : 65001

 Date: 28/06/2022 13:56:27
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dac_orders
-- ----------------------------
DROP TABLE IF EXISTS `dac_orders`;
CREATE TABLE `dac_orders`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'Mã đơn hàng',
  `order_date` bigint(20) NULL DEFAULT NULL COMMENT 'ngày đặt hàng',
  `project` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'số công văn',
  `contract_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'Hợp đồng',
  `contract_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'Hợp đồng',
  `active` bigint(20) NULL DEFAULT NULL,
  `tenant_id` bigint(20) NULL DEFAULT NULL,
  `status` bigint(20) NULL DEFAULT NULL COMMENT 'trạng thái đặt hàng: (1-mới, 2-xác nhận, 3-đã hủy, 4- đang xử lý, 5- đang giao hàng, 6-hoàn thành',
  `order_date_web` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `note` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'ghi chú',
  `index_number` bigint(20) NULL DEFAULT 0,
  `area_id` bigint(20) NULL DEFAULT NULL COMMENT 'Tỉnh của người xác nhận yêu cầu đặt hàng',
  `order_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'Tên người đặt hàng',
  `product_id` bigint(20) NULL DEFAULT NULL,
  `product_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `project_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 412 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;

/*
 Navicat Premium Data Transfer

 Source Server         : 10.15.12.153
 Source Server Type    : MySQL
 Source Server Version : 50733
 Source Host           : 10.15.12.153:3306
 Source Schema         : dac

 Target Server Type    : MySQL
 Target Server Version : 50733
 File Encoding         : 65001

 Date: 28/06/2022 13:56:43
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dac_request
-- ----------------------------
DROP TABLE IF EXISTS `dac_request`;
CREATE TABLE `dac_request`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `id_promissory_note` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'id phiếu',
  `area_id` int(20) NULL DEFAULT NULL COMMENT 'id khu vực',
  `request_date` bigint(20) NULL DEFAULT NULL COMMENT 'ngày yêu cầu giao hàng',
  `order_date` bigint(20) NULL DEFAULT NULL COMMENT 'ngày đặt hàng',
  `order_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'người đặt hàng',
  `number_documentary` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'số công văn',
  `product_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'tên sản phẩm',
  `quantity_order` int(20) NULL DEFAULT NULL COMMENT 'số lượng đặt hàng',
  `active` bigint(20) NULL DEFAULT NULL,
  `tenant_id` bigint(20) NULL DEFAULT NULL,
  `status` bigint(20) NULL DEFAULT NULL COMMENT 'trạng thái đặt hàng: (1-đặt hàng, 2-xác nhận, 3-đã hủy, 4- đang xử lý, 5- đang giao hàng, 6-hoàn thành',
  `order_date_web` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `request_date_web` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `product_id` bigint(20) NULL DEFAULT NULL COMMENT 'sản phẩm',
  `area_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `index_number` bigint(20) NULL DEFAULT 0,
  `order_id` bigint(20) NULL DEFAULT NULL COMMENT 'đơn hàng đã duyệt',
  `approved_status` int(5) NULL DEFAULT NULL,
  `code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `order_quantity` decimal(15, 0) NULL DEFAULT 0,
  `document_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `order_code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `receive_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `receive_address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `receive_phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `transfer_quantity` decimal(15, 0) NULL DEFAULT 0,
  `exported_quantity` decimal(15, 0) NULL DEFAULT 0,
  `create_date` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 226 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;


CREATE TABLE `base_user_area`  (
`id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `area_id` bigint(20) NULL DEFAULT NULL,
	 PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

alter table base_users add column note varchar(500) default null;

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'request_view', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xem yêu cầu đặt hàng', 'priv_Quản lý_Đơn hàng_Xem Yêu cầu đặt hàng', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('request_create', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Tạo yêu cầu đặt hàng', 'priv_Quản lý_Đơn hàng_Tạo Yêu cầu đặt hàng', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('request_edit', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Sửa yêu cầu đặt hàng', 'priv_Quản lý_Đơn hàng_Sửa Yêu cầu đặt hàng', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('request_delete', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xóa yêu cầu đặt hàng', 'priv_Quản lý_Đơn hàng_Xóa Yêu cầu đặt hàng', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'request_validate', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xác nhận yêu cầu đặt hàng', 'priv_Quản lý_Đơn hàng_Xác nhận yêu cầu đặt hàng', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'request_cancel', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Hủy yêu cầu đặt hàng', 'priv_Quản lý_Đơn hàng_Hủy yêu cầu đặt hàng', 0, 0);

update base_privileges set display_name='Xem yêu cầu xuất kho',
category_name='priv_Quản lý_Đơn hàng_Xem yêu cầu xuất kho'  where display_name='Xem đơn hàng';

update base_privileges set display_name='Tạo yêu cầu xuất kho',
category_name='priv_Quản lý_Đơn hàng_Tạo yêu cầu xuất kho'  where display_name='Tạo đơn hàng';

update base_privileges set display_name='Xóa yêu cầu xuất kho',
category_name='priv_Quản lý_Đơn hàng_Xóa yêu cầu xuất kho'  where display_name='Xóa đơn hàng';

update base_privileges set display_name='Sửa yêu cầu xuất kho',
category_name='priv_Quản lý_Đơn hàng_Sửa yêu cầu xuất kho'  where display_name='Sửa đơn hàng';

update base_privileges set display_name='Xem yêu cầu xuất kho',
category_name='priv_Quản lý_Đơn hàng_Xem yêu cầu xuất kho'  where display_name='Xem yêu cầu xuất kho';

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'approved_view', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xem đơn hàng đã duyệt', 'priv_Quản lý_Đơn hàng_Xem đơn hàng đã duyệt', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('approved_create', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Tạo đơn hàng đã duyệt', 'priv_Quản lý_Đơn hàng_Tạo đơn hàng đã duyệt', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('approved_edit', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Sửa đơn hàng đã duyệt', 'priv_Quản lý_Đơn hàng_Sửa đơn hàng đã duyệt', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ('approved_delete', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xóa đơn hàng đã duyệt', 'priv_Quản lý_Đơn hàng_Xóa đơn hàng đã duyệt', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'approved_validate', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Xác nhận yêu cầu đặt hàng', 'priv_Quản lý_Đơn hàng_Xác nhận đơn hàng đã duyệt', 0, 0);

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'approved_cancel', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Hủy yêu cầu đặt hàng', 'priv_Quản lý_Đơn hàng_Hủy đơn hàng đã duyệt', 0, 0);


DROP TABLE IF EXISTS `base_logs`;
CREATE TABLE `base_logs`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `object_id` bigint(20) NULL DEFAULT NULL,
  `object` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `action` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `content` text CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL,
  `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created` bigint(20) NULL DEFAULT NULL,
  `updated` bigint(20) NULL DEFAULT NULL,
  `active` tinyint(4) NULL DEFAULT 1,
  `type` tinyint(1) NULL DEFAULT NULL,
  `tenant_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;

alter table master_product add column name varchar(255) default null;

alter table master_product add column contract_id bigint(20) default null;
alter table master_product add column contract_name varchar(255) default null;

alter table dac_transfers add column order_id bigint(20) default null;

alter table master_devices add column imported_province_stock tinyint(1) default 0;
create view PROVINCE_STOCK_IMPORT as select distinct(device_id)  from master_device_history where action_type = 1;
update master_devices a, PROVINCE_STOCK_IMPORT b
set a.imported_province_stock = 1
where  a.id = b.device_id;

alter table master_devices add column order_id bigint(20) default null;
alter table dac_transfer_items add column request_id bigint(20) default null;
alter table dac_transfer_items add column request_number varchar(255) default null;
alter table master_devices  add column request_id bigint(20) default null;

alter table master_device_history add column request_id bigint(20) default null;
alter table master_device_history add column order_id bigint(20) default null;
alter table master_devices add column transfer_item_id bigint(20) default null;

update master_devices a, dac_transfer_items b
set a.transfer_item_id = b.id
where a.inventory_transfer_number = b.inventory_transfer_number;

INSERT INTO `dac`.`base_privileges`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `display_name`, `category_name`, `tenant_id`, `special`) VALUES ( 'request_status', NULL, 'admin', NULL, 1580890568804, NULL, 1, 'Báo cáo tình trạng đơn hàng', 'priv_Quản lý_Báo cáo_Báo cáo tình trạng đơn hàng', 0, 0);

alter table dac_transfer_items add column state int(5) default 1;

update dac_transfer_items a, dac_transfers b
set a.state = b.state
where a.transfer_id = b.id;

INSERT INTO `dac`.`master_area`(`id`, `name`, `code`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`) VALUES (99, 'Tất cả', 'ALL', NULL, NULL, NULL, NULL, NULL, NULL);


INSERT INTO `dac`.`master_product`(`id`, `internal_reference`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `contract_id`, `contract_name`) VALUES (1, NULL, 1649400543757, 1649400543757, 'admin', NULL, 1, 1, 'Wifi Mesh', 2, '0107/2021/VNPT TECH-VNPT VNP/WIFI MESH');
INSERT INTO `dac`.`master_product`(`id`, `internal_reference`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `contract_id`, `contract_name`) VALUES (2, NULL, 1649400559377, 1649400559377, 'admin', NULL, 1, 1, 'Camera Indoor', 1, '0301/2022/VNPT TECH-VNPT VNP/CAMERA');
INSERT INTO `dac`.`master_product`(`id`, `internal_reference`, `created`, `updated`, `created_by`, `updated_by`, `active`, `tenant_id`, `name`, `contract_id`, `contract_name`) VALUES (3, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'Camera Outdoor', 1, '0301/2022/VNPT TECH-VNPT VNP/CAMERA');

update master_product_manufacturers set dac_product_id = 2 where internal_reference in ('HY5NSU5N000003NP','HY5NSU5N000018NP','HY5NSU5N000035NP');
update master_product_manufacturers set dac_product_id = 3 where internal_reference in ('HY5NSU5N000017NP','HY5NSU5N000033NP');
update master_product_manufacturers set dac_product_id = 1 where internal_reference in ('HY5N5N5N000001NP','HY5N5N5N000008NP');