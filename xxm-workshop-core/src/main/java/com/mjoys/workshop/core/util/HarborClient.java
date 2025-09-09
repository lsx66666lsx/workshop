package com.mjoys.workshop.core.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@Component
public class HarborClient {
    private  RestTemplate restTemplate;
    @Autowired
    private  ObjectMapper objectMapper;
    @Value("${Harbor.url}")
    private String baseUrl;
    @Value("${Harbor.username}")
    private String username;
    @Value("${Harbor.password}")
    private String password;
    private  String authHeader;

    @PostConstruct
    public void init() {
        restTemplate = new RestTemplate();
        objectMapper=new ObjectMapper();
        // 构建Basic认证头
        String credentials = username + ":" + password;
        this.authHeader = "Basic " + Base64.getEncoder().encodeToString(credentials.getBytes());
    }

    // 创建HTTP请求头
    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", authHeader);
        return headers;
    }

    // 获取镜像 artifacts 信息
    public List<Map<String, Object>> getArtifacts(String projectName, String repoName,Integer page_size,Integer page) {
        String url = String.format("%s/api/v2.0/projects/%s/repositories/%s/artifacts?with_tag=true&with_scan_overview=true&with_label=false&page_size=%s&page=%s",
                baseUrl, projectName, repoName,page_size, page);

        HttpEntity<String> entity = new HttpEntity<>(createHeaders());
        ResponseEntity<String> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, String.class);

        try {
            return objectMapper.readValue(response.getBody(), 
                    new TypeReference<List<Map<String, Object>>>() {});
        } catch (Exception e) {
            throw new RuntimeException("解析响应失败", e);
        }
    }
    //获取所有的服务类型
    public List<Map<String, String>> getServiceType(String projectName,Integer page_size,Integer page) {
        String url = String.format("%s/api/v2.0/projects/%s/repositories?with_tag=true&with_scan_overview=true&with_label=false&page_size=%s&page=%s",
                baseUrl, projectName,page_size, page);
        HttpEntity<String> entity = new HttpEntity<>(createHeaders());
        ResponseEntity<String> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, String.class);
        try {
            return objectMapper.readValue(response.getBody(),
                    new TypeReference<List<Map<String, String>>>(){});
        } catch (Exception e) {
            throw new RuntimeException("解析响应失败", e);
        }
    }
}
