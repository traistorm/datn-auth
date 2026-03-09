alter table master_devices add column pricing_restore_date bigint(20) default null;
alter table master_device_history add column pricing_restore_date bigint(20) default null;