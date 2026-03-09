ALTER TABLE dac_transfer_items add column exported_transfer_ids varchar(255) COLLATE utf8_unicode_ci DEFAULT NULL;

INSERT INTO `dac`.`base_users`
( `email`, `password`, `created_by`, `updated_by`, `created`, `updated`, `active`, `activated`,
 `activation_token`, `activation_token_created`, `forgot_password_token`, `forgot_password_token_created`,
 `first_name`, `last_name`, `lang_key`, `address`, `phone`, `department`, `user_avatar`, `full_name`,
 `jwt_token`, `tenant_id`)
VALUES ( 'inventory', '$2a$10$p/A/BPCIXciQQv3nD76X..XfBrqVeXCB.49r.CZvK1vXw2d2TvMJe',
NULL, NULL, NULL, NULL, '1', NULL, NULL, NULL, NULL, NULL, 'Erp Inventory', '', NULL, NULL, NULL, NULL, NULL, 'Erp Inventory', NULL, '1');