package com.mjoys.workshop.common.constants;

public class BusinessConstants {
    public static class UserStatus {

        /**
         * 已删除
         */
        public static final Integer DELETED = -1;

        /**
         * 停用
         */
        public static final Integer DISABLED = 0;

        /**
         * 正常/启用
         */
        public static final Integer ENABLED = 1;
    }
    public static class UserRoleStatus {
        /**
         * 停用
         */
        public static final Integer DISABLED = 0;

        /**
         * 正常/启用
         */
        public static final Integer ENABLED = 1;
    }
    public static class RoleStatus {
        /**
         * 已删除
         */
        public static final Integer DELETED = -1;

        /**
         * 停用
         */
        public static final Integer DISABLED = 0;

        /**
         * 正常/启用
         */
        public static final Integer ENABLED = 1;
    }
    public static class ReleaseInfo {
        /**
         * 0:开发服务打包
         */
        public static final Integer DEVELOPING = 0;
        /**
         * 1：已发版
         */
        public static final Integer RELEASED = 1;
    }
    public static class BankInfo {
        /**
         * 停用
         */
        public static final Integer DISABLED = 0;

        /**
         * 正常/启用
         */
        public static final Integer ENABLED = 1;
    }
    public static class File {
        /**
         * 停用
         */
        public static final Integer DISABLED = 0;

        /**
         * 正常/启用
         */
        public static final Integer ENABLED = 1;
    }
    public static class ContactInfo {
        /**
         * 停用
         */
        public static final Integer DISABLED = 0;
        /**
         * 正常/启用(普通联系人)
         */
        public static final Integer ENABLED = 1;
        /**
         * 默认联系人
         */
        public static final Integer DEFAULT = 2;
    }
    public static class ContractInfo {
        /**
         * 合同状态停用
         */
        public static final Integer DISABLED = 0;
        /**
         * 合同状态正常/启用
         */
        public static final Integer ENABLED = 1;
    }
    public static class login {
        public static String check_login_limit_attempt_redis_pre = "check_login_limit_attempt_";
        public static String check_login_limit_time_redis_pre = "check_login_limit_time_";
    }
}
