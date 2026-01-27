package com.mjoys.workshop.core.util;

import java.util.*;

public class WorkOrderStatusRules {
    /**
     * 状态流转映射：key-当前状态，value-可流转的目标状态集合
     */
    public static final Map<Integer, Set<Integer>> STATUS_TRANSITION_RULES = new HashMap<>();

    /**
     * 部署安装包流转映射：key-目标状态，value-目标状态环境
     */
    public static final Map<Integer, String> STATUS_VARIFY_ENV_RULES = new HashMap<>();
    static {
        // 审批未通过只能到待审批
        STATUS_TRANSITION_RULES.put(3, createSet(2));

        // 待审批可以到待沙箱环境部署或审批未通过
        STATUS_TRANSITION_RULES.put(2, createSet(4, 3));

        // 待沙箱环境部署可以到待沙箱环境验收
        STATUS_TRANSITION_RULES.put(4, createSet(5));

        // 待沙箱环境验收可以到沙箱环境验收未通过或待测试环境部署或待生产环境部署
        STATUS_TRANSITION_RULES.put(5, createSet(6, 7, 10));

        // 沙箱环境验收未通过只能到待沙箱环境验收
        STATUS_TRANSITION_RULES.put(6, createSet(5));

        // 待测试环境部署可以到待测试环境验收
        STATUS_TRANSITION_RULES.put(7, createSet(8));

        // 待测试环境验收可以到测试环境验收未通过或待生产环境部署
        STATUS_TRANSITION_RULES.put(8, createSet(9, 10));

        // 测试环境验收未通过只能到待测试环境验收
        STATUS_TRANSITION_RULES.put(9, createSet(8));

        // 待生产环境部署可以到待生产环境验收
        STATUS_TRANSITION_RULES.put(10, createSet(11));

        // 待生产环境验收可以到生产环境验收未通过或已完成
        STATUS_TRANSITION_RULES.put(11, createSet(12, 1));

        // 生产环境验收未通过只能到待生产环境验收
        STATUS_TRANSITION_RULES.put(12, createSet(11));

//        // 已完成状态只能到已完成
//        STATUS_TRANSITION_RULES.put(1, createSet(1));
//
//        // 已取消状态只能到已取消
//        STATUS_TRANSITION_RULES.put(-1, createSet(-1));

        //沙箱
        STATUS_VARIFY_ENV_RULES.put(5,"沙箱");
        //测试
        STATUS_VARIFY_ENV_RULES.put(8,"测试");
        //生产
        STATUS_VARIFY_ENV_RULES.put(11,"生产");
    }

    /**
     * 创建Set集合
     * @param values 值数组
     * @return Set集合
     */
    private static Set<Integer> createSet(Integer... values) {
        Set<Integer> set = new HashSet<>();
        for (Integer value : values) {
            set.add(value);
        }
        return set;
    }

    /**
     * 校验状态流转是否合法
     * @param currentStatus 当前状态
     * @param targetStatus 目标状态
     * @return 是否合法
     */
    public static boolean isValidTransition(Integer currentStatus, Integer targetStatus) {
        Set<Integer> allowedStatuses = STATUS_TRANSITION_RULES.get(currentStatus);
        return allowedStatuses != null && allowedStatuses.contains(targetStatus);
    }
}
