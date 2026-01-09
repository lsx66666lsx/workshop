package com.mjoys.workshop.core.aspect;

import com.mjoys.workshop.core.annotation.DataSource;
import com.mjoys.workshop.core.config.mysql.DynamicDataSource;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import org.aspectj.lang.reflect.MethodSignature;

import java.lang.reflect.Method;

@Aspect
@Component
@Slf4j
public class DynamicDataSourceAspect {
    @Around("within(com.mjoys.workshop.core.service.biz.RobotManageService) && @within(dataSource)")
    public Object around(ProceedingJoinPoint point, DataSource dataSource) throws Throwable {
        try {
            String dataSourceName = dataSource.value();
            DynamicDataSource.setDataSource(dataSourceName);
            log.info("切换数据源到: " + dataSourceName);
            return point.proceed();
        } finally {
            DynamicDataSource.clearDataSource();
        }
    }
}