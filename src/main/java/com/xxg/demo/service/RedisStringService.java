package com.xxg.demo.service;


import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisStringService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 设置键值对（无过期时间）
     * @param key 键
     * @param value 值
     */
    public void set(String key, Object value){
        // 获取Redis字符串操作对象
        ValueOperations<String, Object> valueOperations = redisTemplate.opsForValue();
        //设置键值对
        valueOperations.set(key, value);
    }
    /**
     * 设置键值对并指定过期时间
     * @param key 键
     * @param value 值
     * @param timeout 过期时间
     * @param unit 时间单位（如秒、分钟）
     */
    public void setWithExpire(String key, Object value, long timeout, TimeUnit unit) {
        ValueOperations<String, Object> valueOperations = redisTemplate.opsForValue();
        // 设置键值对并指定过期时间
        valueOperations.set(key,value,timeout,unit);
    }

    /**
     * 根据键获取值
     * @param key 键
     * @return 值（如果键不存在则返回null）
     */
    public Object get(String key) {
        ValueOperations<String, Object> valueOperations = redisTemplate.opsForValue();
        return valueOperations.get(key);
    }
    /**
     * 自增操作（+1）
     * @param key 键
     * @return 自增后的值
     */
    public Long increment(String key) {
        ValueOperations<String, Object> valueOperations = redisTemplate.opsForValue();
        // 如果键不存在，会先初始化为0再自增
        return valueOperations.increment(key);
    }

    /**
     * 自定义步长自增/自减
     * @param key 键
     * @param delta 步长（正数为自增，负数为自减）
     * @return 操作后的值
     */
    public Long incrementBy(String key, long delta) {
        ValueOperations<String, Object> valueOperations = redisTemplate.opsForValue();
        return valueOperations.increment(key,delta);
    }

    /**
     * 自减操作（-1）
     * @param key 键
     * @return 自减后的值
     */
    public Long decrement(String key) {
        // 调用自增方法，步长为-1
        return incrementBy(key, -1);
    }

    /**
     * 自定义步长自减
     * @param key 键
     * @param delta 步长（正值，实际会被转为负数）
     * @return 操作后的值
     */
    public Long decrementBy(String key, long delta) {
        return incrementBy(key, -delta);
    }
}
