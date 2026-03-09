ALTER TABLE `base_roles` ADD COLUMN `qc_level` int(11) DEFAULT NULL;
ALTER TABLE `base_roles` ADD COLUMN `qc_create_level` varchar(10) COLLATE utf8_unicode_ci DEFAULT NULL;

INSERT INTO `base_roles`( `name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `type`, `organization_id`, `tenant_id`, `display_name`, `qc_level`, `qc_create_level`) VALUES ('ROLE_SMARTQC', 'Hệ thống Smart QC', NULL, NULL, NULL, NULL, 1, 1, 1, 1, 'Hệ thống Smart QC', NULL, NULL);

INSERT INTO `base_roles`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `type`, `organization_id`, `tenant_id`, `display_name`, `qc_level`, `qc_create_level`) VALUES ('ROLE_QC_PM', 'Hệ thống Smart QC', 'system', 'admin', NULL, 1719303674164, 1, 0, 1, 1, 'PM (SmartQC)', 1, '[1,2,4]');

INSERT INTO `base_roles`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `type`, `organization_id`, `tenant_id`, `display_name`, `qc_level`, `qc_create_level`) VALUES ( 'ROLE_QC_SUBPM', 'Hệ thống Smart QC', 'system', 'admin', NULL, 1719303694898, 1, 0, 1, 1, 'SubPM (SmartQC)', 2, '[3]');

INSERT INTO `base_roles`(`name`, `description`, `created_by`, `updated_by`,
                         `created`, `updated`, `active`, `type`, `organization_id`, `tenant_id`, `display_name`, `qc_level`, `qc_create_level`) VALUES ('ROLE_QC_EMPLOYEE', 'Hệ thống Smart QC', 'system', NULL, NULL, NULL, 1, 0, 1, 1, 'Đội thi công (SmartQC)', 3, NULL);

INSERT INTO `base_roles`(`name`, `description`, `created_by`, `updated_by`, `created`, `updated`, `active`, `type`, `organization_id`, `tenant_id`, `display_name`, `qc_level`, `qc_create_level`) VALUES ('ROLE_QC_CUSTOMER', 'Hệ thống Smart QC', 'system', NULL, NULL, NULL, 1, 0, 1, 1, 'Khách hàng (SmartQC)', 4, NULL);