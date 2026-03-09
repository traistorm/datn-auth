CREATE TABLE `man_working_mode` (
                                    `id` bigint(20) NOT NULL,
                                    `name` varchar(255) DEFAULT NULL,
                                    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
ALTER TABLE `man_shift` DROP COLUMN `name`;
ALTER TABLE `man_shift` ADD COLUMN `working_mode_id`;