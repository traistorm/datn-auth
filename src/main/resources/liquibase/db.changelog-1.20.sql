
ALTER TABLE master_devices add column extend_date bigint(20) default null;
ALTER TABLE master_device_history add column extend_date bigint(20) default null;
