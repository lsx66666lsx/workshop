use xxm_workshop;

ALTER TABLE `t_contract_info`
    ADD COLUMN `update_by` varchar(64) NOT NULL DEFAULT '' COMMENT '更新人' AFTER `created_by`;