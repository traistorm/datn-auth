
ALTER TABLE master_devices add column apartment_id int(10) default null;
ALTER TABLE master_devices add column apartment_code varchar(50) default null;
ALTER TABLE master_devices add column apartment_name varchar(255) default null;

ALTER TABLE master_device_history add column apartment_id int(10) default null;
ALTER TABLE master_device_history add column apartment_code varchar(50) default null;
ALTER TABLE master_device_history add column apartment_name varchar(255) default null;

