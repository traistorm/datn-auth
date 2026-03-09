
ALTER TABLE report_device_subscription CHANGE  COLUMN area_name current_area_name VARCHAR(50);
alter table dac_stock add column area_name varchar(255) default null;

