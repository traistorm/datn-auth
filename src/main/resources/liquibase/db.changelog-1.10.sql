ALTER TABLE master_devices add column deployment_date bigint(20) default null;
ALTER TABLE master_devices add column guarantee_complete_date bigint(20) default null;
ALTER TABLE master_devices add column grap_day int(5) default 0;


ALTER TABLE master_device_history add column pricing_price decimal(15,0) default 0;
ALTER TABLE master_device_history add column name varchar(255) default null;
ALTER TABLE master_device_history add column reuse_date bigint(20) default null;
ALTER TABLE master_device_history add column guarantee_fix_date bigint(20) default null;
ALTER TABLE master_device_history add column sold_out_date bigint(20) default null;
ALTER TABLE master_device_history add column vnpt_tech_return_date bigint(20) default null;
ALTER TABLE master_device_history add column deployment_date bigint(20) default null;
ALTER TABLE master_device_history add column guarantee_complete_date bigint(20) default null;
ALTER TABLE master_device_history add column grap_day int(5) default 0;