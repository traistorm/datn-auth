ALTER TABLE master_devices add column pricing_price decimal(15,0) default 0;
ALTER TABLE master_devices add column name varchar(255) default null;
ALTER TABLE master_devices add column reuse_date bigint(20) default null;
ALTER TABLE master_devices add column guarantee_fix_date bigint(20) default null;
ALTER TABLE master_devices add column sold_out_date bigint(20) default null;
ALTER TABLE master_devices add column vnpt_tech_return_date bigint(20) default null;