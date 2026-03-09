CREATE TABLE `contract_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
   `contract_id` bigint(20) DEFAULT NULL,
   `category_id` bigint(20) DEFAULT NULL,
   `warranty_period` int(4) DEFAULT NULL,
    `quantity` bigint(20) DEFAULT NULL,
    `created` bigint(20) DEFAULT NULL,
    `created_by` varchar(255) DEFAULT NULL,
    `updated` bigint(20) DEFAULT NULL,
    `updated_by` varchar(255) DEFAULT NULL,
    `active` tinyint(1) DEFAULT NULL,
    `tenant_id` bigint(20) DEFAULT NULL,
    `category_name` varchar(255) DEFAULT NULL,
    `export_quantity` bigint(20) DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

ALTER TABLE `master_contract`
   ADD COLUMN `customer_name` varchar(255)  COMMENT 'Tên khách hàng',
   ADD COLUMN `customer_id` bigint(20)  COMMENT 'id khách hàng',
   ADD COLUMN `implementation_date` bigint(20)  COMMENT 'ngày triển khai hợp đồng',
ADD COLUMN `end_date` bigint(20)  COMMENT 'ngày triển khai hợp đồng';

ALTER TABLE `dac_request` ADD COLUMN `contract_id` bigint(20)  ;

ALTER TABLE `dac_orders` ADD COLUMN  `accounting_code` varchar(50) COMMENT 'Mã kế toán' ;