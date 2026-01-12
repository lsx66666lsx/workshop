package com.mjoys.workshop.core.aspect;

import com.mjoys.workshop.core.annotation.DataSource;
import com.mjoys.workshop.core.config.mysql.DynamicDataSource;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Aspect
@Component
@Slf4j
@Order(-100) // 保证该切面在事务切面之前执行
public class DynamicDataSourceAspect {

    // 匹配所有带有@DataSource注解的类或方法
    @Pointcut("@within(com.mjoys.workshop.core.annotation.DataSource) || @annotation(com.mjoys.workshop.core.annotation.DataSource)")
    public void dataSourcePointCut() {}

    // 额外匹配RobotManageService的所有方法，确保即使注解不生效也能切换数据源
    @Pointcut("execution(* com.mjoys.workshop.core.service.biz.RobotManageService.*(..))")
    public void robotManageServicePointCut() {}

    @Around("dataSourcePointCut() || robotManageServicePointCut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        String newDataSource = null;
        
        // 1. 检查是否是RobotManageService的方法
        boolean isRobotManageService = point.getTarget().getClass().getName().contains("RobotManageService");
        
        if (isRobotManageService) {
            // RobotManageService固定使用第二个数据源
            newDataSource = com.mjoys.workshop.common.constants.BusinessConstants.DataSorce.DATASOURCE_NAME_SECOND;
        } else {
            // 2. 获取目标类和方法上的@DataSource注解
            DataSource classAnnotation = point.getTarget().getClass().getAnnotation(DataSource.class);
            MethodSignature signature = (MethodSignature) point.getSignature();
            DataSource methodAnnotation = signature.getMethod().getAnnotation(DataSource.class);
            
            // 3. 方法注解优先级高于类注解
            DataSource targetAnnotation = methodAnnotation != null ? methodAnnotation : classAnnotation;
            
            if (targetAnnotation != null) {
                // 4. 获取数据源名称
                newDataSource = targetAnnotation.value();
            }
        }
        
        // 5. 验证数据源名称是否为空
        if (StringUtils.isEmpty(newDataSource)) {
            // 数据源名称为空，使用默认数据源
            return point.proceed();
        }
        
        // 6. 记录旧的数据源
        String oldDataSource = DynamicDataSource.getDataSource();
        
        try {
            // 7. 设置新的数据源
            DynamicDataSource.setDataSource(newDataSource);
            log.info("切换数据源到: {}", newDataSource);
            // 8. 执行目标方法
            return point.proceed();
        } catch (Exception e) {
            log.error("业务方法执行异常", e);
            throw e; // 重新抛出异常
        } finally {
            // 9. 【关键】无论如何，最终都要清理数据源
            DynamicDataSource.clearDataSource();
            log.debug("清理数据源上下文");
        }
    }
}