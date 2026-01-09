package com.mjoys.workshop.core.aspect;

import com.mjoys.workshop.core.annotation.DataSource;
import com.mjoys.workshop.core.config.mysql.DynamicDataSource;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.aspectj.lang.reflect.MethodSignature;

import java.lang.reflect.Method;

@Aspect
@Component
@Slf4j
@Order(0) // 保证该切面在事务切面之前执行
public class DynamicDataSourceAspect {

    @Around("within(com.mjoys.workshop.core.service.biz.RobotManageService) && @within(dataSource)")
    public Object around(ProceedingJoinPoint point, DataSource dataSource) throws Throwable {
        // 1. 在方法执行前，先记录旧的数据源（如果需要回滚）
        String oldDataSource = DynamicDataSource.getDataSource();
        String newDataSource = dataSource.value();

        try {
            // 2. 设置新的数据源
            DynamicDataSource.setDataSource(newDataSource);
            log.info("切换数据源到: {}", newDataSource);
            // 3. 执行目标方法
            return point.proceed();
        } catch (Exception e) {
            log.error("业务方法执行异常", e);
            throw e; // 重新抛出异常
        } finally {
            // 4. 【关键】无论如何，最终都要清理或恢复数据源
            // 方案A：直接清除（推荐，最安全）
            DynamicDataSource.clearDataSource();
            log.debug("清理数据源上下文");
        }
    }
}