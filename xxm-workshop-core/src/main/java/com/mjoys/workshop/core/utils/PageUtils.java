package com.mjoys.workshop.core.utils;

import com.baomidou.mybatisplus.core.metadata.OrderItem;

import java.util.Arrays;


public class PageUtils {
    public static OrderItem getOrderItem(String[] orderByParts){
        if(isFirstPartAField(orderByParts)){
            String column = orderByParts[0];
            boolean isAsc = false;
            if(orderByParts.length>1){
                isAsc = "asc".equalsIgnoreCase(orderByParts[1]);
            }

            return new OrderItem(column, isAsc);
        }else{
            return new OrderItem("created_time", false);
        }

    }
    private static boolean isFirstPartAField(String[] parts) {
        //判断数组是否为空，或者长度为0
        if (parts == null || parts.length == 0) return false;
        //判断第一个字段是否为字段名
        String first = parts[0].trim().toLowerCase();
        return !Arrays.asList("asc", "desc").contains(first);
    }
}
