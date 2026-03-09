CREATE TABLE `man_shift` (
                             `id` bigint(20) NOT NULL AUTO_INCREMENT,
                             `name` varchar(50) DEFAULT NULL,
                             `shift` varchar(255) DEFAULT NULL,
                             `start_time` varchar(10) DEFAULT NULL,
                             `end_time` varchar(10) DEFAULT NULL,
                             `total_time` bigint(255) DEFAULT NULL,
                             `active` tinyint(4) DEFAULT NULL,
                             `updated` bigint(20) DEFAULT NULL,
                             `created` bigint(20) DEFAULT NULL,
                             `created_by` varchar(255) DEFAULT NULL,
                             `updated_by` varchar(255) DEFAULT NULL,
                             `tenant_id` bigint(20) DEFAULT NULL,
                             PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=63 DEFAULT CHARSET=utf8;
CREATE TABLE `man_break_time` (
                                  `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                  `type` varchar(255) DEFAULT NULL,
                                  `start_time` varchar(10) DEFAULT NULL,
                                  `end_time` varchar(10) DEFAULT NULL,
                                  `total_time` bigint(20) DEFAULT NULL,
                                  `shift_id` bigint(255) DEFAULT NULL,
                                  `active` tinyint(4) DEFAULT NULL,
                                  `updated` bigint(20) DEFAULT NULL,
                                  `created` bigint(20) DEFAULT NULL,
                                  `created_by` varchar(255) DEFAULT NULL,
                                  `updated_by` varchar(255) DEFAULT NULL,
                                  `tenant_id` bigint(20) DEFAULT NULL,
                                  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8;