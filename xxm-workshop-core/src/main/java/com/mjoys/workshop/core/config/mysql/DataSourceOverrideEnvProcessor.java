/*
package com.mjoys.workshop.core.config.mysql;

import com.alibaba.druid.filter.config.ConfigTools;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

//用于在应用启动时解密数据源密码并覆盖配置中的原始密码
@Component
public class DataSourceOverrideEnvProcessor implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        Map<String, Object> map = new HashMap<>();
        String originPwd = environment.getProperty("spring.datasource.password");
        String decryptKey = environment.getProperty("spring.datasource.decryptKey");

        try {
            String decryptPassword = ConfigTools.decrypt(decryptKey, originPwd);
            map.put("spring.datasource.password", decryptPassword);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        // 添加到最前，优先级高于 application.yml
        environment.getPropertySources().addFirst(new MapPropertySource("customDatasourceProps", map));
    }

}
*/
