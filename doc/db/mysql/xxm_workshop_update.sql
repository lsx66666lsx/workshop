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