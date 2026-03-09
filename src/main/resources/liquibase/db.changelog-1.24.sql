ALTER TABLE master_devices add column location_change_date bigint(20) default null;
ALTER TABLE master_device_history add column location_change_date bigint(20) default null;

ALTER TABLE master_devices add column deployment_export_date bigint(20) default null;
ALTER TABLE master_device_history add column deployment_export_date bigint(20) default null;

SET FOREIGN_KEY_CHECKS=0;

truncate table base_privileges;
INSERT INTO `base_privileges` VALUES ('1', 'user_view', null, 'admin', null, '1580890568804', null, '1', 'Xem người dùng', 'priv_Quản lý_Người dùng_Xem người dùng', '0', '0');
INSERT INTO `base_privileges` VALUES ('2', 'user_create', null, 'admin', null, '1580890568804', null, '1', 'Tạo người dùng', 'priv_Quản lý_Người dùng_Tạo người dùng', '0', '0');
INSERT INTO `base_privileges` VALUES ('3', 'user_delete', null, 'admin', null, '1580890568804', null, '1', 'Xóa người dùng', 'priv_Quản lý_Người dùng_Xóa người dùng', '0', '0');
INSERT INTO `base_privileges` VALUES ('4', 'user_edit', null, 'admin', null, '1580890568804', null, '1', 'Sửa người dùng', 'priv_Quản lý_Người dùng_Sửa người dùng', '0', '0');
INSERT INTO `base_privileges` VALUES ('5', 'role_view', null, 'admin', null, '1580890568804', null, '1', 'Xem vai trò', 'priv_Quản lý_Vai trò_Xem vai trò', '0', '0');
INSERT INTO `base_privileges` VALUES ('6', 'role_create', null, 'admin', null, '1580890568804', null, '1', 'Tạo vai trò', 'priv_Quản lý_Vai trò_Tạo vai trò', '0', '0');
INSERT INTO `base_privileges` VALUES ('7', 'role_delete', null, 'admin', null, '1580890568804', null, '1', 'Xóa vai trò', 'priv_Quản lý_Vai trò_Xóa vai trò', '0', '0');
INSERT INTO `base_privileges` VALUES ('8', 'role_edit', null, 'admin', null, '1580890568804', null, '1', 'Sửa vai trò', 'priv_Quản lý_Vai trò_Sửa vai trò', '0', '0');
INSERT INTO `base_privileges` VALUES ('9', 'privilege_view', null, 'admin', null, '1580890568804', null, '1', 'Xem quyền', 'priv_Quản lý_Quyền_Xem quyền', '0', '0');
INSERT INTO `base_privileges` VALUES ('191', 'transfer_view', null, 'admin', null, '1580890568804', null, '1', 'Xem đơn hàng', 'priv_Quản lý_Đơn hàng_Xem đơn hàng', '0', '0');
INSERT INTO `base_privileges` VALUES ('192', 'transfer_create', null, 'admin', null, '1580890568804', null, '1', 'Tạo đơn hàng', 'priv_Quản lý_Đơn hàng_Tạo đơn hàng', '0', '0');
INSERT INTO `base_privileges` VALUES ('193', 'transfer_delete', null, 'admin', null, '1580890568804', null, '1', 'Xóa đơn hàng', 'priv_Quản lý_Đơn hàng_Xóa đơn hàng', '0', '0');
INSERT INTO `base_privileges` VALUES ('194', 'transfer_edit', null, 'admin', null, '1580890568804', null, '1', 'Sửa đơn hàng', 'priv_Quản lý_Đơn hàng_Sửa đơn hàng', '0', '0');
INSERT INTO `base_privileges` VALUES ('195', 'device_view', null, 'admin', null, '1580890568804', null, '1', 'Xem thiết bị', 'priv_Quản lý_Thiết bị_Xem thiết bị', '0', '0');
INSERT INTO `base_privileges` VALUES ('196', 'device_history_view', null, 'admin', null, '1580890568804', null, '1', 'Xem lịch sử', 'priv_Quản lý_Thiết bị_Xem lịch sử', '0', '0');
INSERT INTO `base_privileges` VALUES ('203', 'report_device_active', null, 'admin', null, '1580890568804', null, '1', 'Thiết bị kích hoạt', 'priv_Quản lý_Báo cáo_Thiết bị kích hoạt', '0', '0');
INSERT INTO `base_privileges` VALUES ('204', 'report_device_summary', null, 'admin', null, '1580890568804', null, '1', 'Tổng hợp thiết bị', 'priv_Quản lý_Báo cáo_Tổng hợp thiết bị', '0', '0');
INSERT INTO `base_privileges` VALUES ('205', 'report_form_1', null, 'admin', null, '1580890568804', null, '1', 'Báo cáo biểu 1 HĐ', 'priv_Quản lý_Báo cáo_Báo cáo biểu 1 HĐ', '0', '0');
INSERT INTO `base_privileges` VALUES ('206', 'report_form_2', null, 'admin', null, '1580890568804', null, '1', 'Báo cáo biểu 2 HĐ', 'priv_Quản lý_Báo cáo_Báo cáo biểu 2 HĐ', '0', '0');
INSERT INTO `base_privileges` VALUES ('207', 'report_form_3', null, 'admin', null, '1580890568804', null, '1', 'Báo cáo biểu 3 HĐ', 'priv_Quản lý_Báo cáo_Báo cáo biểu 3 HĐ', '0', '0');
INSERT INTO `base_privileges` VALUES ('208', 'report_form_3_table', null, 'admin', null, '1580890568804', null, '1', 'Báo cáo biểu 3 HĐ - Bảng kê', 'priv_Quản lý_Báo cáo_Báo cáo biểu 3 HĐ - Bảng kê', '0', '0');


