package com.mjoys.workshop.core.util;

import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * Harbor镜像工具类，用于获取Harbor仓库中的镜像信息（兼容JDK8）
 */
@Slf4j
@Component
public class HarborImageUtils {
    @Value("${Harbor.url}")
    private String harborUrl;
    @Value("${Harbor.username}")
    private String username;
    @Value("${Harbor.password}")
    private String password;

    private String authHeaderValue;

    @PostConstruct
    private void init() {
        this.authHeaderValue = createAuthHeader();
    }
    /**
     * 创建认证头信息
     */
    private String createAuthHeader() {
        String auth = username + ":" + password;
        String encodedAuth = Base64.getEncoder()
                .encodeToString(auth.getBytes(StandardCharsets.UTF_8));
        return "Basic " + encodedAuth;
    }

    /**
     * 发送GET请求并返回响应内容
     */
    private String sendGetRequest(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        // 设置请求方法和头信息
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Authorization", authHeaderValue);
        connection.setRequestProperty("Accept", "application/json");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(10000);

        // 获取响应代码
        int responseCode = connection.getResponseCode();
        if (responseCode != 200) {
            // 读取错误信息
            BufferedReader errorReader = new BufferedReader(
                    new InputStreamReader(connection.getErrorStream()));
            StringBuilder errorSb = new StringBuilder();
            String line;
            while ((line = errorReader.readLine()) != null) {
                errorSb.append(line);
            }
            errorReader.close();

            throw new RuntimeException("请求失败，状态码: " + responseCode +
                    ", 响应内容: " + errorSb.toString());
        }

        // 读取响应内容
        BufferedReader in = new BufferedReader(
                new InputStreamReader(connection.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();
        connection.disconnect();

        return response.toString();
    }

    /**
     * 获取指定项目下的所有镜像仓库名称
     *
     * @param projectName 项目名称
     * @return 镜像仓库名称列表
     * @throws Exception 可能抛出的异常
     */
    public List<String> getImageRepositoryNames(String projectName) throws Exception {
        List<String> repoNames = new ArrayList<>();

        // 构建请求URL
        String url = harborUrl + "/api/v2.0/projects/" +
                URLEncoder.encode(projectName, StandardCharsets.UTF_8.name()) + "/repositories";

        // 发送请求并获取响应
        String responseBody = sendGetRequest(url);

        // 解析JSON响应
        JsonArray jsonArray = JsonParser.parseString(responseBody).getAsJsonArray();

        // 提取镜像仓库名称
        for (JsonElement element : jsonArray) {
            JsonObject repoObj = element.getAsJsonObject();
            String repoName = repoObj.get("name").getAsString();
            repoNames.add(repoName);
        }

        return repoNames;
    }

    /**
     * 获取指定镜像仓库的所有标签
     *
     * @param projectName     项目名称
     * @param repositoryName  镜像仓库名称
     * @return 镜像标签列表
     * @throws Exception 可能抛出的异常
     */
    public List<String> getImageTags(String projectName, String repositoryName) throws Exception {
        List<String> tags = new ArrayList<>();

        // 构建请求URL
        String encodedProjectName = URLEncoder.encode(projectName, StandardCharsets.UTF_8.name());
        String encodedRepoName = URLEncoder.encode(repositoryName, StandardCharsets.UTF_8.name());
        String url = harborUrl + "/api/v2.0/projects/" + encodedProjectName +
                "/repositories/" + encodedRepoName + "/tags";

        // 发送请求并获取响应
        String responseBody = sendGetRequest(url);

        // 解析JSON响应
        JsonArray jsonArray = JsonParser.parseString(responseBody).getAsJsonArray();

        // 提取镜像标签
        for (JsonElement element : jsonArray) {
            JsonObject tagObj = element.getAsJsonObject();
            String tagName = tagObj.get("name").getAsString();
            tags.add(tagName);
        }

        return tags;
    }
}
