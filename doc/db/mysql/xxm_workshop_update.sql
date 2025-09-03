use xxm_workshop;

ALTER TABLE `t_contract_info`
    ADD COLUMN `update_by` varchar(64) NOT NULL DEFAULT '' COMMENT '更新人' AFTER `created_by`;
ALTER TABLE `t_service_info`
    ADD COLUMN `is_dbchanged` tinyint NOT NULL DEFAULT 0 COMMENT '数据库是否变动：1-是，0-否' AFTER `reference_version`;