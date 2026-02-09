package com.mjoys.workshop.core;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableFeignClients(basePackages = {"com.mjoys.workshop.core.feign"})
@SpringBootApplication(scanBasePackages = {"com.mjoys.workshop"})
@EnableAspectJAutoProxy(exposeProxy=true) // 启动AOP
@EnableAsync // 启用异步支持
@MapperScan("com.mjoys.workshop.core.mapper")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
