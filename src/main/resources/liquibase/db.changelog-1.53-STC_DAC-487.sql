create table man_realtime_completed
(
    id                    bigint auto_increment
        primary key,
    line_code             varchar(255)                         null,
    product_code          varchar(255)                         null,
    operation_code        varchar(255)                         null,
    line_name             varchar(255)                         null,
    product_name          varchar(255)                         null,
    operation_name        varchar(255)                         null,
    production_order_code varchar(255)                         null,
    completed_quantity    bigint                               null,
    total_quantity        bigint                               null,
    created_by            varchar(255) collate utf8_unicode_ci null,
    updated_by            varchar(255) collate utf8_unicode_ci null,
    created               bigint                               null,
    updated               bigint                               null,
    active                tinyint default 1                    null,
    tenant_id             bigint  default 0                    null
);
create table man_realtime_wip
(
    id             bigint auto_increment
        primary key,
    line_code      varchar(255)                         null,
    product_code   varchar(255)                         null,
    operation_code varchar(255)                         null,
    line_name      varchar(255)                         null,
    product_name   varchar(255)                         null,
    operation_name varchar(255)                         null,
    wip            bigint                               null,
    created_by     varchar(255) collate utf8_unicode_ci null,
    updated_by     varchar(255) collate utf8_unicode_ci null,
    created        bigint                               null,
    updated        bigint                               null,
    active         tinyint default 1                    null,
    tenant_id      bigint  default 0                    null
);

