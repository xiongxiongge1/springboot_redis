package com.xxg.demo;

import com.xxg.demo.service.RedisHashService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@SpringBootTest
public class RedisHashServiceTest {

    @Autowired
    private RedisHashService redisHashService;

    @Test
    public void testHashOperations() {
        // 哈希表的键（通常用"对象类型:ID"的格式）
        String hashKey = "user:1001";

        // 1. 单个字段存储
        redisHashService.put(hashKey, "id", 1001);
        redisHashService.put(hashKey, "name", "张三");
        redisHashService.put(hashKey, "age", 25);

        // 2. 获取单个字段值
        Object name = redisHashService.get(hashKey, "name");
        System.out.println("1. 获取姓名：" + name); // 输出：张三

        // 3. 批量存储字段
        Map<String, Object> otherInfo = new HashMap<>();
        otherInfo.put("gender", "男");
        otherInfo.put("email", "zhangsan@example.com");
        redisHashService.putAll(hashKey, otherInfo);

        // 4. 获取所有字段和值
        Map<Object, Object> userInfo = redisHashService.getAll(hashKey);
        System.out.println("2. 用户所有信息：" + userInfo);
        // 输出类似：{id=1001, name=张三, age=25, gender=男, email=zhangsan@example.com}

        // 5. 获取所有字段名
        Set<Object> fields = redisHashService.getKeys(hashKey);
        System.out.println("3. 所有字段名：" + fields);
        // 输出类似：[id, name, age, gender, email]

        // 6. 判断字段是否存在
        boolean hasEmail = redisHashService.hasKey(hashKey, "email");
        System.out.println("4. 是否有email字段：" + hasEmail); // 输出：true

        // 7. 删除字段
        Long deleteCount = redisHashService.delete(hashKey, "gender", "email");
        System.out.println("5. 删除的字段数量：" + deleteCount); // 输出：2

        // 验证删除结果
        Map<Object, Object> remainingInfo = redisHashService.getAll(hashKey);
        System.out.println("6. 删除后剩余信息：" + remainingInfo);
        // 输出类似：{id=1001, name=张三, age=25}
    }
}