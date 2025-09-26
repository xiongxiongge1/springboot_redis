package com.xxg.demo;

import com.xxg.demo.service.RedisStringService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.TimeUnit;

@SpringBootTest
public class RedisStringServiceTest {

    @Autowired
    private RedisStringService redisStringService;

    @Test
    public void testStringOperations() throws InterruptedException {
        // 1. 测试设置键值对
        String testKey = "test:string:user";
        redisStringService.set(testKey, "{\"name\": \"jack\", \"age\": 18}");
        Object value = redisStringService.get(testKey);
        System.out.println("1. 设置键值对：" + value); // 输出：张三

        // 2. 测试设置过期时间
        String expireKey = "test:string:code";
        redisStringService.setWithExpire(expireKey, "123456", 30, TimeUnit.SECONDS);
        Object code = redisStringService.get(expireKey);
        System.out.println("2. 带过期时间的值：" + code); // 输出：123456

        // 3. 测试自增操作
        String countKey = "test:string:count";
        redisStringService.set(countKey, 0); // 初始化为0
        Long increment1 = redisStringService.increment(countKey);
        System.out.println("3. 自增1后：" + increment1); // 输出：1

        Long increment2 = redisStringService.incrementBy(countKey, 5);
        System.out.println("   自增5后：" + increment2); // 输出：6

        // 4. 测试自减操作
        Long decrement1 = redisStringService.decrement(countKey);
        System.out.println("4. 自减1后：" + decrement1); // 输出：5

        Long decrement2 = redisStringService.decrementBy(countKey, 3);
        System.out.println("   自减3后：" + decrement2); // 输出：2

        // 5. 验证过期时间（可选，需要等待10秒）
        // Thread.sleep(10000);
        // Object expiredValue = redisStringService.get(expireKey);
        // System.out.println("5. 过期后的值：" + expiredValue); // 输出：null
    }
}