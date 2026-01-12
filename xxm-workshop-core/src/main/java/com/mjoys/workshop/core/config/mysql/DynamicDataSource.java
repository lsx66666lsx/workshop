package com.mjoys.workshop.core.config.mysql;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.annotation.DataSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

import java.lang.reflect.Method;


@Primary
@Slf4j
public class DynamicDataSource extends AbstractRoutingDataSource {
    //ThreadLocal 用于提供线程局部变量，在多线程环境可以保证各个线程里的变量独立于其它线程里的变量。
    //也就是说 ThreadLocal 可以为每个线程创建一个【单独的变量副本】，相当于线程的 private static 类型变量。
    public static ThreadLocal<String> CONTEXT_HOLDER = new ThreadLocal<>();

    @Override
    protected Object determineCurrentLookupKey() {
        String dataSource = getDataSource();
        log.debug("当前数据源: {}", dataSource);
        // 如果数据源为null，返回默认数据源名称
        return dataSource != null ? dataSource : BusinessConstants.DataSorce.DATASOURCE_NAME_FIRST;
    }

    public static void setDataSource(String dataSource) {
        log.debug("设置数据源为: {}", dataSource);
        CONTEXT_HOLDER.set(dataSource);
    }

    public static String getDataSource() {
        return CONTEXT_HOLDER.get();
    }

    public static void clearDataSource() {
        log.debug("清理数据源");
        CONTEXT_HOLDER.remove();
    }
}

