package com.mjoys.workshop.common.constants;

public class Constants {
    //存储用户信息前缀
    public static String redis_user_info_pre = "workshop:user:info:";
    //存储用户token前缀
    public static String redis_user_token_pre = "workshop:user:token:";
    //用户和token存储的时间
    public static Integer redis_user_token_time = 1440;

    public static Long hundredMB = 200 * 1024 * 1024L;   // 100MB
}
