CREATE TABLE IF NOT EXISTS xxm_workshop.t_user
(
    id            int AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    user          varchar(128) NOT NULL COMMENT '登录账号',
    password      varchar(128) NOT NULL COMMENT '密码',
    name          varchar(128) DEFAULT NULL COMMENT '用户名称',
    phone         varchar(128) DEFAULT NULL COMMENT '电话号码',
    status        tinyint      NOT NULL COMMENT '状态 -1 已删除 0 停用 1  正常',
    created_time  DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    UNIQUE KEY uniq_user (user)
    ) ENGINE = InnoDB
    DEFAULT CHARSET = utf8mb4 COMMENT ='用户表';


INSERT INTO xxm_workshop.t_user (user, password, name, phone, status, created_time, modified_time)
VALUES ('admin', 'abcad7ce9377e7c631f202b1ea67f7a80559b323daa5351ab91c041636e5dad6', NULL, NULL, 1, NOW(), NOW());
VALUES ('hzy', 'abcad7ce9377e7c631f202b1ea67f7a80559b323daa5351ab91c041636e5dad6', NULL, NULL, 1, NOW(), NOW());

CREATE TABLE IF NOT EXISTS xxm_workshop.t_user_role
(
    id            int AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    user_id       int NOT NULL COMMENT '用户ID',
    role_id       int NOT NULL COMMENT '角色ID',
    status        tinyint  DEFAULT 1 COMMENT '0 停用 1启用',
    created_time  datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time datetime DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    KEY t_user_role_userid_index (user_id)
    ) ENGINE = InnoDB
    DEFAULT CHARSET = utf8mb4 COMMENT ='用户角色关系表';


CREATE TABLE IF NOT EXISTS xxm_workshop.t_role
(
    id            int AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    role_name     varchar(64) NOT NULL COMMENT '名称',
    code          varchar(64) NOT NULL COMMENT '编码',
    status        tinyint     NOT NULL COMMENT '状态（-1 已删除 0 停用 1启用）',
    created_time  datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time datetime DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    UNIQUE KEY uniq_role (role_name)
    ) ENGINE = InnoDB
    DEFAULT CHARSET = utf8mb4 COMMENT ='角色表';

INSERT INTO xxm_workshop.t_role (role_name, code, status, created_time, modified_time)
VALUES ('系统管理员', 'default_role_type', 1, NOW(), NOW()),
       ('运维工程师', 'default_role_type', 1, NOW(), NOW()),
       ('开发工程师', 'default_role_type', 1, NOW(), NOW()),
       ('测试工程师', 'default_role_type', 1, NOW(), NOW()),
       ('产品经理', 'default_role_type', 1, NOW(), NOW()),
       ('运营经理', 'default_role_type', 1, NOW(), NOW()),
       ('AI优化师', 'default_role_type', 1, NOW(), NOW());

DROP TABLE IF EXISTS xxm_workshop.t_role_page_function;
DROP TABLE IF EXISTS xxm_workshop.t_page_function;
CREATE TABLE IF NOT EXISTS xxm_workshop.t_role_page_function
(
    id               int AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    role_id          int NOT NULL COMMENT '角色ID',
    page_function_id int NOT NULL COMMENT '页面功能ID',
    app_id           int      DEFAULT 1 COMMENT '应用id',
    created_time     datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time    datetime DEFAULT CURRENT_TIMESTAMP COMMENT  ENGINE = InnoDB'修改时间'
    )
    DEFAULT CHARSET = utf8mb4 COMMENT ='角色页面功能关系表';

CREATE TABLE IF NOT EXISTS xxm_workshop.t_page_function
(
    id            int AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    name          varchar(64) NOT NULL COMMENT '名称',
    app_id        int           DEFAULT 1 COMMENT '应用id',
    parent_id     int         NOT NULL COMMENT '父级ID',
    id_path       varchar(1000) DEFAULT NULL COMMENT 'ID路径（父节点-子节点id）',
    is_leaf       tinyint     NOT NULL COMMENT '是否叶子节点(0否 1 是)',
    type          tinyint     NOT NULL COMMENT '类型(1页面 2 功能)',
    url           varchar(1000) DEFAULT NULL COMMENT '地址位置(页面：访问路径，功能：存放的位置)',
    api_pattern   text COMMENT '接口过滤pattern，多个回车分割-点击页面时，发送的请求',
    status        tinyint     NOT NULL COMMENT '状态（-1 已删除 0 停用 1启用）',
    comments      varchar(1000) DEFAULT NULL COMMENT '说明',
    created_time  datetime      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    modified_time datetime      DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间'
    ) ENGINE = InnoDB
    DEFAULT CHARSET = utf8mb4 COMMENT ='页面功能表';

INSERT INTO xxm_workshop.t_page_function
(name, app_id, parent_id, id_path, is_leaf, type, url, api_pattern, status, comments)
VALUES
    ('账号管理', 1, 0, '1', 0, 1, '/account/manage', NULL, 1, '账号管理页面'),
    ('角色列表', 1, 0, '1,2', 0, 1, '/app/system_role', NULL, 1, '角色列表页面'),
    ('查看角色名称列表', 1, 2, '1,2,3', 1, 2, NULL, '/api/v1/role/getRoleNameList', 1, '查看角色名称列表功能'),
    ('用户列表', 1, 1, '1,4', 0, 1, '/app/system_user', NULL, 1, '用户列表页面'),
    ('查询用户列表', 1, 4, '1,4,5', 1, 2, NULL,'/api/v1/user/getUserList',  1, '查询用户列表功能'),
    ('新增角色', 1, 4, '1,4,6', 1, 2, NULL, '/api/v1/user/addUserInfo', 1, '新增角色功能'),
    ('更新用户信息', 1, 4, '1,4,7', 1, 2, NULL, '/api/v1/user/updateUserInfo', 1, '更新用户信息功能'),
    ('删除用户信息', 1, 4, '1,4,8', 1, 2, NULL, '/api/v1/user/delUser', 1, '新增角色功能'),
    ('查询角色信息', 1, 2, '1,2,13', 1, 2, NULL, '/api/v1/role/getRoleList', 1, '查询角色信息功能'),
    ('版本管理',1,0,16,0,1,'/version/manage',NULL,1,'版本管理'),
    ('服务管理',1,16,'16,17',0,1,'/version/manage/service',NULL,1,'服务管理'),
    ('查询服务列表',1,17,'16,17,18',1,2,NULL,'/api/service/manage/getServiceList',1,'查询服务列表'),
    ('添加服务列表',1,17,'16,17,19',1,2,NULL,'/api/service/manage/addServiceInfo',1,'添加服务列表'),
    ('获取所有服务类型',1,17,'16,17,20',1,2,NULL,'/api/service/manage/getServiceType',1,'获取所有服务类型'),
    ('更新服务信息',1,17,'16,17,21',1,2,NULL,'/api/service/manage/updateServiceInfo',1,'更新服务信息'),
    ('发布版本管理',1,16,'16,22',0,1,'/version/manage/release',NULL,1,'发布版本管理'),
    ('获取发布版本列表',1,22,'16,22,23',1,2,NULL,'/api/release/manage/getReleaseVersionList',1,"获取发布版本列表"),
    ('添加发布版本',1,22,'16,22,24',1,2,NULL,'/api/release/manage/addReleaseVersion',1,'添加发布版本'),
    ('更新发布版本',1,22,'16,22,25',1,2,NULL,'/api/release/manage/updateReleaseVersion',1,'更新发布版本'),
    ('删除发布版本',1,22,'16,22,26',1,2,NULL,'/api/release/manage/delReleaseVersion',1,'删除发布版本'),
    ('获取版本信息',1,22,'16,22,27',1,2,NULL,'/api/release/manage/getReleaseInfo',1,'获取版本信息'),
    ('发布版本详情',1,22,'16,28',0,1,'/api/release/manage/getServiceList',NULL,1,'发布版本详情'),
    ('查询每个服务类型的所有版本',1,22,'16,28,29',1,2,NULL,'/api/version/service/getServiceList',1,'查询每个服务类型的所有版本'),
    ('更新发布版本的服务类型版本',1,22,'16,28,30',1,2,NULL,'/api/version/service/updateServiceTypeVersion',1,'更新发布版本的服务类型版本'),
    ('获取发布版本的各服务信息',1,22,'16,28,31',1,2,NULL,'/api/version/service/getVersionServiceInfo',1,'获取发布版本的各服务信息'),
    ('获取所有页面功能',1,2,'1,2,14',1,2,NULL,'/api/v1/pageFunction/getPageFunctions',1,'获取所有页面功能'),
    ('获取角色页面功能关系列表',1,2,'1,2,15',1,2,NULL,'/api/v1/rolePageFunction/getRolePageFunctions',1,'获取角色页面功能关系列表')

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
    (1, 27, 1)



CREATE TABLE `t_service_info`
(
    `id`                  int                                                           NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `service_version`     varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '服务版本',
    `service_type`        varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '服务类型',
    `service_description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '服务说明',
    `reference_version`   text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '引用版本',
    `created_by`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL COMMENT '创建人',
    `created_time`        datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `uniq_service_version_type`(`service_version`, `service_type`) USING BTREE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT= '服务信息表';

DROP TABLE IF EXISTS `t_version_info`;
CREATE TABLE `t_version_info`
(
    `id`              int                                                           NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `release_version` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '发布版本',
    `version_info`    text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '版本信息',
    `status`          tinyint                                                       NOT NULL DEFAULT 0 COMMENT '0:开发服务打包，1：已发版',
    `created_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL COMMENT '创建人',
    `created_time`    datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci  NOT NULL COMMENT '更新人',
    `modified_time`   datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
    `comment`         text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `uniq_release_version`(`release_version` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '版本管理表' ROW_FORMAT = Dynamic;

INSERT INTO `t_version_info` VALUES (4, 'V1.9.7.4.0', '74版本', 1, 'hzy', '2025-07-09 17:32:12', 'hzy', '2025-07-11 13:52:29', NULL);
INSERT INTO `t_version_info` VALUES (5, 'V1.9.7.3.0', '73版本', 1, 'hzy', '2025-07-09 17:39:51', 'hzy', '2025-07-11 14:22:12', NULL);
INSERT INTO `t_version_info` VALUES (6, 'V1.9.7.2.0', '72版本3', 1, 'hzy', '2025-07-09 18:03:10', 'hzy', '2025-07-11 16:34:44', '备注');
INSERT INTO `t_version_info` VALUES (14, 'V1.9.7.1.0', '71版本3', 0, 'hzy', '2025-07-11 14:24:49', 'hzy', '2025-07-11 14:26:02', NULL);
INSERT INTO `t_version_info` VALUES (15, 'V1.9.7.0.0', '70版本', 0, 'hzy', '2025-07-11 15:15:58', 'hzy', '2025-07-11 15:15:58', NULL);
INSERT INTO `t_version_info` VALUES (16, 'V1.9.7.6.0', '76版本', 1, 'hzy', '2025-07-11 16:01:15', 'hzy', '2025-07-11 16:06:14', NULL);

CREATE TABLE IF NOT EXISTS xxm_workshop.t_version_service
(
    id                 INT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    release_version_id INT          NOT NULL COMMENT '发布版本ID',
    service_version    VARCHAR(128) DEFAULT NULL COMMENT '服务版本',
    service_type       VARCHAR(128) NOT NULL COMMENT '服务类型',
    created_by         VARCHAR(64)  NOT NULL COMMENT '创建人',
    created_time       DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

    INDEX idx_release_version (release_version_id)
    ) ENGINE = InnoDB
    DEFAULT CHARSET = utf8mb4 COMMENT ='版本服务表';