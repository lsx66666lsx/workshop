package com.mjoys.workshop.common.enums;

import com.mjoys.workshop.common.constants.BusinessConstants;
import lombok.Getter;


public class WorkOrderEnum {
    @Getter
    public enum OrderType {
        DEPLOY(1, "首次部署"),
        UPGRADE(2, "版本升级"),
        RECOVERY(3, "场景制作"),
        ;
        private final int code;
        private final String desc;

        OrderType(int code, String desc) {
            this.code = code;
            this.desc = desc;
        }
        public static OrderType getByCode(Integer code) {
            if(code == null){
                return null;
            }
            for (OrderType orderType : OrderType.values()) {
                if (orderType.code == code) {
                    return orderType;
                }
            }
            return null;
        }
    }

    @Getter
    public enum AttachmentType{
        COMMON_ATTACHMENT(1, "/commonAttachment", "普通附件"),
        SANDBOX_PACKAGE(2, "/sandboxPackage", "沙箱环境部署安装包"),
        TEST_PACKAGE(3, "/testPackage", "测试环境部署安装包"),
        PRODUCTION_PACKAGE(4, "/productionPackage", "生产环境部署安装包"),
        ACCOUNT_LIST(5, "/accountList", "账号清单"),
        CONTRACT_LIST(6, "/contractList", "合同附件"),
        ;
        private final int code;
        private final String path;
        private final String desc;

        AttachmentType(int code, String path, String desc) {
            this.code = code;
            this.path = path;
            this.desc = desc;
        }
        public static AttachmentType getByCode(Integer code) {
            if(code == null){
                return null;
            }
            for (AttachmentType attachmentType : AttachmentType.values()) {
                if (attachmentType.code == code) {
                    return attachmentType;
                }
            }
            return null;
        }

    }
    @Getter
    public enum OrderStatus {
        CANCELLED(0, "已取消"),
        COMPLETED(1, "已完成"),
        PENDING_APPROVAL(2, "待审批"),
        APPROVAL_REJECTED(3, "审批未通过"),
        PENDING_SANDBOX_DEPLOY(4, "待沙箱环境部署"),
        PENDING_SANDBOX_VERIFY(5, "待沙箱环境验收"),
        SANDBOX_VERIFY_REJECTED(6, "沙箱环境验收未通过"),
        PENDING_TEST_DEPLOY(7, "待测试环境部署"),
        PENDING_TEST_VERIFY(8, "待测试环境验收"),
        TEST_VERIFY_REJECTED(9, "测试环境验收未通过"),
        PENDING_PROD_DEPLOY(10, "待生产环境部署"),
        PENDING_PROD_VERIFY(11, "待生产环境验收"),
        PROD_VERIFY_REJECTED(12, "生产环境验收未通过");

        private final int status;
        private final String desc;
        // 构造器、getter省略
        OrderStatus(int status, String desc) {
            this.status = status;
            this.desc = desc;
        }
        public static OrderStatus getByCode(Integer status) {
            if(status == null){
                return null;
            }
            for (OrderStatus orderStatus : OrderStatus.values()) {
                if (orderStatus.status == status) {
                    return orderStatus;
                }
            }
            return null;
        }
    }

    @Getter
    public enum WorkOrderOperateInfo {

        /**
         * 重新提交审批
         */
        RE_SUBMIT_APPROVE(BusinessConstants.WorkOrder.ORDER_PENDING_APPROVAL, "，备注："),

        /**
         * 审批拒绝
         */
        APPROVE_REJECT(BusinessConstants.WorkOrder.ORDER_APPROVAL_REJECTED, "审批拒绝了工单，审批意见："),

        /**
         * 审批通过
         */
        APPROVE_PASS(BusinessConstants.WorkOrder.ORDER_PENDING_SANDBOX_DEPLOY, "审批通过了工单，审批意见："),

        /**
         * 完成沙箱环境部署
         */
        SANDBOX_DEPLOY_FINISH(3, "完成沙箱环境部署"),

        /**
         * 完成测试环境部署
         */
        TEST_DEPLOY_FINISH(4, "完成测试环境部署"),

        /**
         * 完成生产环境部署
         */
        PROD_DEPLOY_FINISH(5, "完成生产环境部署"),

        /**
         * 沙箱环境验收通过
         */
        SANDBOX_ACCEPT_PASS(6, "沙箱环境验收通过"),

        /**
         * 沙箱环境验收拒绝
         */
        SANDBOX_ACCEPT_REJECT(7, "沙箱环境验收拒绝"),

        /**
         * 测试环境验收通过
         */
        TEST_ACCEPT_PASS(8, "测试环境验收通过"),

        /**
         * 测试环境验收拒绝
         */
        TEST_ACCEPT_REJECT(9, "测试环境验收拒绝"),

        /**
         * 生产环境验收通过
         */
        PROD_ACCEPT_PASS(10, "生产环境验收通过"),

        /**
         * 生产环境验收拒绝
         */
        PROD_ACCEPT_REJECT(11, "生产环境验收拒绝");

        private final Integer code;
        private final String desc;

        WorkOrderOperateInfo(Integer code, String desc) {
            this.code = code;
            this.desc = desc;
        }

        /**
         * 根据操作码获取枚举
         * @param code 操作码
         * @return 枚举
         */
        public static WorkOrderOperateInfo getByCode(Integer code) {
            for (WorkOrderOperateInfo e : values()) {
                if (e.code.equals(code)) {
                    return e;
                }
            }
            return null;
        }
    }

}
