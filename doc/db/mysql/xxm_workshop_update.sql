use xxm_workshop;

ALTER TABLE `t_contract_info`
    ADD COLUMN `update_by` varchar(64) NOT NULL DEFAULT '' COMMENT '更新人' AFTER `created_by`;
ALTER TABLE `t_service_info`
    ADD COLUMN `is_dbchanged` tinyint NOT NULL DEFAULT 0 COMMENT '数据库是否变动：1-是，0-否' AFTER `reference_version`;


CREATE TABLE IF NOT EXISTS xxm_workshop.t_path_variable
(
    id                    INT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    release_version_id    INT          NOT NULL COMMENT '发布版本ID',
    field                 VARCHAR(64)  NOT NULL COMMENT '变量字段',
    value                 text         NOT NULL COMMENT '匹配值',
    create_time           DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time           DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_release_version_id (release_version_id)
)ENGINE=InnoDB  DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='环境变量表';


INSERT INTO `t_page_function`(name,app_id,parent_id,id_path,is_leaf,type,url,api_pattern,status,comments,created_time,modified_time)
VALUES ( '保存环境变量', 1, 22, '10,16,22,51', 1, 2, NULL, '/api/variable/manage/updateVariable', 1, '保存环境变量',NOW(), NOW()),
       ( '获取某发布版本的环境变量', 1, 22, '10,16,22,52', 1, 2, NULL, '/api/variable/manage/getVariableList', 1, '获取某发布版本的环境变量',NOW(), NOW()),
       ( '获取已发版的版本信息', 1, 16, '10,16,53', 1, 2, NULL, '/api/release/manage/getReleaseVersionInfo', 1, '获取已发版的版本信息',NOW(), NOW()),
       ( '动态从harbor仓库获取tags名称', 1, 11, '10,11,54', 1, 2, NULL, '/api/Harbor/getTags', 1, '动态从harbor仓库获取tags名称',NOW(), NOW());

INSERT INTO t_role_page_function(role_id,page_function_id,app_id,created_time,modified_time)
VALUES(1,51,1,NOW(),NOW()),
      (1,52,1,NOW(),NOW()),
      (1,53,1,NOW(),NOW()),
      (1,54,1,NOW(),NOW());