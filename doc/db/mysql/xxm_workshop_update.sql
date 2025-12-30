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

INSERT INTO `t_page_function`(name,app_id,parent_id,id_path,is_leaf,type,url,api_pattern,status,comments,created_time,modified_time)
VALUES( '工单管理', 1, 28, '28,55', 0, 1, '/workOrderManage', NULL, 1, '工单管理',NOW(), NOW()),
      ( '创建工单', 1, 55, '28,55,56', 1, 2, NULL, '/api/workOrderManage/addWorkOrder', 1, '创建工单',NOW(), NOW()),
      ( '编辑工单', 1, 55, '28,55,57', 1, 2, NULL, '/api/workOrderManage/updateWorkOrder', 1, '编辑工单',NOW(), NOW()),
      ( '分页查询工单信息', 1, 55, '28,55,58', 1, 2, NULL, '/api/workOrderManage/getWorkOrderList', 1, '分页查询工单信息',NOW(), NOW()),
      ( '查询工单详情信息', 1, 55, '28,55,59', 1, 2, NULL, '/api/workOrderManage/getWorkOrderDetail', 1, '查询工单详情信息',NOW(), NOW()),
      ( '查询工单其他信息（语音资源、线路资源、设备资源）', 1, 55, '28,55,60', 1, 2, NULL, '/api/workOrderManage/getWorkOrderOtherInfo', 1, '查询工单其他信息（语音资源、线路资源、设备资源）',NOW(), NOW()),
      ( '上传附件（普通附件、沙箱环境部署安装包、生产环境部署安装包、清单文件）', 1, 55, '28,55,61', 1, 2, NULL, '/api/workOrderManage/uploadAttachment', 1, '上传附件（普通附件、沙箱环境部署安装包、生产环境部署安装包、清单文件）',NOW(), NOW()),
      ( '填写工单备注', 1, 55, '28,55,62', 1, 2, NULL, '/api/workOrderManage/addRemark', 1, '填写工单备注',NOW(), NOW()),
      ( '分页查询工单动态', 1, 55, '28,55,63', 1, 2, NULL, '/api/workOrderManage/getWorkOrderDynamic', 1, '分页查询工单动态',NOW(), NOW()),
      ( '下载附件', 1, 55, '28,55,64', 1, 2, NULL, '/api/workOrderManage/downloadAttachment', 1, '下载附件',NOW(), NOW()),
      ( '沙箱环境/生产环境验收', 1, 55, '28,55,65', 1, 2, NULL, '/api/workOrderManage/accept', 1, '沙箱环境/生产环境验收',NOW(), NOW()),
      ( '审批/提交审批/沙箱环境部署完成/生产环境部署完成', 1, 55, '28,55,66', 1, 2, NULL, '/api/workOrderManage/updateStatus', 1, '审批/提交审批/沙箱环境部署完成/生产环境部署完成',NOW(), NOW()),
      ( '取消工单', 1, 55, '28,55,67', 1, 2, NULL, '/api/workOrderManage/cancel', 1, '取消工单',NOW(), NOW());

INSERT INTO t_role_page_function(role_id,page_function_id,app_id,created_time,modified_time)
VALUES(1,55,1,NOW(),NOW()),
      (1,56,1,NOW(),NOW()),
      (1,57,1,NOW(),NOW()),
      (1,58,1,NOW(),NOW()),
      (1,59,1,NOW(),NOW()),
      (1,60,1,NOW(),NOW()),
      (1,61,1,NOW(),NOW()),
      (1,62,1,NOW(),NOW()),
      (1,63,1,NOW(),NOW()),
      (1,64,1,NOW(),NOW()),
      (1,65,1,NOW(),NOW()),
      (1,66,1,NOW(),NOW()),
      (1,67,1,NOW(),NOW());


INSERT INTO `t_page_function`(name,app_id,parent_id,id_path,is_leaf,type,url,api_pattern,status,comments,created_time,modified_time)
VALUES ( '获取银行id和名称列表', 1, 28, '28,68', 1, 2, NULL, '/api/bank/manage/getBankIdAndNameList', 1, '获取银行id和名称列表',NOW(), NOW());

INSERT INTO t_role_page_function(role_id,page_function_id,app_id,created_time,modified_time)
VALUES(1,68,1,NOW(),NOW());

INSERT INTO `t_page_function`(name,app_id,parent_id,id_path,is_leaf,type,url,api_pattern,status,comments,created_time,modified_time)
VALUES ( '获取用户id和名称列表', 1, 1, '1,69', 1, 2, NULL, '/api/v1/user/getUserIdAndName', 1, '获取用户id和名称列表',NOW(), NOW());

INSERT INTO t_role_page_function(role_id,page_function_id,app_id,created_time,modified_time)
VALUES(1,69,1,NOW(),NOW());

INSERT INTO `t_page_function`(name,app_id,parent_id,id_path,is_leaf,type,url,api_pattern,status,comments,created_time,modified_time)
VALUES ('删除服务信息', 1, 11, '10,11,70', 1, 2, NULL, '/api/service/manage/deleteServiceInfo', 1, '删除服务信息',NOW(), NOW());
INSERT INTO t_role_page_function(role_id,page_function_id,app_id,created_time,modified_time)
VALUES(1,70,1,NOW(),NOW());

INSERT INTO `t_page_function`(name,app_id,parent_id,id_path,is_leaf,type,url,api_pattern,status,comments,created_time,modified_time)
VALUES ('查询验收单', 1, 55, '28,55,71', 1, 2, NULL, '/api/workOrderManage/getAcceptItems', 1, '查询验收单',NOW(), NOW());
INSERT INTO t_role_page_function(role_id,page_function_id,app_id,created_time,modified_time)
VALUES(1,71,1,NOW(),NOW());