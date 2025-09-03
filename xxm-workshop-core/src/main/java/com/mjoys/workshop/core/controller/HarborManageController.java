package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.util.HarborImageUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/harbor")
public class HarborManageController {
    @Resource
    private HarborImageUtils harborImageUtils;

    @GetMapping("/getHarborImageTags")
    public MessageBeanT getHarborImageTags(@RequestParam("projectName") String projectName,
                                           @RequestParam("repositoryName") String repositoryName) {
        try {
            List<String> imageTags = harborImageUtils.getImageTags(projectName, repositoryName);
            return MessageBeanT.success(imageTags);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
