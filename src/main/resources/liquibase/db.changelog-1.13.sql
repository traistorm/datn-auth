DROP TABLE IF EXISTS `dac_transfers`;
CREATE TABLE `dac_transfers` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_by` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updated_by` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created` bigint(20) DEFAULT NULL,
  `updated` bigint(20) DEFAULT NULL,
  `active` tinyint(4) DEFAULT '1',
  `tenant_id` bigint(20) DEFAULT '0',
  `code` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `project_name` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `project_id` bigint(20) DEFAULT NULL,
  `contract_name` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `contract_id` bigint(20) DEFAULT NULL,
  `customer_name` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `customer_id` bigint(20) DEFAULT NULL,
  `accounting_code` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `po` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `description` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `order_date` bigint(20) DEFAULT NULL,
  `internal_reference` varchar(20) COLLATE utf8_unicode_ci DEFAULT NULL,
  `product_description` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `state` int(5) DEFAULT 1,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;


DROP TABLE IF EXISTS `dac_transfer_items`;
CREATE TABLE `dac_transfer_items` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_by` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updated_by` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created` bigint(20) DEFAULT NULL,
  `updated` bigint(20) DEFAULT NULL,
  `active` tinyint(4) DEFAULT '1',
  `tenant_id` bigint(20) DEFAULT '0',
  `transfer_id` bigint(20) DEFAULT '0',
  `transfer_code` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `area_id` bigint(20) DEFAULT NULL,
  `area_name` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `order_quantity` decimal(15,0) DEFAULT 0,
  `exported_quantity` decimal(15,0) DEFAULT 0,
  `receive_date` bigint(20) DEFAULT NULL,
  `real_receive_date` bigint(20) DEFAULT NULL,
  `inventory_transfer_id` bigint(20) DEFAULT NULL,
  `inventory_transfer_number` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

