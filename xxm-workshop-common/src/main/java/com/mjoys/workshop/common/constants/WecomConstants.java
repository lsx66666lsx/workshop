package com.mjoys.workshop.common.constants;

/**
 * 企业微信常量类
 */
public class WecomConstants {
    // 企业微信授权相关URL
    public static final String WECOM_OAUTH2_AUTHORIZE_URL = "https://open.weixin.qq.com/connect/oauth2/authorize";
    public static final String WECOM_GET_ACCESS_TOKEN_URL = "https://qyapi.weixin.qq.com/cgi-bin/gettoken";
    public static final String WECOM_GET_USER_INFO_URL = "https://qyapi.weixin.qq.com/cgi-bin/user/getuserinfo";
    public static final String WECOM_GET_USER_DETAIL_URL = "https://qyapi.weixin.qq.com/cgi-bin/user/get";
    // 企业微信发送消息URL
    public static final String WECOM_SEND_MESSAGE_URL = "https://qyapi.weixin.qq.com/cgi-bin/message/send";
    
    // 企业微信授权类型
    public static final String WECOM_OAUTH2_SCOPE_SNSAPI_BASE = "snsapi_base";
    public static final String WECOM_OAUTH2_SCOPE_SNSAPI_USERINFO = "snsapi_userinfo";
    
    // Redis 键前缀
    public static final String REDIS_WECOM_ACCESS_TOKEN_PRE = "wecom:access_token:";
    public static final String REDIS_WECOM_USER_INFO_PRE = "wecom:user_info:";
    
    // 企业微信配置前缀
    public static final String WECOM_CONFIG_PREFIX = "wecom";


    // 装配间url
    public static final String WORKSHOP_URL = "http://workshop.mjoys.com";
    //登录地址
    public static final String LOGIN_URL = "http://workshop.mjoys.com/api/v1/auth/wecom/login";
    //默认回调地址
    public static final String DEFAULT_REDIRECT_URI = "http://workshop.mjoys.com/api/v1/auth/wecom/callback";
    //跳转工单详情
    public static final String JUMP_ORDER_DETAIL = "https://workshop.mjoys.com/manage/order/list";
}