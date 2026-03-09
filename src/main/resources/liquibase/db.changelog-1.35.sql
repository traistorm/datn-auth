CREATE TABLE `warranty` (
                            `id` bigint(20) NOT NULL AUTO_INCREMENT,
                            `warranty_code` bigint(20) DEFAULT NULL,
                            `additional_req` varchar(255) DEFAULT NULL,
                            `receive_date` bigint(20) DEFAULT NULL,
                            `return_date` bigint(20) DEFAULT NULL,
                            `warranty_type` int(4) DEFAULT NULL,
                            `status` int(4) DEFAULT NULL,
                            `serial_number` varchar(255) DEFAULT NULL,
                            `device_id` bigint(20) DEFAULT NULL,
                            `created` bigint(20) DEFAULT NULL,
                            `updated` bigint(20) DEFAULT NULL,
                            `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
                            `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
                            `active` tinyint(1) DEFAULT NULL,
                            `tenant_id` bigint(20) DEFAULT NULL,
                            PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=872 DEFAULT CHARSET=utf8;