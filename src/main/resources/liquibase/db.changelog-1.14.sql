ALTER TABLE dac_transfer_items add column project_name varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL;
ALTER TABLE dac_transfer_items add column customer_name varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL;
ALTER TABLE dac_transfer_items add column contract_name varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL;
ALTER TABLE dac_transfer_items add column accounting_code varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL;
ALTER TABLE dac_transfer_items add column po varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL;
ALTER TABLE dac_transfer_items add column internal_reference varchar(20) COLLATE utf8_unicode_ci DEFAULT NULL;
ALTER TABLE dac_transfer_items add column product_description varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL;

ALTER TABLE dac_transfer_items add column project_id bigint(20)  DEFAULT NULL;
ALTER TABLE dac_transfer_items add column customer_id bigint(20)  DEFAULT NULL;
ALTER TABLE dac_transfer_items add column contract_id bigint(20)  DEFAULT NULL;
ALTER TABLE dac_transfer_items add column order_date bigint(20)  DEFAULT NULL;

ALTER TABLE master_device_history add column export_location_code varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL;
ALTER TABLE master_device_history add column export_location_name varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL;
