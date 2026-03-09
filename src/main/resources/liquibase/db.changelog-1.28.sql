alter table master_devices add column product_description varchar(255) default null;
alter table master_device_history add column product_description bigint(255) default null;