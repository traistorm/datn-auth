create table man_realtime_fpy
(
    id             bigint auto_increment
        primary key,
    line_code      varchar(255)                         null,
    line_name      varchar(255)                         null,
    product_code   varchar(255)                         null,
    product_name   varchar(255)                         null,
    operation_code varchar(255)                         null,
    operation_name varchar(255)                         null,
    station_id     bigint                               null,
    station_name   varchar(255)                         null,
    daily_qty      bigint                               null,
    real_fpy       bigint                               null,
    created_by     varchar(255) collate utf8_unicode_ci null,
    updated_by     varchar(255) collate utf8_unicode_ci null,
    created        bigint                               null,
    updated        bigint                               null,
    active         tinyint default 1                    null,
    tenant_id      bigint  default 0                    null
);
create table realtime_error
(
    id              bigint auto_increment
        primary key,
    line_code       varchar(255)                         null,
    line_name       varchar(255)                         null,
    product_code    varchar(255)                         null,
    product_name    varchar(255)                         null,
    operation_code  varchar(255)                         null,
    operation_name  varchar(255)                         null,
    test_item       varchar(255)                         null,
    number_of_error bigint                               null,
    accumulation    bigint                               null,
    created_by      varchar(255) collate utf8_unicode_ci null,
    updated_by      varchar(255) collate utf8_unicode_ci null,
    created         bigint                               null,
    updated         bigint                               null,
    active          tinyint default 1                    null,
    tenant_id       bigint  default 0                    null
);


