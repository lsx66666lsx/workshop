package com.mjoys.workshop.core.service.async;

import com.mjoys.workshop.core.service.biz.WecomService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * 异步企业微信服务类
 */
@Slf4j
@Service
public class AsyncWecomService {
    
    @Autowired
    private WecomService wecomService;
    
    /**
     * 异步发送企业微信文本消息
     * @param toUser 接收人用户ID列表，多个用|分隔
     * @param content 消息内容
     */
    @Async
    public void sendTextMessageAsync(String ordertype, String bankName, String toUser, String content, Integer orderId) {
        try {
            boolean sendSuccess = wecomService.sendTextMessage(ordertype,bankName, toUser, content, orderId);
            if (sendSuccess) {
                log.info("异步发送企业微信消息成功");
            } else {
                log.error("异步发送企业微信消息失败");
            }
        } catch (Exception e) {
            log.error("异步发送企业微信消息异常: {}", e.getMessage(), e);
        }
    }

    @Async
    public void sendTextMessageAsync(String toUser, String content) {
        try {
            boolean sendSuccess = wecomService.sendTextMessage(toUser, content);
            if (sendSuccess) {
                log.info("异步发送企业微信消息成功");
            } else {
                log.error("异步发送企业微信消息失败");
            }
        } catch (Exception e) {
            log.error("异步发送企业微信消息异常: {}", e.getMessage(), e);
        }
    }
}