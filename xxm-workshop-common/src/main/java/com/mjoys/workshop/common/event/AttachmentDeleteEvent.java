package com.mjoys.workshop.common.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.List;

@Getter
public class AttachmentDeleteEvent extends ApplicationEvent {
    private final List<String> filePathList;

    public AttachmentDeleteEvent(List<String> filePathList) {
        super(filePathList);
        this.filePathList = filePathList;
    }
}
