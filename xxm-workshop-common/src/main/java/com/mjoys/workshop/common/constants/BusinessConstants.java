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
    public static class login {
        public static String check_login_limit_attempt_redis_pre = "check_login_limit_attempt-";
        public static String check_login_limit_time_redis_pre = "check_login_limit_time-";
    }
}
