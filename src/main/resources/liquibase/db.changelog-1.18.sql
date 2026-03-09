Alter table master_devices add column pricing_complete_date bigint(20) default null;
Alter table master_device_history add column pricing_complete_date bigint(20) default null;