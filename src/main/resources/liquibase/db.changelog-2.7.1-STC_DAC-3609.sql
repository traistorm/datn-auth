DROP TABLE IF EXISTS `base_department_prefix_range`;
CREATE TABLE `base_department_prefix_range`
(
    `id`                    BIGINT(20) NOT NULL AUTO_INCREMENT,
    `document_prefix_start` DECIMAL(20, 0) DEFAULT NULL COMMENT 'Giá trị bắt đầu dải số',
    `document_prefix_end`   DECIMAL(20, 0) DEFAULT NULL COMMENT 'Giá trị kết thúc dải số',
    `priority`              BIGINT(20) DEFAULT NULL COMMENT 'Độ ưu tiên',
    `department_id`         BIGINT(20) DEFAULT NULL COMMENT 'ID phòng ban',
    `document_prefix_used`  JSON           DEFAULT NULL COMMENT 'Các số đã sử dụng trong dải (mảng)',

    `created`               bigint(20) DEFAULT NULL,
    `updated`               bigint(20) DEFAULT NULL,
    `created_by`            varchar(250)   DEFAULT NULL,
    `updated_by`            varchar(250)   DEFAULT NULL,
    `active`                tinyint(4) DEFAULT NULL,
    `tenant_id`             bigint(20) DEFAULT NULL,
    PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=112 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;


DROP TABLE IF EXISTS base_position;
CREATE TABLE `base_position`
(
    `id`         bigint(20) NOT NULL AUTO_INCREMENT,
    `name`       varchar(255) DEFAULT NULL COMMENT 'Tên chức vụ',

    `created`    bigint(20) DEFAULT NULL,
    `updated`    bigint(20) DEFAULT NULL,
    `created_by` varchar(250) DEFAULT NULL,
    `updated_by` varchar(250) DEFAULT NULL,
    `active`     tinyint(4) DEFAULT NULL,
    `tenant_id`  bigint(20) DEFAULT NULL,
    PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=112 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;

truncate base_position;
INSERT INTO base_position
    (id, name, created, updated, created_by, updated_by, active, tenant_id)
VALUES (1, 'Lãnh đạo công ty', 1759301299999, 1759301299999, 'admin', 'admin', 1, null),
       (2, 'Lãnh đạo đơn vị', 1759301299999, 1759301299999, 'admin', 'admin', 1, null),
       (3, 'Nhân viên', 1759301299999, 1759301299999, 'admin', 'admin', 1, null);

DROP TABLE IF EXISTS base_user_position;
CREATE TABLE `base_user_position`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT,
    `user_id`     bigint(20) NOT NULL COMMENT 'Id user',
    `position_id` bigint(20) NOT NULL COMMENT 'Id phòng ban',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3327 DEFAULT CHARSET=utf8;

-- Xóa các quyền liên quan đến phòng ban
DELETE
FROM base_privileges
WHERE name IN ('user_department_detail', 'user_department_view', 'user_department_create', 'user_department_edit',
               'user_department_delete', 'user_department_history', 'user_department_export');

-- Thêm lại quyền phòng ban
INSERT INTO base_privileges
(name, description, created_by, updated_by, created, updated, active,
 display_name, category_name, tenant_id, special)
VALUES ('user_department_view', NULL, 'admin', NULL, 1580890568804, NULL, 1,
        'Xem phòng ban', 'priv_Quản lý_Phòng ban_Xem phòng ban', 0, 0),

       ('user_department_create', NULL, 'admin', NULL, 1580890568804, NULL, 1,
        'Tạo phòng ban', 'priv_Quản lý_Phòng ban_Tạo phòng ban', 0, 0),

       ('user_department_edit', NULL, 'admin', NULL, 1580890568804, NULL, 1,
        'Sửa phòng ban', 'priv_Quản lý_Phòng ban_Sửa phòng ban', 0, 0),

       ('user_department_import', NULL, 'admin', NULL, 1580890568804, NULL, 1,
        'Nhập phòng ban', 'priv_Quản lý_Phòng ban_Nhập phòng ban', 0, 0),

       ('user_department_export', NULL, 'admin', NULL, 1580890568804, NULL, 1,
        'Xuất phòng ban', 'priv_Quản lý_Phòng ban_Xuất phòng ban', 0, 0),

       ('user_department_delete', NULL, 'admin', NULL, 1580890568804, NULL, 1,
        'Xóa phòng ban', 'priv_Quản lý_Phòng ban_Xóa phòng ban', 0, 0)
;