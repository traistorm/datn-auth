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
) ENGINE=InnoDB AUTO_INCREMENT=59 DEFAULT CHARSET=utf8;