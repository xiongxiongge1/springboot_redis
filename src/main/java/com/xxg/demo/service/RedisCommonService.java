package com.xxg.demo.service;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class RedisCommonService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 删除指定键
     * @param key 要删除的键
     * @return 删除成功返回true，键不存在返回false
     */
    public Boolean delete(String key) {
        return redisTemplate.delete(key);
    }

    /**
     * 批量删除键
     * @param keys 要删除的键数组
     * @return 成功删除的键数量
     */
    public Long deleteBatch(String... keys) {
        return redisTemplate.delete(List.of(keys));
    }

    /**
     * 判断键是否存在
     * @param key 要判断的键
     * @return 存在返回true，否则返回false
     */
    public Boolean hasKey(String key) {
        return redisTemplate.hasKey(key);
    }

    /**
     * 设置键的过期时间
     * @param key 键
     * @param timeout 过期时间
     * @param unit 时间单位
     * @return 设置成功返回true
     */
    public Boolean expire(String key, long timeout, TimeUnit unit) {
        return redisTemplate.expire(key, timeout, unit);
    }

    /**
     * 获取键的剩余过期时间（单位：秒）
     * @param key 键
     * @return 剩余秒数（-1表示永久有效，-2表示键不存在）
     */
    public Long getExpire(String key) {
        return redisTemplate.getExpire(key);
    }

    /**
     * 获取键的剩余过期时间（指定单位）
     * @param key 键
     * @param unit 时间单位
     * @return 剩余时间
     */
    public Long getExpire(String key, TimeUnit unit) {
        return redisTemplate.getExpire(key, unit);
    }

    /**
     * 移除键的过期时间（使其永久有效）
     * @param key 键
     * @return 移除成功返回true
     */
    public Boolean persist(String key) {
        return redisTemplate.persist(key);
    }

    /**
     * 重命名键
     * @param oldKey 旧键名
     * @param newKey 新键名
     */
    public void rename(String oldKey, String newKey) {
        redisTemplate.rename(oldKey, newKey);
    }
}
