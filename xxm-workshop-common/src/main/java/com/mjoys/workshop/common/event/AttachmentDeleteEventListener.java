package com.mjoys.workshop.common.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
@Slf4j
public class AttachmentDeleteEventListener {

    @Async
    @EventListener
    public void handleAttachmentDeleteEvent(AttachmentDeleteEvent event) {
        String filePath = event.getFilePath();
        log.info("开始删除旧附件文件: {}", filePath);
        try {
            CompletableFuture.runAsync(() -> {
                cn.hutool.core.io.FileUtil.del(filePath);
                log.info("旧文件删除成功: {}", filePath);
            });
        } catch (Exception e) {
            log.error("旧文件删除失败: {}", filePath, e);
        }
    }
}
