ALTER TABLE `master_contract` ADD COLUMN `total_quantity` decimal(15,0) COMMENT 'Tổng số lượng sản phẩm' ;
ALTER TABLE `master_contract` ADD COLUMN `exported_quantity` decimal(15,0) COMMENT 'Tổng số lượng sản phẩm đã xuất' ;
ALTER TABLE `master_contract` ADD COLUMN `description` varchar(255)  COMMENT 'Mô tả';

ALTER TABLE `dac_transfers` ADD COLUMN `department_representative` varchar(255)  COMMENT 'Đại diện phòng';
ALTER TABLE `dac_transfers` ADD COLUMN `warehouse_representative` varchar(255)  COMMENT 'Đại diện kho',
ALTER TABLE `dac_transfers` ADD COLUMN `bill_maker` varchar(255)  COMMENT 'Người lập phiếu';