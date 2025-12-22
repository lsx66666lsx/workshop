package com.mjoys.workshop.core.util;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.entity.WorkOrder;
import com.mjoys.workshop.core.mapper.WorkOrderMapper;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RAtomicLong;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 任务流水号生成器
 * 采用Redis优先、数据库降级的双重保障策略
 */
@Slf4j
@Component
public class WorkOrderNumberGenenator {

    private RedissonClient redissonClient;

    private WorkOrderMapper workOrderMapper;

    // 常量定义保持不变
    private static final String REDIS_KEY_PREFIX = "work:order:number:";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
    private static final int SERIAL_LENGTH = 4;
    private static final int REDIS_EXPIRE_HOURS = 24;

    public WorkOrderNumberGenenator(RedissonClient redissonClient ,WorkOrderMapper workOrderMapper) {
        this.redissonClient = redissonClient;
        this.workOrderMapper = workOrderMapper;
    }


    /**
     * 生成任务流水号 - 主入口方法保持不变
     */
    public String  generateOrderWithNumber() {
        String currentDate = LocalDate.now().format(DATE_FORMATTER);
        String redisKey = REDIS_KEY_PREFIX + currentDate;

        return generateWithRedis(redisKey);
    }

    /**
     * 使用Redis生成流水号
     */
    private String generateWithRedis(String redisKey) {
        LocalDateTime now = LocalDateTime.now();
        String currentDate = now.format(DATE_FORMATTER);
        RAtomicLong atomicLong = redissonClient.getAtomicLong(redisKey);
        if (atomicLong.get() == 0) {
            String orderNumber = generateWithDatabaseFallback();
            atomicLong.set(Long.parseLong(orderNumber.substring(orderNumber.length() - SERIAL_LENGTH)));
            atomicLong.expire(REDIS_EXPIRE_HOURS - now.getHour() + 1, TimeUnit.HOURS);
            return orderNumber;
        }
        long serialNumber = atomicLong.incrementAndGet();
        String formattedSerial = String.format("%0" + SERIAL_LENGTH + "d", serialNumber);
        return BusinessConstants.WorkOrder.WORK_ORDER_NUMBER_PRE + currentDate + formattedSerial;
    }

    /**
     * 数据库降级方案
     */
    private String generateWithDatabaseFallback() {
        String currentDate = LocalDate.now().format(DATE_FORMATTER);
        String datePrefix = BusinessConstants.WorkOrder.WORK_ORDER_NUMBER_PRE + currentDate;
        try {
            String maxOrderNumber = getMaxOrderNumberToday();
            int nextSerial = 1;

            if (maxOrderNumber != null && maxOrderNumber.startsWith(datePrefix)) {
                String currentSerialStr = maxOrderNumber.substring(datePrefix.length());
                nextSerial = Integer.parseInt(currentSerialStr) + 1;
            }

            String newSerial = String.format("%0" + SERIAL_LENGTH + "d", nextSerial);
            String newOrderNumber = datePrefix + newSerial;

            return newOrderNumber;
        } catch (Exception e) {
            throw new RuntimeException("无法生成唯一工单编号");
        }
    }

    /**
     * 查询当日最大流水号（保持不变）
     */
    public String getMaxOrderNumberToday() {
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = LocalDate.now().atTime(LocalTime.MAX);

        QueryWrapper<WorkOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("MAX(order_number) as max_order_number")
                .gt("create_time",  startOfDay)
                .lt("create_time", endOfDay);


        Map<String, Object> result = workOrderMapper.selectMaps(queryWrapper).get(0);

        return result != null && result.get("max_order_number") != null ? result.get("max_order_number").toString() : null;
    }
}