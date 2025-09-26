package com.xxg.demo;

import com.xxg.demo.service.RedisCommonService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.TimeUnit;

@SpringBootTest
public class RedisCommonServiceTest {

    @Autowired
    private RedisCommonService redisCommonService;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Test
    public void testCommonOperations() throws InterruptedException {
        // 准备测试数据
        String testKey1 = "test:common:key1";
        String testKey2 = "test:common:key2";
        String testKey3 = "test:common:key3";

        // 初始化键值对
        redisTemplate.opsForValue().set(testKey1, "value1");
        redisTemplate.opsForValue().set(testKey2, "value2");
        redisTemplate.opsForValue().set(testKey3, "value3");

        // 1. 判断键是否存在
        boolean exists1 = redisCommonService.hasKey(testKey1);
        System.out.println("1. 键" + testKey1 + "是否存在：" + exists1); // 输出：true

        boolean exists4 = redisCommonService.hasKey("nonexistent:key");
        System.out.println("   不存在的键是否存在：" + exists4); // 输出：false

        // 2. 设置键过期时间
        boolean expireSuccess = redisCommonService.expire(testKey1, 60, TimeUnit.SECONDS);
        System.out.println("2. 设置" + testKey1 + "过期时间成功：" + expireSuccess); // 输出：true

        // 3. 获取键的剩余过期时间
        Long expireSeconds = redisCommonService.getExpire(testKey1);
        System.out.println("3. " + testKey1 + "剩余过期时间（秒）：" + expireSeconds); // 输出：约60

        Long expireMinutes = redisCommonService.getExpire(testKey1, TimeUnit.MINUTES);
        System.out.println("   " + testKey1 + "剩余过期时间（分钟）：" + expireMinutes); // 输出：1

        // 4. 移除键的过期时间（永久有效）
        boolean persistSuccess = redisCommonService.persist(testKey1);
        System.out.println("4. 移除" + testKey1 + "过期时间成功：" + persistSuccess); // 输出：true

        Long afterPersistExpire = redisCommonService.getExpire(testKey1);
        System.out.println("   移除后过期时间：" + afterPersistExpire); // 输出：-1（永久有效）

        // 5. 重命名键
        String oldKey = testKey3;
        String newKey = "test:common:renamedKey";
        redisCommonService.rename(oldKey, newKey);
        boolean newKeyExists = redisCommonService.hasKey(newKey);
        boolean oldKeyExists = redisCommonService.hasKey(oldKey);
        System.out.println("5. 重命名后新键是否存在：" + newKeyExists); // 输出：true
        System.out.println("   重命名后旧键是否存在：" + oldKeyExists); // 输出：false

        // 6. 删除单个键
        Boolean delete1 = redisCommonService.delete(testKey1);
        System.out.println("6. 删除" + testKey1 + "成功：" + delete1); // 输出：true
        System.out.println("   删除后是否存在：" + redisCommonService.hasKey(testKey1)); // 输出：false

        // 7. 批量删除键
        Long deleteCount = redisCommonService.deleteBatch(testKey2, newKey);
        System.out.println("7. 批量删除的键数量：" + deleteCount); // 输出：2
        System.out.println("   批量删除后testKey2是否存在：" + redisCommonService.hasKey(testKey2)); // 输出：false
    }
}