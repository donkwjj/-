CREATE DATABASE IF NOT EXISTS product_info_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE product_info_system;

CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(64) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    real_name VARCHAR(64) NOT NULL,
    role_code VARCHAR(32) NOT NULL,
    email VARCHAR(128) NULL,
    phone VARCHAR(32) NULL,
    status TINYINT NOT NULL DEFAULT 1,
    login_fail_count INT NOT NULL DEFAULT 0,
    last_login_time DATETIME NULL,
    last_login_ip VARCHAR(64) NULL,
    created_by BIGINT NULL,
    created_at DATETIME NOT NULL,
    updated_by BIGINT NULL,
    updated_at DATETIME NOT NULL,
    remark VARCHAR(255) NULL,
    deleted TINYINT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS sys_login_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(64) NOT NULL,
    login_result VARCHAR(16) NOT NULL,
    fail_reason VARCHAR(255) NULL,
    ip_address VARCHAR(64) NULL,
    user_agent VARCHAR(500) NULL,
    login_at DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS sys_operation_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NULL,
    username VARCHAR(64) NULL,
    module_name VARCHAR(64) NOT NULL,
    biz_type VARCHAR(64) NOT NULL,
    biz_id VARCHAR(64) NULL,
    request_uri VARCHAR(255) NULL,
    request_method VARCHAR(16) NULL,
    request_params JSON NULL,
    response_data JSON NULL,
    operation_result VARCHAR(16) NOT NULL,
    error_msg VARCHAR(1000) NULL,
    ip_address VARCHAR(64) NULL,
    operated_at DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS device (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_code VARCHAR(64) NOT NULL UNIQUE,
    name VARCHAR(128) NOT NULL,
    model VARCHAR(128) NOT NULL UNIQUE,
    device_type VARCHAR(32) NOT NULL,
    status VARCHAR(32) NOT NULL,
    ascription VARCHAR(64) NULL,
    card_type VARCHAR(32) NULL,
    type_code VARCHAR(32) NULL,
    sub_type VARCHAR(32) NULL,
    classify INT NULL,
    pn VARCHAR(64) NULL,
    description TEXT NULL,
    slot INT NULL,
    image_path VARCHAR(255) NULL,
    created_by BIGINT NULL,
    updated_by BIGINT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    deleted TINYINT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS device_desc_master (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL,
    core_num INT NULL,
    period1 INT NULL,
    period2 INT NULL,
    period3 INT NULL,
    period4 INT NULL,
    support_axis1 INT NULL,
    support_axis2 INT NULL,
    support_axis3 INT NULL,
    support_axis4 INT NULL,
    axis INT NULL,
    gpi INT NULL,
    gpo INT NULL,
    au_adc INT NULL,
    au_dac INT NULL,
    au_encoder_ex INT NULL,
    au_trigger INT NULL,
    axis_act_torque INT NULL,
    axis_act_vel INT NULL,
    axis_adc INT NULL,
    axis_alarm INT NULL,
    axis_arrive INT NULL,
    axis_clear INT NULL,
    axis_dac INT NULL,
    axis_driver_follow_error INT NULL,
    axis_enable INT NULL,
    axis_encoder INT NULL,
    axis_home INT NULL,
    axis_lmt_negative INT NULL,
    axis_lmt_positive INT NULL,
    axis_prf_pos INT NULL,
    axis_prf_torque INT NULL,
    axis_prf_vel INT NULL,
    axis_pulse INT NULL,
    ext_ai INT NULL,
    ext_ao INT NULL,
    ext_di INT NULL,
    ext_do INT NULL,
    laser INT NULL,
    mpg_di INT NULL,
    mpg_encoder INT NULL,
    pos_compare INT NULL,
    scan_crd INT NULL,
    trigger_num INT NULL,
    remark VARCHAR(255) NULL,
    UNIQUE KEY uk_device_desc_master_device_id (device_id)
);

CREATE TABLE IF NOT EXISTS device_desc_slave (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL,
    slave_type VARCHAR(64) NULL,
    io_count INT NULL,
    ai_count INT NULL,
    ao_count INT NULL,
    di_count INT NULL,
    do_count INT NULL,
    comm_protocol VARCHAR(64) NULL,
    comm_address VARCHAR(64) NULL,
    comm_rate VARCHAR(64) NULL,
    resource_desc TEXT NULL,
    remark VARCHAR(255) NULL,
    UNIQUE KEY uk_device_desc_slave_device_id (device_id)
);

CREATE TABLE IF NOT EXISTS device_desc_subboard (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL,
    subboard_type VARCHAR(64) NULL,
    mainboard_model VARCHAR(128) NULL,
    interface_type VARCHAR(64) NULL,
    resource_desc TEXT NULL,
    install_slot_rule VARCHAR(255) NULL,
    remark VARCHAR(255) NULL,
    UNIQUE KEY uk_device_desc_subboard_device_id (device_id)
);

CREATE TABLE IF NOT EXISTS device_desc_master_bus (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL,
    bus_index INT NOT NULL,
    net_type VARCHAR(32) NULL,
    core VARCHAR(32) NULL,
    ext_mdl TINYINT NOT NULL DEFAULT 0,
    remark VARCHAR(255) NULL,
    UNIQUE KEY uk_device_bus (device_id, bus_index)
);

CREATE TABLE IF NOT EXISTS device_attachment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    file_type VARCHAR(32) NOT NULL,
    file_format VARCHAR(32) NULL,
    file_path VARCHAR(500) NOT NULL,
    file_size BIGINT NULL,
    file_md5 VARCHAR(64) NULL,
    remark VARCHAR(255) NULL,
    uploaded_by BIGINT NULL,
    uploaded_at DATETIME NOT NULL,
    deleted TINYINT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS device_xml_generate_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL,
    generate_no VARCHAR(64) NOT NULL UNIQUE,
    xml_file_name VARCHAR(255) NOT NULL,
    xml_file_path VARCHAR(500) NOT NULL,
    xml_file_size BIGINT NULL,
    generate_status VARCHAR(32) NOT NULL,
    fail_reason VARCHAR(500) NULL,
    source_snapshot JSON NULL,
    generated_by BIGINT NULL,
    generated_at DATETIME NOT NULL,
    deleted TINYINT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS device_publish_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL,
    process_no VARCHAR(64) NOT NULL UNIQUE,
    current_step VARCHAR(32) NOT NULL,
    process_status VARCHAR(32) NOT NULL,
    publish_remark VARCHAR(255) NULL,
    upload_remark VARCHAR(255) NULL,
    confirm_remark VARCHAR(255) NULL,
    requested_by BIGINT NULL,
    requested_at DATETIME NOT NULL,
    completed_at DATETIME NULL
);

INSERT INTO device (
    device_code, name, model, device_type, status, ascription, card_type, type_code, sub_type,
    classify, pn, description, slot, image_path, created_by, updated_by, created_at, updated_at, deleted
)
SELECT 'DEV-1001', 'Demo Master Controller', 'MC-1000', 'MASTER', 'ACTIVE', 'Motion', 'Main', 'M01', 'A01',
       1, 'PN-1000', 'Seed device for XML and publish demo', 1, NULL, NULL, NULL, NOW(), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM device WHERE device_code = 'DEV-1001');

INSERT INTO device_desc_master (device_id, core_num, axis, gpi, gpo, trigger_num, remark)
SELECT d.id, 4, 16, 32, 32, 8, 'Seed master description'
FROM device d
WHERE d.device_code = 'DEV-1001'
  AND NOT EXISTS (SELECT 1 FROM device_desc_master m WHERE m.device_id = d.id);

INSERT INTO device_desc_master_bus (device_id, bus_index, net_type, core, ext_mdl, remark)
SELECT d.id, 1, 'EtherCAT', '1', 0, 'Default bus'
FROM device d
WHERE d.device_code = 'DEV-1001'
  AND NOT EXISTS (SELECT 1 FROM device_desc_master_bus b WHERE b.device_id = d.id AND b.bus_index = 1);
