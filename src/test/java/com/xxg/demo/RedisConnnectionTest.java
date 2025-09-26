package com.xxg.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ResourceLoaderAware;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisConnnectionTest {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;


    @Test
    public void testConnection(){
        // 设置测试数据
        redisTemplate.opsForValue().set("test:connection","success");

        // 测试获取值
        Object value = redisTemplate.opsForValue().get("test:connection");
        System.out.println("从Redis获取到的值是："+ value);
    }
}
