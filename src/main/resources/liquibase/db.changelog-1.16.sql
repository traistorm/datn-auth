
alter table master_devices add column transfer_id bigint(20) DEFAULT NULL;
alter table master_devices add column lot_id bigint(20) DEFAULT NULL;