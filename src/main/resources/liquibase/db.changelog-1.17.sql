DROP TABLE IF EXISTS `report_device_subscription`;
CREATE TABLE `report_device_subscription` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_by` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updated_by` varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created` bigint(20) DEFAULT NULL,
  `updated` bigint(20) DEFAULT NULL,
  `active` tinyint(4) DEFAULT '1',
  `tenant_id` bigint(20) DEFAULT '0',
  `date` bigint(20) DEFAULT NULL,
  `device_subscription_active` bigint(20) DEFAULT NULL,
  `area_id` bigint(20) DEFAULT NULL,
  `pricing_code` varchar(20) COLLATE utf8_unicode_ci DEFAULT NULL,
  `project_id` bigint(20) DEFAULT NULL,
  `contract_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;
