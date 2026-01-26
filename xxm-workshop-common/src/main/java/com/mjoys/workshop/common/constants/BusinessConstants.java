package com.mjoys.workshop.common.constants;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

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
    public static class WorkOrder {
        //工单创建后默认负责人（车财德）
        public static final Integer FIRST_DEPLOY_ORDER_DEFAULT_USER_ID = 8;
        //测试环境验收负责人（杜盼峰）
        public static final Integer TEST_ORDER_DEFAULT_USER_ID = 13;
        public static final String WORK_ORDER_NUMBER_PRE = "TASK";
        //工单状态:0-已取消，1-已完成，2-待审批，3-审批未通过，4-待沙箱环境部署，5-待沙箱环境验收，6-沙箱环境验收未通过，7-待测试环境部署，8-待测试环境验收，9-测试环境验收未通过，10-待生产环境部署，11-待生产环境验收，12-生产环境验收未通过
        public static final Integer ORDER_CANCELLED = 0;//已取消
        public static final Integer ORDER_COMPLETED = 1;//已完成
        public static final Integer ORDER_PENDING_APPROVAL = 2;//待审批
        public static final Integer ORDER_APPROVAL_REJECTED = 3;//审批未通过
        public static final Integer ORDER_PENDING_SANDBOX_DEPLOY = 4;//待沙箱环境部署
        public static final Integer ORDER_PENDING_SANDBOX_VERIFY = 5;//待沙箱环境验收
        public static final Integer ORDER_SANDBOX_VERIFY_REJECTED = 6;//沙箱环境验收未通过
        public static final Integer ORDER_PENDING_TEST_DEPLOY = 7;//待测试环境部署
        public static final Integer ORDER_PENDING_TEST_VERIFY = 8;//待测试环境验收
        public static final Integer ORDER_TEST_VERIFY_REJECTED = 9;//测试环境验收未通过
        public static final Integer ORDER_PENDING_PROD_DEPLOY = 10;//待生产环境部署
        public static final Integer ORDER_PENDING_PROD_VERIFY = 11; //待生产环境验收
        public static final Integer ORDER_PROD_VERIFY_REJECTED = 12;//生产环境验收未通过
    }
    public static class WorkOrderAttachment{

        //附件类型：1-普通附件，2-沙箱环境部署安装包，3-测试环境部署安装包、4-生产环境部署安装包，5-清单文件
        public static final Integer ATTACHMENT_TYPE_NORMAL = 1;
        public static final Integer ATTACHMENT_TYPE_SANDBOX_DEPLOY = 2;
        public static final Integer ATTACHMENT_TYPE_TEST_DEPLOY = 3;
        public static final Integer ATTACHMENT_TYPE_PRODUCT_DEPLOY = 4;
        public static final Integer ATTACHMENT_TYPE_LIST = 5;
        //附件状态：0-未使用，1-使用中
        public static final Integer ATTACHMENT_STATUS_NOT_USE = 0;
        public static final Integer ATTACHMENT_STATUS_USE = 1;
    }
    public static class Accept{
        //验收类型：1-沙箱环境，2-测试环境，3-生产环境
        public static final Integer ACCEPT_TYPE_SANDBOX = 1;
        public static final Integer ACCEPT_TYPE_TEST = 2;
        public static final Integer ACCEPT_TYPE_PRODUCT = 3;
        //验收项结果：1-通过，0-不通过，-1-不涉及
        public static final Integer ACCEPT_RESULT_PASS = 1;
        public static final Integer ACCEPT_RESULT_NOT_PASS = 0;
        public static final Integer ACCEPT_RESULT_NOT_INVOLVED = -1;
    }
    public static class WorkOrderManagerStatus {
        // 定义需要返回 bankManager 的状态集合
        public static final Set<Integer> BANK_MANAGER_STATUSES = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(
                WorkOrder.ORDER_CANCELLED,
                WorkOrder.ORDER_PENDING_SANDBOX_VERIFY,
                WorkOrder.ORDER_PENDING_PROD_VERIFY,
                WorkOrder.ORDER_COMPLETED
        )));

        // 定义需要返回 engineer 的状态集合
        public static final Set<Integer> ENGINEER_STATUSES = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(
                WorkOrder.ORDER_PENDING_SANDBOX_DEPLOY,
                WorkOrder.ORDER_PENDING_TEST_DEPLOY,
                WorkOrder.ORDER_PENDING_PROD_DEPLOY

        )));
    }
    public static class DataSorce {
        public static final String DATASOURCE_NAME_FIRST = "workshop";
        public static final String DATASOURCE_NAME_SECOND = "voice_robot";
    }
    public final class SecurityConstants {
        public static final String FROM = "from";
        public static final String FROM_IN = "in";
    }
}
