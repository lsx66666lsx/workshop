package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.core.util.HarborClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@RestController
@RequestMapping("/Harbor")
public class HarborController {

    @Resource
    private HarborClient harborClient;
    @GetMapping("/getTags")
    public List<Object> getTags(@RequestParam("projectName") String projectName,
                                @RequestParam("repoName")    String repoName,
                                @RequestParam("page_size")   Integer page_size,
                                @RequestParam("page")        Integer page) {
        List<Object> list = new ArrayList<>();
        for (int i = page; i<10; i++){
            List<Map<String, Object>> artifacts = harborClient.getArtifacts(projectName, repoName,page_size,i);
            if (artifacts == null){
                break;
            }
            list.addAll(getTagName(artifacts));
        }
        return list;
    }
    public List<Object> getTagName(List<Map<String, Object>> artifacts){
        List<Object> list = artifacts.stream().map(artifact -> {
                    List tags = (ArrayList) artifact.get("tags");
                    if(tags==null) return null;
                    Map<String, Object> tag = (Map<String, Object>) tags.get(0);
                    return tag.get("name");
                }).filter(Objects::nonNull)
                .collect(Collectors.toList());
        return list;
    }
}
