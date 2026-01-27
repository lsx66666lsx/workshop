package com.mjoys.workshop.common.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
@Slf4j
public class AttachmentDeleteEventListener {

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleAttachmentDeleteEvent(AttachmentDeleteEvent event) {
        List<String> filePathList = event.getFilePathList();
        log.info("开始删除旧附件文件");
        try {
            CompletableFuture.runAsync(() -> {
                for (String filePath : filePathList) {
                    cn.hutool.core.io.FileUtil.del(filePath);
                    log.info("旧文件删除成功: {}", filePath);
                }
            });
        } catch (Exception e) {
            log.error("旧文件删除失败");
        }
    }
}
