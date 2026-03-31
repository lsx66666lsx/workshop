/*
 Navicat Premium Dump SQL

 Source Server         : 测试
 Source Server Type    : MySQL
 Source Server Version : 80039 (8.0.39-30)
 Source Host           : 192.168.187.113:3306
 Source Schema         : xxm_workshop

 Target Server Type    : MySQL
 Target Server Version : 80039 (8.0.39-30)
 File Encoding         : 65001

 Date: 14/08/2025 17:13:11
*/
CREATE DATABASE IF NOT EXISTS xxm_workshop CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

use xxm_workshop;

-- ----------------------------
-- Table structure for t_bank_info
-- ----------------------------
DROP TABLE IF EXISTS t_bank_info;
create table if not exists xxm_workshop.t_bank_info
(
    id                   int auto_increment comment '主键ID'
    primary key,
    bank_number          int                                not null comment '银行编号',
    bank_name            varchar(128)                       not null comment '银行名称',
    area_director_id     int                                not null comment '大区负责人ID',
    operation_manager_id int                                not null comment '运营经理ID',
    comment              text                               null comment '备注信息',
    operation_status     tinyint                            not null comment '0-接入中、1-POC中、2-运营中、3-暂时失败、4-已失败、5-已失败待回款、6-复活中',
    release_version      varchar(128)                       not null comment '当前系统的发布版本',
    use_status           tinyint  default 1                 not null comment '0-已删除，1-正常使用',
    is_deploy_smart      tinyint                            null comment '是否部署智能质检 0-否，1-是',
    created_by           varchar(64)                        not null comment '创建人',
    created_time         datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    update_by            varchar(64)                        not null comment '更新人',
    modified_time        datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    constraint uk_bank_number_name
    unique (bank_number, bank_name)
    )
    comment '银行信息表' collate = utf8mb4_unicode_ci
    row_format = DYNAMIC;

-- ----------------------------
-- Records of t_bank_info
-- ----------------------------

-- ----------------------------
-- Table structure for t_contact_info
-- ----------------------------
DROP TABLE IF EXISTS t_contact_info;
create table xxm_workshop.t_contact_info
(
    id           int auto_increment comment '主键ID'
        primary key,
    bank_id      int                                not null comment '银行ID',
    contact      varchar(64)                        not null comment '联系人',
    phone        varchar(32)                        not null comment '联系电话',
    department   varchar(32)                        not null comment '部门',
    address      text                               not null comment '地址',
    address_info text                               not null comment '详细地址补充信息',
    status       tinyint  default 1                 not null comment '状态 0-停用,1-普通联系人,2-默认联系人',
    comment      text                               null comment '联系人说明',
    created_by   varchar(64)                        not null comment '创建人',
    created_time datetime default CURRENT_TIMESTAMP not null comment '创建时间'
)
    comment '联系人管理表' collate = utf8mb4_unicode_ci
                           row_format = DYNAMIC;



-- ----------------------------
-- Records of t_contact_info
-- ----------------------------

-- ----------------------------
-- Table structure for t_contract_info
-- ----------------------------
DROP TABLE IF EXISTS t_contract_info;
create table xxm_workshop.t_contract_info
(
    id                   int auto_increment comment '主键ID'
        primary key,
    bank_id              int                                   not null comment '银行ID',
    contract_number      varchar(64)                           not null comment '合同编号',
    contract_name        varchar(255)                          not null comment '合同名称',
    contract_party       varchar(255)                          not null comment '合同签约方',
    contract_sign_date   date                                  not null comment '合同签约时间',
    settlement_mode      varchar(100)                          not null comment '合同约定结算模式',
    amount_mode          varchar(100)                          not null comment '合同预定金额模式',
    actual_amount        decimal(18, 2)                        not null comment '实际合同金额',
    sign_target          decimal(18, 2)                        not null comment '签约目标',
    is_archived          tinyint(1)  default 0                 not null comment '合同纸质原件是否已归档（0-否，1-是）',
    settlement_frequency varchar(50)                           not null comment '结算频率',
    business_terms       text                                  not null comment '详细商务条款',
    warranty_info        text                                  not null comment '质保金情况',
    service_start_date   date                                  not null comment '项目服务开始时间',
    contract_start_date  date                                  not null comment '合同开始时间',
    contract_end_date    date                                  not null comment '合同结束时间',
    robot_count          int                                   not null comment '机器人数量',
    status               tinyint     default 1                 not null comment '合同状态 0-停用，1-正常使用',
    created_by           varchar(64)                           not null comment '创建人',
    update_by            varchar(64) default ''                not null comment '更新人',
    create_time          datetime    default CURRENT_TIMESTAMP null comment '创建时间',
    modified_time        datetime    default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间',
    attachment_id        int                                   null comment '附件id',
    constraint uk_contract_number
        unique (contract_number)
)
    comment '合同信息表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

-- ----------------------------
-- Records of t_contract_info
-- ----------------------------

-- ----------------------------
-- Table structure for t_file
-- ----------------------------
DROP TABLE IF EXISTS t_file;
create table xxm_workshop.t_file
(
    id          int auto_increment comment '主键ID'
        primary key,
    bank_id     int                                not null comment '银行ID',
    file_name   varchar(128)                       not null comment '文件名称',
    file_path   varchar(256)                       not null comment '文件存储路径',
    file_type   varchar(64)                        not null comment '文件类型',
    status      tinyint  default 1                 not null comment '状态 0-未使用，1-使用',
    create_by   varchar(64)                        not null comment '创建人',
    create_time datetime default CURRENT_TIMESTAMP not null comment '创建时间'
)
    comment '文件管理表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;



-- ----------------------------
-- Records of t_file
-- ----------------------------

-- ----------------------------
-- Table structure for t_page_function
-- ----------------------------
DROP TABLE IF EXISTS t_page_function;
CREATE TABLE t_page_function
(
    id            int                                                            NOT NULL AUTO_INCREMENT COMMENT '主键',
    name          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci   NOT NULL COMMENT '名称',
    app_id        int                                                            NULL DEFAULT 1 COMMENT '应用id',
    parent_id     int                                                            NOT NULL COMMENT '父级ID',
    id_path       varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'ID路径（父节点-子节点id）',
    is_leaf       tinyint                                                        NOT NULL COMMENT '是否叶子节点(0否 1 是)',
    type          tinyint                                                        NOT NULL COMMENT '类型(1页面 2 功能)',
    url           varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '地址位置(页面：访问路径，功能：存放的位置)',
    api_pattern   text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci          NULL COMMENT '接口过滤pattern，多个回车分割-点击页面时，发送的请求',
    status        tinyint                                                        NOT NULL COMMENT '状态（-1 已删除 0 停用 1启用）',
    comments      varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '说明',
    created_time  datetime                                                       NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time datetime                                                       NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 51
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT = '页面功能表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_page_function
-- ----------------------------
INSERT INTO t_page_function
VALUES (1, '账号管理', 1, 0, '1', 0, 1, '/account/manage', NULL, 1, '账号管理页面', '2025-07-11 18:24:40',
        '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (2, '角色列表', 1, 0, '1,2', 0, 1, '/app/system_role', NULL, 1, '角色列表页面', '2025-07-11 18:24:40',
        '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (3, '查看角色名称列表', 1, 2, '1,2,3', 1, 2, NULL, '/api/v1/role/getRoleNameList', 1, '查看角色名称列表功能',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (4, '用户列表', 1, 1, '1,4', 0, 1, '/app/system_user', NULL, 1, '用户列表页面', '2025-07-11 18:24:40',
        '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (5, '查询用户列表', 1, 4, '1,4,5', 1, 2, NULL, '/api/v1/user/getUserList', 1, '查询用户列表功能',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (6, '新增角色', 1, 4, '1,4,6', 1, 2, NULL, '/api/v1/user/addUserInfo', 1, '新增角色功能', '2025-07-11 18:24:40',
        '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (7, '更新用户信息', 1, 4, '1,4,7', 1, 2, NULL, '/api/v1/user/updateUserInfo', 1, '更新用户信息功能',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (8, '删除用户信息', 1, 4, '1,4,8', 1, 2, NULL, '/api/v1/user/delUser', 1, '新增角色功能', '2025-07-11 18:24:40',
        '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (9, '查询角色信息', 1, 2, '1,2,9', 1, 2, NULL, '/api/v1/role/getRoleList', 1, '查询角色信息功能',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (10, '版本管理', 1, 0, '10', 0, 1, '/version/manage', NULL, 1, '版本管理', '2025-07-11 18:24:40',
        '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (11, '服务管理', 1, 10, '10,11', 0, 1, '/version/manage/service', NULL, 1, '服务管理', '2025-07-11 18:24:40',
        '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (12, '查询服务列表', 1, 11, '10,11,12', 1, 2, NULL, '/api/service/manage/getServiceList', 1, '查询服务列表',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (13, '添加服务列表', 1, 11, '10,11,13', 1, 2, NULL, '/api/service/manage/addServiceInfo', 1, '添加服务列表',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (14, '获取所有服务类型', 1, 11, '10,11,14', 1, 2, NULL, '/api/service/manage/getServiceType', 1,
        '获取所有服务类型', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (15, '更新服务信息', 1, 11, '10,11,15', 1, 2, NULL, '/api/service/manage/updateServiceInfo', 1, '更新服务信息',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (16, '发布版本管理', 1, 16, '10,16', 0, 1, '/version/manage/release', NULL, 1, '发布版本管理',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (17, '获取发布版本列表', 1, 16, '10,16,17', 1, 2, NULL, '/api/release/manage/getReleaseVersionList', 1,
        '获取发布版本列表', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (18, '添加发布版本', 1, 16, '10,16,18', 1, 2, NULL, '/api/release/manage/addReleaseVersion', 1, '添加发布版本',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (19, '更新发布版本', 1, 16, '10,16,19', 1, 2, NULL, '/api/release/manage/updateReleaseVersion', 1,
        '更新发布版本', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (20, '删除发布版本', 1, 16, '10,16,20', 1, 2, NULL, '/api/release/manage/delReleaseVersion', 1, '删除发布版本',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (21, '获取版本信息', 1, 16, '10,16,21', 1, 2, NULL, '/api/release/manage/getReleaseInfo', 1, '获取版本信息',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (22, '发布版本详情', 1, 22, '10,16,22', 0, 1, '/api/release/manage/getServiceList', NULL, 1, '发布版本详情',
        '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO t_page_function
VALUES (23, '查询每个服务类型的所有版本', 1, 22, '10,16,22,23', 1, 2, NULL, '/api/version/service/getServiceList', 1,
        '查询每个服务类型的所有版本', '2025-07-11 18:32:32', '2025-07-11 18:32:32');
INSERT INTO t_page_function
VALUES (24, '更新发布版本的服务类型版本', 1, 22, '10,16,22,24', 1, 2, NULL,
        '/api/version/service/updateServiceTypeVersion', 1, '更新发布版本的服务类型版本', '2025-07-11 18:32:32',
        '2025-07-11 18:32:32');
INSERT INTO t_page_function
VALUES (25, '获取发布版本的各服务信息', 1, 22, '10,16,22,25', 1, 2, NULL, '/api/version/service/getVersionServiceInfo', 1,
        '获取发布版本的各服务信息', '2025-07-11 18:32:32', '2025-07-11 18:32:32');
INSERT INTO t_page_function
VALUES (26, '获取所有页面功能', 1, 2, '1,2,27', 1, 2, NULL, '/api/v1/pageFunction/getPageFunctions', 1,
        '获取所有页面功能', '2025-07-11 18:38:48', '2025-07-11 18:38:48');
INSERT INTO t_page_function
VALUES (27, '获取角色页面功能关系列表', 1, 2, '1,2,27', 1, 2, NULL, '/api/v1/rolePageFunction/getRolePageFunctions', 1,
        '获取角色页面功能关系列表', '2025-07-11 18:38:48', '2025-07-11 18:38:48');
INSERT INTO t_page_function
VALUES (28, '银行管理', 1, 0, '28', 0, 1, '/bank/manage', NULL, 1, '银行管理', '2025-07-28 19:20:42',
        '2025-07-28 19:20:42');
INSERT INTO t_page_function
VALUES (29, '银行基本信息', 1, 28, '28,29', 0, 1, '/bank/manage/info', '', 1, '银行基本信息页面', '2025-07-28 19:20:59',
        '2025-07-28 19:20:59');
INSERT INTO t_page_function
VALUES (30, '联系人信息', 1, 28, '28,30', 0, 1, '/bank/manage/contact', '', 1, '联系人信息页面', '2025-07-28 19:21:14',
        '2025-07-28 19:21:14');
INSERT INTO t_page_function
VALUES (31, '合同信息', 1, 28, '28,31', 0, 1, '/bank/manage/contract', '', 1, '合同信息页面', '2025-07-28 19:21:23',
        '2025-07-28 19:21:23');
INSERT INTO t_page_function
VALUES (32, '上传文件', 1, 29, '28,29,32', 1, 2, '', '/api/file/upload', 1, '上传文件', '2025-07-28 19:32:39',
        '2025-07-28 19:32:39');
INSERT INTO t_page_function
VALUES (33, '查询指定角色下的用户名称', 1, 2, '1,2,33', 1, 2, NULL, '/api/v1/role/getRoleUserList', 1,
        '查询指定角色下的用户名称', '2025-07-29 13:39:03', '2025-07-29 13:39:03');
INSERT INTO t_page_function
VALUES (34, '添加银行信息', 1, 29, '28,29,34', 1, 2, NULL, '/api/bank/manage/addBankInfo', 1, '添加银行信息',
        '2025-07-29 15:16:01', '2025-07-29 15:16:01');
INSERT INTO t_page_function
VALUES (35, '更新银行信息', 1, 29, '28,29,35', 1, 2, NULL, '/api/bank/manage/updateBankInfo', 1, '更新银行信息',
        '2025-07-29 18:42:19', '2025-07-29 18:42:19');
INSERT INTO t_page_function
VALUES (36, '查询某银行所有的文件', 1, 29, '28,29,36', 1, 2, NULL, '/api/file/getFileList', 1, '查询某银行所有的文件',
        '2025-07-29 19:17:25', '2025-07-29 19:17:25');
INSERT INTO t_page_function
VALUES (37, '删除文件信息', 1, 29, '28,29,37', 1, 2, NULL, '/api/file/del', 1, '删除文件信息', '2025-07-30 09:38:47',
        '2025-07-30 09:38:47');
INSERT INTO t_page_function
VALUES (38, '获取银行基本信息', 1, 29, '28,29,38', 1, 2, NULL, '/api/bank/manage/getBankBasicInfo', 1, '获取银行详情',
        '2025-07-30 10:24:26', '2025-07-30 10:24:26');
INSERT INTO t_page_function
VALUES (39, '下载文件', 1, 29, '28,29,39', 1, 2, NULL, '/api/file/download', 1, '下载文件', '2025-07-30 11:10:43',
        '2025-07-30 11:10:43');
INSERT INTO t_page_function
VALUES (40, '查询联系人列表', 1, 30, '28,30,40', 1, 2, NULL, '/api/contact/manage/getContactList', 1, '查询联系人列表',
        '2025-07-30 14:59:14', '2025-07-30 14:59:14');
INSERT INTO t_page_function
VALUES (41, '增加联系人信息', 1, 30, '28,30,41', 1, 2, NULL, '/api/contact/manage/addContactInfo', 1, '增加联系人信息',
        '2025-07-30 15:36:11', '2025-07-30 15:36:11');
INSERT INTO t_page_function
VALUES (42, '更新联系人信息', 1, 30, '28,30,42', 1, 2, NULL, '/api/contact/manage/updateContactInfo', 1,
        '更新联系人信息', '2025-07-30 15:53:28', '2025-07-30 15:53:28');
INSERT INTO t_page_function
VALUES (43, '删除联系人信息', 1, 30, '28,30,43', 1, 2, NULL, '/api/contact/manage/delContactInfo', 1, '删除联系人信息',
        '2025-07-30 15:54:02', '2025-07-30 15:54:02');
INSERT INTO t_page_function
VALUES (44, '设置默认联系人', 1, 30, '28,30,44', 1, 2, NULL, '/api/contact/manage/defaultContact', 1, '设置默认联系人',
        '2025-07-30 16:30:51', '2025-07-30 16:30:51');
INSERT INTO t_page_function
VALUES (45, '查询合同列表', 1, 31, '28,31,45', 1, 2, NULL, '/api/contract/manage/getContractList', 1, '查询合同列表',
        '2025-07-30 18:35:32', '2025-07-30 18:35:32');
INSERT INTO t_page_function
VALUES (46, '添加合同信息', 1, 31, '28,31,46', 1, 2, NULL, '/api/contract/manage/addContractInfo', 1, '添加合同信息',
        '2025-07-30 18:35:32', '2025-07-30 18:35:32');
INSERT INTO t_page_function
VALUES (47, '更新合同列表', 1, 31, '28,31,47', 1, 2, NULL, '/api/contract/manage/updateContractInfo', 1, '更新合同列表',
        '2025-07-30 19:13:50', '2025-07-30 19:13:50');
INSERT INTO t_page_function
VALUES (48, '删除合同信息', 1, 31, '28,31,48', 1, 2, NULL, '/api/contract/manage/delContractInfo', 1, '删除合同信息',
        '2025-07-30 19:49:11', '2025-07-30 19:49:11');
INSERT INTO t_page_function
VALUES (49, '查询银行详情列表', 1, 29, '28,29,49', 1, 2, NULL, '/api/bank/manage/getBankDetailList', 1, '查询银行信息',
        '2025-07-31 15:56:16', '2025-07-31 15:56:16');
INSERT INTO t_page_function
VALUES (50, '删除银行信息', 1, 29, '28,29,50', 1, 2, NULL, '/api/bank/manage/delBankInfo', 1, '删除银行信息',
        '2025-07-31 16:24:05', '2025-07-31 16:24:05');

-- ----------------------------
-- Table structure for t_role
-- ----------------------------
DROP TABLE IF EXISTS t_role;
CREATE TABLE t_role
(
    id            int                                                          NOT NULL AUTO_INCREMENT COMMENT '主键',
    role_name     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
    code          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '编码',
    status        tinyint                                                      NOT NULL COMMENT '状态（-1 已删除 0 停用 1启用）',
    created_time  datetime                                                     NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time datetime                                                     NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (id) USING BTREE,
    UNIQUE INDEX uniq_role (role_name ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 9
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT = '角色表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_role
-- ----------------------------
INSERT INTO t_role
VALUES (1, '系统管理员', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO t_role
VALUES (2, '运维工程师', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO t_role
VALUES (3, '开发工程师', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO t_role
VALUES (4, '测试工程师', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO t_role
VALUES (5, '产品经理', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO t_role
VALUES (6, '运营经理', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO t_role
VALUES (7, 'AI优化师', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO t_role
VALUES (8, '大区负责人', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO t_role
VALUES (9, '前端工程师', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');

-- ----------------------------
-- Table structure for t_role_page_function
-- ----------------------------
DROP TABLE IF EXISTS t_role_page_function;
CREATE TABLE t_role_page_function
(
    id               int      NOT NULL AUTO_INCREMENT COMMENT '主键',
    role_id          int      NOT NULL COMMENT '角色ID',
    page_function_id int      NOT NULL COMMENT '页面功能ID',
    app_id           int      NULL DEFAULT 1 COMMENT '应用id',
    created_time     datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time    datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 78
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT = '角色页面功能关系表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_role_page_function
-- ----------------------------
INSERT INTO t_role_page_function
VALUES (28, 1, 1, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (29, 1, 2, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (30, 1, 3, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (31, 1, 4, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (32, 1, 5, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (33, 1, 6, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (34, 1, 7, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (35, 1, 8, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (36, 1, 9, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (37, 1, 10, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (38, 1, 11, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (39, 1, 12, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (40, 1, 13, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (41, 1, 14, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (42, 1, 15, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (43, 1, 16, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (44, 1, 17, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (45, 1, 18, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (46, 1, 19, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (47, 1, 20, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (48, 1, 21, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (49, 1, 22, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (50, 1, 23, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (51, 1, 24, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (52, 1, 25, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (53, 1, 26, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (54, 1, 27, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (55, 1, 28, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (56, 1, 29, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (57, 1, 30, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (58, 1, 31, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (59, 1, 32, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (60, 1, 33, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (61, 1, 34, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (62, 1, 35, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (63, 1, 36, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (64, 1, 37, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (65, 1, 38, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (66, 1, 39, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (67, 1, 40, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (68, 1, 41, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (69, 1, 42, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (70, 1, 43, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (71, 1, 44, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (72, 1, 45, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (73, 1, 46, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (74, 1, 47, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (75, 1, 48, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (76, 1, 49, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');
INSERT INTO t_role_page_function
VALUES (77, 1, 50, 1, '2025-08-14 16:57:38', '2025-08-14 16:57:38');

-- ----------------------------
-- Table structure for t_service_info
-- ----------------------------
DROP TABLE IF EXISTS t_service_info;
CREATE TABLE t_service_info
(
    id                  int                                                           NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    service_version     varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '服务版本',
    service_type        varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '服务类型',
    service_description text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci         NOT NULL COMMENT '服务说明',
    reference_version   text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci         NULL COMMENT '引用版本',
    created_by          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NOT NULL COMMENT '创建人',
    created_time        datetime                                                      NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id) USING BTREE,
    UNIQUE INDEX uniq_service_version_type (service_version ASC, service_type ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 12
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT = '服务信息表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_service_info
-- ----------------------------
INSERT INTO t_service_info
VALUES (1, 'V1.9.7.4.0', 'xjl-manage-f2e_v2', 'xjl-manage-f2e_v2的74版本', NULL, 'hzy', '2025-07-08 19:31:39');
INSERT INTO t_service_info
VALUES (2, 'V1.9.7.4.0', 'callout-mobile-fe', 'callout-mobile-fe的74版本', NULL, 'hzy', '2025-07-09 10:41:03');
INSERT INTO t_service_info
VALUES (3, 'V1.9.7.4.0', 'xxm-manage', 'xxm-manage的74版本', NULL, 'hzy', '2025-07-09 10:51:54');
INSERT INTO t_service_info
VALUES (4, 'V1.9.7.4.0', 'xxm-robot', 'xxm-robot的74版本', NULL, 'hzy', '2025-07-11 09:37:51');
INSERT INTO t_service_info
VALUES (5, 'V1.9.7.4.0', 'xxm-data-web', 'xxm-data-web的74版本', NULL, 'hzy', '2025-07-11 09:47:59');
INSERT INTO t_service_info
VALUES (6, 'V1.9.7.4.0', 'xxm-mercury', 'xxm-mercury的74版本', NULL, 'hzy', '2025-07-11 09:59:31');
INSERT INTO t_service_info
VALUES (7, 'V1.9.7.4.0', 'xxm-report', 'xxm-report的74版本', NULL, 'hzy', '2025-07-11 14:30:53');
INSERT INTO t_service_info
VALUES (8, 'V1.9.7.4.0', 'xxm-base-im', 'xxm-base-im的74版本', NULL, 'admin', '2025-07-14 09:36:09');
INSERT INTO t_service_info
VALUES (9, 'V1.9.7.4.0', 'xxm-sms', 'xxm-sms的74版本', NULL, 'admin', '2025-07-14 13:45:42');
INSERT INTO t_service_info
VALUES (10, 'V1.9.7.4.0', 'xxm-record-adapter', 'xxm-record-adapter的74版本', NULL, 'admin', '2025-07-14 13:45:42');

-- ----------------------------
-- Table structure for t_user
-- ----------------------------
DROP TABLE IF EXISTS t_user;
create table xxm_workshop.t_user
(
    id            int auto_increment comment '主键ID'
        primary key,
    user          varchar(128)                       not null comment '登录账号',
    password      varchar(128)                       not null comment '密码',
    name          varchar(128)                       null comment '用户名称',
    phone         varchar(128)                       null comment '电话号码',
    status        tinyint                            not null comment '状态 -1 已删除 0 停用 1  正常',
    created_time  datetime default CURRENT_TIMESTAMP null comment '创建时间',
    modified_time datetime default CURRENT_TIMESTAMP null comment '修改时间',
    wx_user_id    varchar(32)                        null comment '微信userId',
    constraint uniq_user
        unique (user),
    constraint uniq_wx_user
        unique (wx_user_id)
)
    comment '用户表' collate = utf8mb4_unicode_ci
                     row_format = DYNAMIC;



-- ----------------------------
-- Records of t_user
-- ----------------------------
INSERT INTO t_user
VALUES (1, 'admin', 'abcad7ce9377e7c631f202b1ea67f7a80559b323daa5351ab91c041636e5dad6', 'admin', '1234546', 1,
        '2025-07-11 18:20:27', '2025-07-11 18:20:27');
INSERT INTO t_user
VALUES (2, 'hzy', 'abcad7ce9377e7c631f202b1ea67f7a80559b323daa5351ab91c041636e5dad6', 'hzy', '123456', 1,
        '2025-07-11 18:20:47', '2025-07-11 18:20:47');
INSERT INTO t_user
VALUES (3, 'lsx', 'abcad7ce9377e7c631f202b1ea67f7a80559b323daa5351ab91c041636e5dad6', 'lsx', '123456', 1,
        '2025-07-11 18:20:47', '2025-07-11 18:20:47');
INSERT INTO t_user
VALUES (4, 'yjh', 'abcad7ce9377e7c631f202b1ea67f7a80559b323daa5351ab91c041636e5dad6', 'yjh', '123456', 1,
        '2025-07-11 18:20:47', '2025-07-11 18:20:47');

-- ----------------------------
-- Table structure for t_user_role
-- ----------------------------
DROP TABLE IF EXISTS t_user_role;
CREATE TABLE t_user_role
(
    id            int      NOT NULL AUTO_INCREMENT COMMENT '主键',
    user_id       int      NOT NULL COMMENT '用户ID',
    role_id       int      NOT NULL COMMENT '角色ID',
    status        tinyint  NULL DEFAULT 1 COMMENT '0 停用 1启用',
    created_time  datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (id) USING BTREE,
    INDEX t_user_role_userid_index (user_id ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 5
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT = '用户角色关系表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_user_role
-- ----------------------------
INSERT INTO t_user_role
VALUES (1, 1, 1, 1, '2025-07-13 21:53:43', '2025-07-13 21:53:43');
INSERT INTO t_user_role
VALUES (2, 2, 1, 1, '2025-07-13 21:53:43', '2025-07-13 21:53:43');
INSERT INTO t_user_role
VALUES (3, 3, 1, 1, '2025-07-13 21:53:43', '2025-07-13 21:53:43');
INSERT INTO t_user_role
VALUES (4, 4, 1, 1, '2025-07-13 21:53:43', '2025-07-13 21:53:43');

-- ----------------------------
-- Table structure for t_version_info
-- ----------------------------
DROP TABLE IF EXISTS t_version_info;
CREATE TABLE t_version_info
(
    id              int                                                           NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    release_version varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '发布版本',
    version_info    text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci         NOT NULL COMMENT '版本信息',
    package_addr    varchar(255)                       not null comment '安装包地址',
    status          tinyint                                                       NOT NULL DEFAULT 0 COMMENT '开发服务打包，1：沙箱环境部署，2-沙箱环境验收，3-沙箱环境验收不通过，4-已发版',
    created_by      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NOT NULL COMMENT '创建人',
    created_time    datetime                                                      NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NOT NULL COMMENT '更新人',
    modified_time   datetime                                                      NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    comment         text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci         NULL COMMENT '备注',
    PRIMARY KEY (id) USING BTREE,
    UNIQUE INDEX uniq_release_version (release_version ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 20
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT = '版本管理表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_version_info
-- ----------------------------

-- ----------------------------
-- Table structure for t_version_service
-- ----------------------------
DROP TABLE IF EXISTS t_version_service;
CREATE TABLE t_version_service
(
    id                 int                                                           NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    release_version_id int                                                           NOT NULL COMMENT '发布版本ID',
    service_version    varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '服务版本',
    service_type       varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '服务类型',
    release_version_module  tinyint                       null comment '所属发版模块：1-象小秘系统，2-QA模型,3-ASR模型,4-TTS模型',
    created_by         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NOT NULL COMMENT '创建人',
    created_time       datetime                                                      NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id) USING BTREE,
    INDEX idx_release_version (release_version_id ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 45
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT = '版本服务表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_version_service
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;

DROP TABLE IF EXISTS t_accept_form;
create table xxm_workshop.t_accept_form
(
    id             int auto_increment comment '主键ID'
        primary key,
    work_order_id  int                                not null comment '关联的工单ID',
    accept_type    tinyint                            not null comment '验收类型：1-测试环境验收，2-生产环境验收',
    acceptor       varchar(64)                        null comment '验收人',
    overall_remark text                               null comment '整体备注',
    overall_result tinyint                            not null comment '整体验收结果：1-通过，0-不通过',
    created_time   datetime default CURRENT_TIMESTAMP null comment '创建时间',
    updated_time   datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间'
)
    comment '生产环境验收单' collate = utf8mb4_unicode_ci
                             row_format = DYNAMIC;



DROP TABLE IF EXISTS t_accept_item;
create table xxm_workshop.t_accept_item
(
    id             int auto_increment comment '主键ID'
        primary key,
    accept_form_id int          not null comment '关联的验收单ID',
    item_index     int          not null comment '验收项序号 (1-16)',
    item_result    tinyint      not null comment '单项结果: 1=通过, 0=不通过, -1=不涉及',
    item_remark    varchar(255) null comment '单项备注'
)
    comment '验收项明细表' collate = utf8mb4_unicode_ci
                           row_format = DYNAMIC;

create index idx_accept_form_id
    on xxm_workshop.t_accept_item (accept_form_id);




DROP TABLE IF EXISTS t_work_order;
create table xxm_workshop.t_work_order
(
    id                  int auto_increment comment 'ID，主键'
        primary key,
    order_number        char(16)                           not null comment '工单编号',
    type                tinyint                            not null comment '工单类型：1-首次部署, 2-版本升级, 3-场景制作',
    bank_id             int                                not null comment '银行ID',
    bank_contact        varchar(64)                        not null comment '行方联系人',
    bank_contact_phone  varchar(32)                        not null comment '行方联系人电话',
    bank_manager_id     int                                not null comment '银行运营经理ID',
    director_id         int                                not null comment '工单负责人ID',
    biz_id              int                                null comment '场景id',
    engineer_id         int                                null comment '摸象工程人员',
    deploy_address      varchar(256)                       not null comment '部署实施地址',
    plan_deploy_time    date                               not null comment '计划部署日期',
    test_deploy_time    date                               null comment '测试实际部署日期',
    product_deploy_time date                               null comment '生产实际部署日期',
    is_deploy_test      tinyint                            not null comment '是否部署测试场景,0-否,1-是',
    remark              text                               null comment '工单备注',
    attachment_id       int                                null comment '账号清单文件id',
    server              text                               null comment '服务器需求',
    status              tinyint                            not null comment '工单状态:0-已取消，1-已完成，2-待审批，3-审批未通过，4-待测试环境部署，5-待测试环境验收，6-测试环境验收未通过，7-待生产环境部署，8-待生产环境验收，9-生产环境验收未通过',
    xxm_version_id			int								null comment '象小秘系统版本id',
    qa_version_id			int							    null comment 'QA模型版本id',
    asr_version_id			int								null comment 'ASR模型版本id',
    tts_version_id			int								null comment 'TTS模型版本id',
    creator             varchar(64)                        null comment '创建人',
    create_time         datetime default CURRENT_TIMESTAMP null comment '创建时间',
    updater             varchar(64)                        null comment '更新人',
    update_time         datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间',
    creator_id          int                                null comment '创建人id',
    constraint idx_order_number
        unique (order_number)
)
    comment '工单基本信息表' collate = utf8mb4_unicode_ci
                             row_format = DYNAMIC;

create index idx_status
    on xxm_workshop.t_work_order (status);



DROP TABLE IF EXISTS t_attachment;
create table xxm_workshop.t_attachment
(
    id              int auto_increment comment '主键ID'
        primary key,
    bank_id         int                                null comment '银行id',
    work_order_id   int                                null comment '工单ID,为0则表示是临时文件',
    attachment_type tinyint                            not null comment '附件类型：1-普通附件，2-测试部署安装包，3-生产部署安装包，4-清单文件，5-合同附件',
    file_name       varchar(255)                       not null comment '文件名',
    file_path       varchar(255)                       not null comment '文件存储路径',
    create_time     datetime default CURRENT_TIMESTAMP null comment '创建时间',
    status          tinyint                            not null comment '状态：0-未使用，1-使用中',
    update_time     datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间'
)
    comment '工单附件表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create index idx_work_order_id
    on xxm_workshop.t_attachment (work_order_id);



DROP TABLE IF EXISTS t_dynamic;
create table xxm_workshop.t_dynamic
(
    id             int auto_increment comment '主键'
        primary key,
    bank_id        int                                null comment '银行id',
    work_order_id  int                                null comment '工单ID',
    operate_time   datetime default CURRENT_TIMESTAMP null comment '操作时间',
    attachment_id  int                                null comment '上传附件的id',
    operate_info   varchar(500)                       null comment '操作信息',
    accept_form_id int                                null comment '验收单id'
)
    comment '动态表' collate = utf8mb4_unicode_ci
                     row_format = DYNAMIC;

create index idx_bank_id
    on xxm_workshop.t_dynamic (bank_id);

create index idx_work_order_id
    on xxm_workshop.t_dynamic (work_order_id);



DROP TABLE IF EXISTS t_line_resource;
create table xxm_workshop.t_line_resource
(
    id             int auto_increment comment '主键'
        primary key,
    bank_id        int          null comment '银行id',
    work_order_id  int          null comment '关联的工单ID',
    display_number varchar(32)  null comment '外显号码',
    line_type      varchar(32)  not null comment '线路类型',
    concurrency    int          not null comment '线路并发数',
    remark         varchar(255) null comment '备注信息'
)
    comment '线路资源表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create index idx_work_order_id
    on xxm_workshop.t_line_resource (work_order_id);



DROP TABLE IF EXISTS t_server_device;
create table xxm_workshop.t_server_device
(
    id           int auto_increment comment '主键'
        primary key,
    bank_id      int          not null comment '关联的银行ID',
    device_name  varchar(128) not null comment '设备名称',
    ip_address   varchar(128) not null comment 'IP地址',
    purpose      varchar(128) null comment '设备用途',
    cpu          varchar(128) not null comment 'CPU',
    gpu          varchar(128) null comment 'GPU',
    memory       varchar(128) not null comment '内存',
    disk         varchar(100) not null comment '硬盘',
    username     varchar(64)  null comment '用户名',
    password     varchar(64)  null comment '密码',
    login_method varchar(32)  null comment '登录方式',
    remark       varchar(255) null comment '备注信息'
)
    comment '服务器设备表' collate = utf8mb4_unicode_ci
                           row_format = DYNAMIC;

create index idx_work_order_id
    on xxm_workshop.t_server_device (bank_id);



DROP TABLE IF EXISTS t_voice_resource;
create table xxm_workshop.t_voice_resource
(
    id              int auto_increment comment '主键ID'
        primary key,
    bank_id         int         null comment '银行id',
    work_order_id   int         null comment '关联的工单ID',
    asr_vendor      tinyint     not null comment 'ASR厂商：1-思必驰, 2-科大讯飞, 3-摸象',
    asr_concurrency int         not null comment 'ASR并发数',
    tts_vendor      tinyint     not null comment 'TTS厂商：0-不需要，1-思必驰, 2-科大讯飞, 3-摸象',
    tts_concurrency int         not null comment 'TTS并发数',
    is_gpu          tinyint     null comment '是否拥有GPU：0-否，1-是',
    is_headset      tinyint     not null comment '是否需要提供耳麦：0-否，1-是',
    headset_desc    varchar(64) null comment '耳麦说明',
    phone_type      tinyint     not null comment '电话类型：1-Linphone,2-MicroSIP,3-小象通，4-硬电话',
    remark          text        null comment '局点备注',
    xxm_version_id	int			null comment '象小秘系统版本id',
    qa_version_id		int			null comment 'QA模型版本id',
    asr_version_id	int			null comment 'ASR模型版本id',
    tts_version_id	int			null comment 'TTS模型版本id'
)
    comment '语音资源表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create index idx_bank_id
    on xxm_workshop.t_voice_resource (bank_id);

create index idx_work_order_id
    on xxm_workshop.t_voice_resource (work_order_id);

DROP TABLE IF EXISTS t_network;
create table xxm_workshop.t_network
(
    id          int auto_increment comment '主键'
        primary key,
    bank_id     int         not null comment '关联的银行ID',
    ip_source   varchar(32) not null comment '源ip',
    port_source varchar(32) not null comment '源端口',
    nat_before  varchar(32) not null comment 'NAT前',
    ip_target   varchar(32) not null comment '目的ip',
    port_target varchar(32) not null comment '目的端口',
    nat_after   varchar(32) not null comment 'NAT后',
    func        text        null comment '作用'
)
    comment '网络表' collate = utf8mb4_unicode_ci
                     row_format = DYNAMIC;

create index idx_work_order_id
    on xxm_workshop.t_network (bank_id);

DROP TABLE IF EXISTS t_path_variable;
create table xxm_workshop.t_path_variable
(
    id                 int auto_increment comment '主键ID'
        primary key,
    release_version_id int                                not null comment '发布版本ID',
    field              varchar(64)                        not null comment '变量字段',
    value              text                               not null comment '匹配值',
    create_time        datetime default CURRENT_TIMESTAMP null comment '创建时间',
    update_time        datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间'
)
    comment '环境变量表' collate = utf8mb4_unicode_ci;

create index idx_release_version_id
    on xxm_workshop.t_path_variable (release_version_id);

