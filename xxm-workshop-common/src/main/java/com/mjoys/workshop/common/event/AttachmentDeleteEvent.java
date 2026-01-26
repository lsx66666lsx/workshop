package com.mjoys.workshop.common.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class AttachmentDeleteEvent extends ApplicationEvent {
    private final String filePath;

    public AttachmentDeleteEvent(String filePath) {
        super(filePath);
        this.filePath = filePath;
    }
}
