package com.mjoys.workshop.common.enums;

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
        PRODUCTION_PACKAGE(3, "/productionPackage", "生产环境部署安装包"),
        ACCOUNT_LIST(4, "/accountList", "账号清单"),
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

}
