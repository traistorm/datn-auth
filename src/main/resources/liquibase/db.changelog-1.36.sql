alter table master_product_manufacturers add column category_id bigint(20) default null;

alter table master_devices add column device_model_id bigint(20) default null;
alter table master_devices add column device_type_id bigint(20) default null;
alter table master_devices add column device_trade_id bigint(20) default null;

alter table dac_transfer_items add column device_model_id bigint(20) default null;
alter table dac_transfer_items add column device_type_id bigint(20) default null;
alter table dac_transfer_items add column device_trade_id bigint(20) default null;
alter table dac_transfer_items add column device_model varchar(255) default null;
alter table dac_transfer_items add column device_type varchar(255) default null;
alter table dac_transfer_items add column trade_name varchar(255) default null;
alter table master_devices add column device_model varchar(255) default null;
alter table master_devices add column device_type varchar(255) default null;
alter table master_devices add column trade_name varchar(255) default null;
alter table master_devices add column order_code varchar(255) default null;
update master_devices a, master_product_manufacturers b
set a.device_trade_id = b.category_id
where a.product_name = b.internal_reference;

update master_devices a,
(select a.id as trade_id,a.name as trade_name, b.id as device_type_id, b.name as device_type, c.id as device_model_id, c.name as device_model  from master_category a
left join master_category b on a.parent_id = b.id
left join master_category c on b.parent_id = c.id
where a.`level` = 3) b
set a.trade_name= b.trade_name, a.device_type_id = b.device_type_id, a.device_type =b.device_type, a.device_model_id = b.device_model_id, a.device_model = b.device_model
where a.device_trade_id = b.trade_id;

update dac_transfer_items a, master_product_manufacturers b
set a.device_trade_id = b.category_id, a.trade_name = b.trade_name,
a.device_type_id = b.device_type_id,a.device_type = b.device_type,
a.device_model_id = b.device_model_id,a.device_model = b.device_model
where a.internal_reference = b.internal_reference;

alter table dac_orders add column device_model varchar(255) default null;
alter table dac_orders add column device_model_id bigint(20) default null;

alter table dac_orders add column total_order decimal(15,0) default null;
alter table dac_orders add column total_exported decimal(15,0) default null;

alter table dac_request add column device_model_name varchar(255) default null;
alter table dac_request add column device_model_id bigint(20) default null;
alter table dac_request add column accounting_code VARCHAR(255) default null;

alter table dac_request add column customer_id bigint(20) default null;
alter table dac_request add column customer_name varchar(255) default null;

alter table dac_request add column receive_date bigint(20) default null;
alter table dac_request add column real_receive_date bigint(20) default null;

alter table dac_request add column device_type_id int(10) default null;
alter table dac_request add column device_trade_id int(10) default null;
alter table dac_request add column device_type varchar(100) default null;
alter table dac_request add column trade_name varchar(100) default null;
alter table dac_request add column internal_reference varchar(20) default null;



update master_devices a, dac_orders b
set a.order_code = b.code
where a.order_id = b.id;

alter table dac_request add column warranty_device decimal(15,0) default 0;
alter table dac_request add column warranty_complete_device decimal(15,0) default 0;
alter table dac_request add column contract_name varchar(255) default null;
update dac_request a, master_contract b
set a.contract_name  = b.name
where a.contract_id = b.id;

alter table master_devices add column replace_serial varchar(50) default null;
alter table master_devices add column origin_device_id bigint(20) default null;

update master_devices set state =1 where active_date is not null;

CREATE VIEW warranty_newest as
select w.* from warranty w
inner join (select max(id) as id from warranty group by serial_number) w2 on w.id = w2.id;