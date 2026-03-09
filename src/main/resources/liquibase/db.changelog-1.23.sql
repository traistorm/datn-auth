
ALTER TABLE master_devices add column import_date bigint(20) default null;
ALTER TABLE master_device_history add column import_date bigint(20) default null;

