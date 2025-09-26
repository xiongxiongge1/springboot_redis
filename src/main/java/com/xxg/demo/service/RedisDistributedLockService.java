package com.xxg.demo.service;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class RedisDistributedLockService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    // 锁的默认过期时间（30秒）
    private static final long DEFAULT_EXPIRE = 30;

    /**
     * 获取分布式锁
     * @param lockKey 锁的键
     * @return 锁的标识（释放锁时需要验证），获取失败返回null
     */
    public String tryLock(String lockKey) {
        return tryLock(lockKey, DEFAULT_EXPIRE, TimeUnit.SECONDS);
    }

    /**
     * 获取分布式锁（自定义过期时间）
     * @param lockKey 锁的键
     * @param expire 过期时间
     * @param unit 时间单位
     * @return 锁的标识
     */
    public String tryLock(String lockKey, long expire, TimeUnit unit) {
      String lockValue = UUID.randomUUID().toString();
        Boolean success = redisTemplate.opsForValue().setIfAbsent(lockKey, lockValue, expire, unit);
        return success != null && success ? lockKey : null;
    }

    /**
     * 释放分布式锁
     * @param lockKey 锁的键
     * @param lockValue 锁的标识（获取锁时返回的值）
     * @return 释放成功返回true
     */
    public boolean releaseLock(String lockKey, String lockValue) {
        if (!StringUtils.hasText(lockValue)) {
            return false;
        }

        // 验证锁的标识（防止误删）
        Object currentValue = redisTemplate.opsForValue().get(lockKey);
        if (lockValue.equals(currentValue)) {
            // 标识一致，释放锁
            return redisTemplate.delete(lockKey);
        }

        return false;
    }
}
