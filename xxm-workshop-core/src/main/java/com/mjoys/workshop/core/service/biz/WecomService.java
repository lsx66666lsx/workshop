package com.mjoys.workshop.core.service.biz;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.mjoys.workshop.common.constants.WecomConstants;
import com.mjoys.workshop.core.config.wechat.WecomConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * 企业微信服务类
 */
@Slf4j
@Service
public class WecomService {
    
    @Resource
    private WecomConfig wecomConfig;
    
    @Resource
    private RedissonClient redissonClient;
    
    /**
     * 获取企业微信 access_token
     * @return access_token
     */
    public String getAccessToken() {
        // 先从 Redis 中获取
        String accessTokenKey = WecomConstants.REDIS_WECOM_ACCESS_TOKEN_PRE + wecomConfig.getCorpid();
        String accessToken = (String) redissonClient.getBucket(accessTokenKey).get();
        if (StringUtils.isNotBlank(accessToken)) {
            return accessToken;
        }
        
        // 从企业微信接口获取
        String url = WecomConstants.WECOM_GET_ACCESS_TOKEN_URL + "?corpid=" + wecomConfig.getCorpid() + "&corpsecret=" + wecomConfig.getSecret();
        HttpResponse response = HttpRequest.get(url).execute();
        if (response.isOk()) {
            JSONObject result = JSONUtil.parseObj(response.body());
            if (result.getInt("errcode") == 0) {
                accessToken = result.getStr("access_token");
                int expiresIn = result.getInt("expires_in");
                // 存储到 Redis，过期时间设置为 2 小时（企业微信返回的是 7200 秒）
                redissonClient.getBucket(accessTokenKey).set(accessToken, expiresIn - 300, TimeUnit.SECONDS);
                return accessToken;
            } else {
                log.error("获取企业微信 access_token 失败: {}", result);
            }
        }
        return null;
    }
    
    /**
     * 构造企业微信授权链接
     * @param state 状态参数
     * @return 授权链接
     */
    public String buildAuthUrl(String state) {
        String redirectUri = StringUtils.isNotBlank(wecomConfig.getRedirectUri()) ? 
            wecomConfig.getRedirectUri() : "http://workshop.mjoys.com/api/v1/auth/wecom/callback";
        
        try {
            return WecomConstants.WECOM_OAUTH2_AUTHORIZE_URL + "?appid=" + wecomConfig.getCorpid() + 
                "&redirect_uri=" + java.net.URLEncoder.encode(redirectUri, "UTF-8") + 
                "&response_type=code" + 
                "&scope=" + (StringUtils.isNotBlank(wecomConfig.getScope()) ? wecomConfig.getScope() : WecomConstants.WECOM_OAUTH2_SCOPE_SNSAPI_USERINFO) + 
                "&agentid=" + wecomConfig.getAgentId() + 
                "&state=" + state + 
                "#wechat_redirect";
        } catch (Exception e) {
            log.error("构造企业微信授权链接失败: {}", e);
            return null;
        }
    }
    
    /**
     * 通过 code 获取用户信息
     * @param code 授权码
     * @return 用户信息
     */
    public JSONObject getUserInfoByCode(String code) {
        String accessToken = getAccessToken();
        if (StringUtils.isBlank(accessToken)) {
            return null;
        }
        
        String url = WecomConstants.WECOM_GET_USER_INFO_URL + "?access_token=" + accessToken + "&code=" + code;
        HttpResponse response = HttpRequest.get(url).execute();
        if (response.isOk()) {
            JSONObject result = JSONUtil.parseObj(response.body());
            if (result.getInt("errcode") == 0) {
                return result;
            } else {
                log.error("获取企业微信用户信息失败: {}", result);
            }
        }
        return null;
    }
    
    /**
     * 获取用户详细信息
     * @param userId 用户ID
     * @return 用户详细信息
     */
    public JSONObject getUserDetail(String userId) {
        String accessToken = getAccessToken();
        if (StringUtils.isBlank(accessToken)) {
            return null;
        }
        
        String url = WecomConstants.WECOM_GET_USER_DETAIL_URL + "?access_token=" + accessToken + "&userid=" + userId;
        HttpResponse response = HttpRequest.get(url).execute();
        if (response.isOk()) {
            JSONObject result = JSONUtil.parseObj(response.body());
            if (result.getInt("errcode") == 0) {
                return result;
            } else {
                log.error("获取企业微信用户详细信息失败: {}", result);
            }
        }
        return null;
    }
}