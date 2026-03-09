CREATE TABLE `man_quality` (
                               `id` bigint(20) NOT NULL AUTO_INCREMENT,
                               `created_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
                               `updated_by` varchar(255) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
                               `created` bigint(20) DEFAULT NULL,
                               `updated` bigint(20) DEFAULT NULL,
                               `active` tinyint(4) DEFAULT '1',
                               `tenant_id` bigint(20) DEFAULT '0',
                               `quality_index` int(11) DEFAULT NULL,
                               `device_model_id` bigint(20) DEFAULT NULL,
                               `device_model_name` varchar(255) DEFAULT NULL,
                               `target` double DEFAULT NULL,
                               `unique_index` varchar(255) DEFAULT NULL,
                               `stage_name` varchar(255) DEFAULT NULL,
                               PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;