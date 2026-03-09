alter table dac_transfer_items add column area_accounting_code  varchar(255) default null;
alter table dac_transfer_items add column inventory_request_transfer_number  varchar(255) default null;
alter table dac_transfer_items add column request_date  bigint(20) default null;
alter table dac_transfers add column inventory_request_transfer_number  varchar(255) default null;
alter table dac_transfers add column request_date  bigint(20) default null;