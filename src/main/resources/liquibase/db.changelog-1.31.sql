ALTER TABLE dac_transfers ADD COLUMN exported_date BIGINT(20) DEFAULT NULL;
ALTER TABLE dac_transfers ADD COLUMN total_quantity decimal(15,0) DEFAULT 0;