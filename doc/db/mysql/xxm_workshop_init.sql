DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user`
(
    `id`            int                                                           NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user`          varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '登录账号',
    `password`      varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
    `name`          varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户名称',
    `phone`         varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电话号码',
    `status`        tinyint                                                       NOT NULL COMMENT '状态 -1 已删除 0 停用 1  正常',
    `created_time`  datetime                                                      NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `modified_time` datetime                                                      NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `uniq_user` (`user` ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 4
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_user
-- ----------------------------
INSERT INTO `t_user` VALUES (1, 'admin', 'abcad7ce9377e7c631f202b1ea67f7a80559b323daa5351ab91c041636e5dad6', 'admin', '1234546', 1, '2025-07-11 18:20:27', '2025-07-11 18:20:27');
INSERT INTO `t_user` VALUES (3, 'hzy', 'abcad7ce9377e7c631f202b1ea67f7a80559b323daa5351ab91c041636e5dad6', 'hzy', '123456', 1, '2025-07-11 18:20:47', '2025-07-11 18:20:47');


DROP TABLE IF EXISTS `t_user_role`;
CREATE TABLE `t_user_role`
(
    `id`            int      NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id`       int      NOT NULL COMMENT '用户ID',
    `role_id`       int      NOT NULL COMMENT '角色ID',
    `status`        tinyint  NULL DEFAULT 1 COMMENT '0 停用 1启用',
    `created_time`  datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `modified_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (`id`) USING BTREE,
    INDEX `t_user_role_userid_index` (`user_id` ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 3
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户角色关系表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_user_role
-- ----------------------------
INSERT INTO `t_user_role` VALUES (1, 1, 1, 1, '2025-07-13 21:53:43', '2025-07-13 21:53:43');
INSERT INTO `t_user_role` VALUES (2, 3, 1, 1, '2025-07-13 21:53:43', '2025-07-13 21:53:43');



DROP TABLE IF EXISTS `t_role`;
CREATE TABLE `t_role`
(
    `id`            int                                                          NOT NULL AUTO_INCREMENT COMMENT '主键',
    `role_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '名称',
    `code`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '编码',
    `status`        tinyint                                                      NOT NULL COMMENT '状态（-1 已删除 0 停用 1启用）',
    `created_time`  datetime                                                     NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `modified_time` datetime                                                     NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `uniq_role` (`role_name` ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 8
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_role
-- ----------------------------
INSERT INTO `t_role` VALUES (1, '系统管理员', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO `t_role` VALUES (2, '运维工程师', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO `t_role` VALUES (3, '开发工程师', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO `t_role` VALUES (4, '测试工程师', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO `t_role` VALUES (5, '产品经理', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO `t_role` VALUES (6, '运营经理', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');
INSERT INTO `t_role` VALUES (7, 'AI优化师', 'default_role_type', 1, '2025-07-11 18:22:46', '2025-07-11 18:22:46');

DROP TABLE IF EXISTS `t_role_page_function`;
CREATE TABLE `t_role_page_function`
(
    `id`               int      NOT NULL AUTO_INCREMENT COMMENT '主键',
    `role_id`          int      NOT NULL COMMENT '角色ID',
    `page_function_id` int      NOT NULL COMMENT '页面功能ID',
    `app_id`           int      NULL DEFAULT 1 COMMENT '应用id',
    `created_time`     datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `modified_time`    datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 28
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色页面功能关系表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_role_page_function
-- ----------------------------
INSERT INTO xxm_workshop.t_role_page_function (role_id, page_function_id, app_id)
VALUES
    (1, 1, 1),
    (1, 2, 1),
    (1, 3, 1),
    (1, 4, 1),
    (1, 5, 1),
    (1, 6, 1),
    (1, 7, 1),
    (1, 8, 1),
    (1, 9, 1),
    (1, 10, 1),
    (1, 11, 1),
    (1, 12, 1),
    (1, 13, 1),
    (1, 14, 1),
    (1, 15, 1),
    (1, 16, 1),
    (1, 17, 1),
    (1, 18, 1),
    (1, 19, 1),
    (1, 20, 1),
    (1, 21, 1),
    (1, 22, 1),
    (1, 23, 1),
    (1, 24, 1),
    (1, 25, 1),
    (1, 26, 1),
    (1, 27, 1);

DROP TABLE IF EXISTS `t_page_function`;
CREATE TABLE `t_page_function`
(
    `id`            int                                                            NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci   NOT NULL COMMENT '名称',
    `app_id`        int                                                            NULL DEFAULT 1 COMMENT '应用id',
    `parent_id`     int                                                            NOT NULL COMMENT '父级ID',
    `id_path`       varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'ID路径（父节点-子节点id）',
    `is_leaf`       tinyint                                                        NOT NULL COMMENT '是否叶子节点(0否 1 是)',
    `type`          tinyint                                                        NOT NULL COMMENT '类型(1页面 2 功能)',
    `url`           varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '地址位置(页面：访问路径，功能：存放的位置)',
    `api_pattern`   text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci          NULL COMMENT '接口过滤pattern，多个回车分割-点击页面时，发送的请求',
    `status`        tinyint                                                        NOT NULL COMMENT '状态（-1 已删除 0 停用 1启用）',
    `comments`      varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '说明',
    `created_time`  datetime                                                       NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `modified_time` datetime                                                       NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 28
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '页面功能表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_page_function
-- ----------------------------
INSERT INTO `t_page_function` VALUES (1, '账号管理', 1, 0, '1', 0, 1, '/account/manage', NULL, 1, '账号管理页面', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (2, '角色列表', 1, 0, '1,2', 0, 1, '/app/system_role', NULL, 1, '角色列表页面', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (3, '查看角色名称列表', 1, 2, '1,2,3', 1, 2, NULL, '/api/v1/role/getRoleNameList', 1, '查看角色名称列表功能', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (4, '用户列表', 1, 1, '1,4', 0, 1, '/app/system_user', NULL, 1, '用户列表页面', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (5, '查询用户列表', 1, 4, '1,4,5', 1, 2, NULL, '/api/v1/user/getUserList', 1, '查询用户列表功能', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (6, '新增角色', 1, 4, '1,4,6', 1, 2, NULL, '/api/v1/user/addUserInfo', 1, '新增角色功能', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (7, '更新用户信息', 1, 4, '1,4,7', 1, 2, NULL, '/api/v1/user/updateUserInfo', 1, '更新用户信息功能', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (8, '删除用户信息', 1, 4, '1,4,8', 1, 2, NULL, '/api/v1/user/delUser', 1, '新增角色功能', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (9, '查询角色信息', 1, 2, '1,2,9', 1, 2, NULL, '/api/v1/role/getRoleList', 1, '查询角色信息功能', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (10, '版本管理', 1, 0, '10', 0, 1, '/version/manage', NULL, 1, '版本管理', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (11, '服务管理', 1, 10, '10,11', 0, 1, '/version/manage/service', NULL, 1, '服务管理', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (12, '查询服务列表', 1, 11, '10,11,12', 1, 2, NULL, '/api/service/manage/getServiceList', 1, '查询服务列表', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (13, '添加服务列表', 1, 11, '10,11,13', 1, 2, NULL, '/api/service/manage/addServiceInfo', 1, '添加服务列表', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (14, '获取所有服务类型', 1, 11, '10,11,14', 1, 2, NULL, '/api/service/manage/getServiceType', 1, '获取所有服务类型', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (15, '更新服务信息', 1, 11, '10,11,15', 1, 2, NULL, '/api/service/manage/updateServiceInfo', 1, '更新服务信息', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (16, '发布版本管理', 1, 16, '10,16', 0, 1, '/version/manage/release', NULL, 1, '发布版本管理', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (17, '获取发布版本列表', 1, 16, '10,16,17', 1, 2, NULL, '/api/release/manage/getReleaseVersionList', 1, '获取发布版本列表', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (18, '添加发布版本', 1, 16, '10,16,18', 1, 2, NULL, '/api/release/manage/addReleaseVersion', 1, '添加发布版本', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (19, '更新发布版本', 1, 16, '10,16,19', 1, 2, NULL, '/api/release/manage/updateReleaseVersion', 1, '更新发布版本', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (20, '删除发布版本', 1, 16, '10,16,20', 1, 2, NULL, '/api/release/manage/delReleaseVersion', 1, '删除发布版本', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (21, '获取版本信息', 1, 16, '10,16,21', 1, 2, NULL, '/api/release/manage/getReleaseInfo', 1, '获取版本信息', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (22, '发布版本详情', 1, 22, '16,22', 0, 1, '/api/release/manage/getServiceList', NULL, 1, '发布版本详情', '2025-07-11 18:24:40', '2025-07-11 18:24:40');
INSERT INTO `t_page_function` VALUES (23, '查询每个服务类型的所有版本', 1, 22, '16,22,23', 1, 2, NULL, '/api/version/service/getServiceList', 1, '查询每个服务类型的所有版本', '2025-07-11 18:32:32', '2025-07-11 18:32:32');
INSERT INTO `t_page_function` VALUES (24, '更新发布版本的服务类型版本', 1, 22, '16,22,24', 1, 2, NULL, '/api/version/service/updateServiceTypeVersion', 1, '更新发布版本的服务类型版本', '2025-07-11 18:32:32', '2025-07-11 18:32:32');
INSERT INTO `t_page_function` VALUES (25, '获取发布版本的各服务信息', 1, 22, '16,22,25', 1, 2, NULL, '/api/version/service/getVersionServiceInfo', 1, '获取发布版本的各服务信息', '2025-07-11 18:32:32', '2025-07-11 18:32:32');
INSERT INTO `t_page_function` VALUES (26, '获取所有页面功能', 1, 2, '1,2,27', 1, 2, NULL, '/api/v1/pageFunction/getPageFunctions', 1, '获取所有页面功能', '2025-07-11 18:38:48', '2025-07-11 18:38:48');
INSERT INTO `t_page_function` VALUES (27, '获取角色页面功能关系列表', 1, 2, '1,2,27', 1, 2, NULL, '/api/v1/rolePageFunction/getRolePageFunctions', 1, '获取角色页面功能关系列表', '2025-07-11 18:38:48', '2025-07-11 18:38:48');
INSERT INTO `t_page_function` VALUES (28, '银行管理', 1, 0, '28', 0, 1, '/bank/manage', NULL, 1, '银行管理', NOW(),NOW());
INSERT INTO `t_page_function` VALUES (29, '银行基本信息', 1, 0, '28,29', 1, 2,  '/bank/manage/info',NULL, 1, '银行基本信息页面', NOW(),NOW());
INSERT INTO `t_page_function` VALUES (30, '联系人信息', 1, 0, '28,30',1, 2,  '/bank/manage/contact',NULL, 1, '联系人信息页面', NOW(),NOW());
INSERT INTO `t_page_function` VALUES (31, '合同信息', 1, 0, '28,31', 1, 2,  '/bank/manage/contract',NULL, 1, '合同信息页面', NOW(),NOW());




DROP TABLE IF EXISTS `t_service_info`;
CREATE TABLE `t_service_info`
(
    `id`                  int                                                           NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `service_version`     varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '服务版本',
    `service_type`        varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '服务类型',
    `service_description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci         NOT NULL COMMENT '服务说明',
    `reference_version`   text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci         NULL COMMENT '引用版本',
    `created_by`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL COMMENT '创建人',
    `created_time`        datetime                                                      NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `uniq_service_version_type` (`service_version` ASC, `service_type` ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 12
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '服务信息表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_service_info
-- ----------------------------
INSERT INTO `t_service_info` VALUES (1, 'V1.9.7.4.0', 'xxm-manage', 'manage的74版本', 'V1.9.7.4.0,V1.9.7.3.0,V1.9.7.6.0,V1.9.7.2.0,V1.9.7.4.1', 'hzy', '2025-07-08 19:31:39');
INSERT INTO `t_service_info` VALUES (2, 'V1.9.7.4.0', 'xxm-report', '74版本的report', 'V1.9.7.4.0,V1.9.7.3.0,V1.9.7.6.0,V1.9.7.2.0,V1.9.7.4.1', 'hzy', '2025-07-09 10:41:03');
INSERT INTO `t_service_info` VALUES (5, 'V1.9.7.4.0', 'xxm-vobot', '74版本的vobot4', 'V1.9.7.4.0,V1.9.7.3.0,V1.9.7.6.0,V1.9.7.2.0,V1.9.7.4.1', 'hzy', '2025-07-09 10:51:54');
INSERT INTO `t_service_info` VALUES (6, 'V1.9.7.3.0', 'xxm-manage', 'manage73版本', NULL, 'hzy', '2025-07-11 09:37:51');
INSERT INTO `t_service_info` VALUES (7, 'V1.9.7.5.0.shenzhen', 'xxm-manage', 'manage的shenzhen75版本', NULL, 'hzy', '2025-07-11 09:47:59');
INSERT INTO `t_service_info` VALUES (8, 'V1.9.7.10.0', 'xxm-manage', 'manage的7.10版本', NULL, 'hzy', '2025-07-11 09:59:31');
INSERT INTO `t_service_info` VALUES (9, 'V1.9.7.4.0', 'mercury', '74版本的mercury', 'V1.9.7.6.0,V1.9.7.2.0,V1.9.7.4.1', 'hzy', '2025-07-11 14:30:53');
INSERT INTO `t_service_info` VALUES (10, 'V1.9.7.3.0', 'mercury', '74版本的mercury1', NULL, 'admin', '2025-07-14 09:36:09');
INSERT INTO `t_service_info` VALUES (11, 'V1.9.7.2.0', 'mercury', '74版本的mercury2', NULL, 'admin', '2025-07-14 13:45:42');


DROP TABLE IF EXISTS `t_version_info`;
CREATE TABLE `t_version_info`
(
    `id`              int                                                           NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `release_version` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '发布版本',
    `version_info`    text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci         NOT NULL COMMENT '版本信息',
    `status`          tinyint                                                       NOT NULL DEFAULT 0 COMMENT '0:开发服务打包，1：已发版',
    `created_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL COMMENT '创建人',
    `created_time`    datetime                                                      NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL COMMENT '更新人',
    `modified_time`   datetime                                                      NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    `comment`         text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci         NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `uniq_release_version` (`release_version` ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 20
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '版本管理表'
  ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_version_info
-- ----------------------------
INSERT INTO `t_version_info` VALUES (4, 'V1.9.7.4.0', '74版本', 1, 'hzy', '2025-07-09 17:32:12', 'hzy', '2025-07-11 13:52:29', NULL);
INSERT INTO `t_version_info` VALUES (5, 'V1.9.7.3.0', '73版本', 1, 'hzy', '2025-07-09 17:39:51', 'hzy', '2025-07-11 14:22:12', NULL);
INSERT INTO `t_version_info` VALUES (6, 'V1.9.7.2.0', '72版本3', 1, 'hzy', '2025-07-09 18:03:10', 'hzy', '2025-07-11 16:34:44', '备注');
INSERT INTO `t_version_info` VALUES (14, 'V1.9.7.1.0', '71版本3', 0, 'hzy', '2025-07-11 14:24:49', 'hzy', '2025-07-11 14:26:02', NULL);
INSERT INTO `t_version_info` VALUES (15, 'V1.9.7.0.0', '70版本', 0, 'hzy', '2025-07-11 15:15:58', 'hzy', '2025-07-11 15:15:58', NULL);
INSERT INTO `t_version_info` VALUES (16, 'V1.9.7.6.0', '76版本', 1, 'hzy', '2025-07-11 16:01:15', 'hzy', '2025-07-11 16:06:14', NULL);
INSERT INTO `t_version_info` VALUES (17, 'V1.9.7.5.0', '75版本', 1, 'hzy', '2025-07-13 22:37:12', 'hzy', '2025-07-13 22:37:12', NULL);
INSERT INTO `t_version_info` VALUES (18, 'V1.9.7.4.1', '74.1版本3', 1, 'admin', '2025-07-14 13:49:07', 'admin', '2025-07-15 10:36:08', '备注');
INSERT INTO `t_version_info` VALUES (19, 'v1.9.7.4.1.sz.release', '深圳中行版本\n特殊定制版本', 0, 'admin', '2025-07-15 09:52:42', 'admin', '2025-07-15 09:53:18', NULL);

DROP TABLE IF EXISTS `t_version_service`;
CREATE TABLE `t_version_service`
(
    `id`                 int                                                           NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `release_version_id` int                                                           NOT NULL COMMENT '发布版本ID',
    `service_version`    varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '服务版本',
    `service_type`       varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '服务类型',
    `created_by`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL COMMENT '创建人',
    `created_time`       datetime                                                      NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    INDEX `idx_release_version` (`release_version_id` ASC) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 45
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '版本服务表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_version_service
-- ----------------------------
INSERT INTO `t_version_service` VALUES (1, 4, 'V1.9.7.4.0', 'xxm-manage', 'hzy', '2025-07-09 17:32:13');
INSERT INTO `t_version_service` VALUES (2, 4, 'V1.9.7.4.0', 'xxm-report', 'hzy', '2025-07-09 17:32:13');
INSERT INTO `t_version_service` VALUES (3, 4, 'V1.9.7.4.0', 'xxm-vobot', 'hzy', '2025-07-09 17:32:13');
INSERT INTO `t_version_service` VALUES (4, 5, 'V1.9.7.4.0', 'xxm-manage', 'hzy', '2025-07-09 17:39:52');
INSERT INTO `t_version_service` VALUES (5, 5, 'V1.9.7.4.0', 'xxm-report', 'hzy', '2025-07-09 17:39:52');
INSERT INTO `t_version_service` VALUES (6, 5, 'V1.9.7.4.0', 'xxm-vobot', 'hzy', '2025-07-09 17:39:52');
INSERT INTO `t_version_service` VALUES (29, 16, 'V1.9.7.4.0', 'xxm-manage', 'hzy', '2025-07-11 16:06:14');
INSERT INTO `t_version_service` VALUES (30, 16, 'V1.9.7.4.0', 'xxm-report', 'hzy', '2025-07-11 16:06:14');
INSERT INTO `t_version_service` VALUES (31, 16, 'V1.9.7.4.0', 'xxm-vobot', 'hzy', '2025-07-11 16:06:14');
INSERT INTO `t_version_service` VALUES (32, 16, 'V1.9.7.4.0', 'mercury', 'hzy', '2025-07-11 16:06:14');
INSERT INTO `t_version_service` VALUES (37, 6, 'V1.9.7.4.0', 'xxm-manage', 'hzy', '2025-07-11 16:34:44');
INSERT INTO `t_version_service` VALUES (38, 6, 'V1.9.7.4.0', 'xxm-report', 'hzy', '2025-07-11 16:34:44');
INSERT INTO `t_version_service` VALUES (39, 6, 'V1.9.7.4.0', 'xxm-vobot', 'hzy', '2025-07-11 16:34:44');
INSERT INTO `t_version_service` VALUES (40, 6, 'V1.9.7.4.0', 'mercury', 'hzy', '2025-07-11 16:34:44');
INSERT INTO `t_version_service` VALUES (41, 18, 'V1.9.7.4.0', 'xxm-manage', 'hzy', '2025-07-15 10:36:08');
INSERT INTO `t_version_service` VALUES (42, 18, 'V1.9.7.4.0', 'xxm-report', 'hzy', '2025-07-15 10:36:08');
INSERT INTO `t_version_service` VALUES (43, 18, 'V1.9.7.4.0', 'xxm-vobot', 'hzy', '2025-07-15 10:36:08');
INSERT INTO `t_version_service` VALUES (44, 18, 'V1.9.7.4.0', 'mercury', 'hzy', '2025-07-15 10:36:08');


DROP TABLE IF EXISTS `t_bank_info`;
create table t_bank_info
(
    id                int PRIMARY KEY NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    bank_number       varchar(128)    NOT NULL COMMENT '银行编号',
    bank_name         varchar(128)    NOT NULL COMMENT '银行名称',
    area_director     varchar(64)     NOT NULL COMMENT '大区负责人',
    operation_manager varchar(64)     NOT NULL COMMENT '运营经理',
    comment           text            NOT NULL COMMENT '备注信息',
    operation_status  tinyint         NOT NULL COMMENT
        '0-接入中、1-POC中、2-运营中、3-暂时失败、4-已失败、5-已失败待回款、6-复活中',
    release_version   varchar(128)    NOT NULL COMMENT '当前系统的发布版本',
    use_status        tinyint         NOT NULL DEFAULT 1 COMMENT '0-已删除，1-正常使用',
    created_by        varchar(64)     NOT NULL COMMENT '创建人',
    created_time      datetime        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by         varchar(64)     NOT NULL COMMENT '更新人',
    modified_time     datetime        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    UNIQUE KEY uk_bank_number (bank_number)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '银行信息表';


DROP TABLE IF EXISTS `t_contact_info`;
create TABLE t_contact_info
(
    id           int PRIMARY KEY NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    bank_id      int             NOT NULL COMMENT '银行ID',
    contact      varchar(64)     NOT NULL COMMENT '联系人',
    phone        varchar(32)     NOT NULL COMMENT '联系电话',
    address      TEXT            NOT NULL COMMENT '地址',
    status       tinyint         NOT NULL Default 1 COMMENT '状态 0-停用,1-普通联系人,2-默认联系人',
    comment      TEXT                     Default NULL COMMENT '联系人说明',
    created_by   varchar(64)     NOT NULL COMMENT '创建人',
    created_time datetime        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'

) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '联系人管理表';


DROP TABLE IF EXISTS `t_contract_info`;
CREATE TABLE t_contract_info
(
    id                   int PRIMARY KEY NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    bank_id              int             NOT NULL COMMENT '银行ID',
    contract_number      VARCHAR(64)     NOT NULL COMMENT '合同编号',
    contract_name        VARCHAR(255)    NOT NULL COMMENT '合同名称',
    contract_party       VARCHAR(255)    NOT NULL COMMENT '合同签约方',
    contract_sign_date   date            NOT NULL COMMENT '合同签约时间',
    settlement_mode      VARCHAR(100)    NOT NULL COMMENT '合同约定结算模式',
    amount_mode          VARCHAR(100)    NOT NULL COMMENT '合同预定金额模式',
    actual_amount        DECIMAL(18, 2)  NOT NULL COMMENT '实际合同金额',
    sign_target          DECIMAL(18, 2)  NOT NULL COMMENT '签约目标',
    is_archived          TINYINT(1)      NOT NULL DEFAULT 0 COMMENT '合同纸质原件是否已归档（0-否，1-是）',
    settlement_frequency VARCHAR(50)     NOT NULL COMMENT '结算频率',
    business_terms       TEXT            NOT NULL COMMENT '详细商务条款',
    warranty_info        TEXT            NOT NULL COMMENT '质保金情况',
    service_start_date   date            NOT NULL COMMENT '项目服务开始时间',
    contract_start_date  date            NOT NULL COMMENT '合同开始时间',
    contract_end_date    date            NOT NULL COMMENT '合同结束时间',
    robot_count          INT             NOT NULL COMMENT '机器人数量',
    status               tinyint         NOT NULL Default 1 COMMENT '合同状态 0-停用，1-正常使用',
    created_by           varchar(64)     NOT NULL COMMENT '创建人',
    create_time          datetime                 DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time        datetime                 DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_contract_number (contract_number)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='合同信息表';


DROP TABLE IF EXISTS `t_file`;
create table t_file
(
    id          int PRIMARY KEY NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    bank_id     int             NOT NULL COMMENT '银行ID',
    fileName    varchar(128)    NOT NULL COMMENT '文件名称',
    filePath    varchar(256)    NOT NULL COMMENT '文件存储路径',
    file_type   VARCHAR(64)     NOT NULL COMMENT '文件类型',
    status      tinyint         NOT NULL Default 1 COMMENT '状态 0-未使用，1-使用',
    create_by   varchar(64)     NOT NULL COMMENT '创建人',
    create_time datetime        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE = InnoDB
  DEFAULT CHARSET utf8mb4 COMMENT ='文件管理表';