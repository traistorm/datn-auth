create table man_realtime_hour
(
    id             bigint auto_increment
        primary key,
    line_code      varchar(255)                         null,
    product_code   varchar(255)                         null,
    operation_code varchar(255)                         null,
    line_name      varchar(255)                         null,
    product_name   varchar(255)                         null,
    operation_name varchar(255)                         null,
    plan_quantity  bigint                               null,
    real_quantity  bigint                               null,
    shift_id       bigint                               null,
    routing_id     bigint                               null,
    time_point     varchar(20)                          null,
    created_by     varchar(255) collate utf8_unicode_ci null,
    updated_by     varchar(255) collate utf8_unicode_ci null,
    created        bigint                               null,
    updated        bigint                               null,
    active         tinyint default 1                    null,
    tenant_id      bigint  default 0                    null
);


ALTER TABLE `man_routing_detail` ADD COLUMN `end_routing` bit  COMMENT 'trạm cuối routing',
ALTER TABLE `man_routing_detail` ADD COLUMN `end_stage` bit  COMMENT 'trạm cuối công đoạn';