package com.xxg.demo.service;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class RedisHashService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 存储哈希字段和值
     * @param key 哈希表的键（如"user:100"）
     * @param hashKey 字段名（如"name"）
     * @param value 字段值（如"张三"）
     */
    public void put(String key, String hashKey, Object value){
        HashOperations<String, Object, Object> hashOperations = redisTemplate.opsForHash();
        hashOperations.put(key, hashKey, value);
    }

    /**
     * 批量存储哈希字段和值
     * @param key 哈希表的键
     * @param map 包含多个字段和值的Map
     */
    public void putAll(String key, Map<String, Object> map) {
        HashOperations<String, Object, Object> hashOperations = redisTemplate.opsForHash();
        hashOperations.putAll(key, map);
    }

    /**
     * 获取指定哈希字段的值
     * @param key 哈希表的键
     * @param hashKey 字段名
     * @return 字段值（不存在则返回null）
     */
    public Object get(String key, String hashKey) {
        HashOperations<String, Object, Object> hashOperations = redisTemplate.opsForHash();
        return hashOperations.get(key, hashKey);
    }
    /**
     * 获取哈希中所有字段和值
     * @param key 哈希表的键
     * @return 包含所有字段和值的Map
     */
    public Map<Object, Object> getAll(String key){
        HashOperations<String, Object, Object> hashOperations = redisTemplate.opsForHash();
        return hashOperations.entries(key);
    }

    /**
     * 获取哈希中所有字段名
     * @param key 哈希表的键
     * @return 字段名集合
     */
    public Set<Object> getKeys(String key) {
        HashOperations<String, Object, Object> hashOperations = redisTemplate.opsForHash();
        return hashOperations.keys(key);
    }
    /**
     * 删除哈希中的一个或多个字段
     * @param key 哈希表的键
     * @param hashKeys 要删除的字段名数组
     * @return 被删除的字段数量
     */
    public Long delete(String key, String... hashKeys) {
        HashOperations<String, Object, Object> hashOperations = redisTemplate.opsForHash();
        return hashOperations.delete(key, (Object[]) hashKeys);
    }
    /**
     * 判断哈希中是否存在指定字段
     * @param key 哈希表的键
     * @param hashKey 字段名
     * @return 存在返回true，否则返回false
     */
    public boolean hasKey(String key, String hashKey) {
        HashOperations<String, Object, Object> hashOperations = redisTemplate.opsForHash();
        return hashOperations.hasKey(key, hashKey);
    }
}
