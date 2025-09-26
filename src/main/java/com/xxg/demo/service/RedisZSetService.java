package com.xxg.demo.service;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;


import java.util.Set;

@Service
public class RedisZSetService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 向有序集合添加元素并指定分数
     * @param key 有序集合键
     * @param value 元素值
     * @param score 分数（用于排序）
     * @return 添加成功返回true，已存在则更新分数并返回false
     */
    public Boolean add(String key, Object value, double score) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.add(key, value, score);
    }

    /**
     * 批量添加有序集合元素
     * @param key 有序集合键
     * @param tuples 包含元素和分数的集合
     * @return 成功添加的元素数量
     */
    public Long addAll(String key, Set<ZSetOperations.TypedTuple<Object>> tuples) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.add(key, tuples);
    }

    /**
     * 按索引范围获取元素（升序）
     * @param key 有序集合键
     * @param start 开始索引（0表示第一个元素）
     * @param end 结束索引（-1表示最后一个元素）
     * @return 元素集合（按分数升序排列）
     */
    public Set<Object> range(String key, long start, long end) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.range(key, start, end);
    }

    /**
     * 按索引范围获取元素及分数（升序）
     * @param key 有序集合键
     * @param start 开始索引
     * @param end 结束索引
     * @return 包含元素和分数的集合
     */
    public Set<ZSetOperations.TypedTuple<Object>> rangeWithScores(String key, long start, long end) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.rangeWithScores(key, start, end);
    }

    /**
     * 按分数范围获取元素（升序）
     * @param key 有序集合键
     * @param min 最小分数
     * @param max 最大分数
     * @return 元素集合（按分数升序排列）
     */
    public Set<Object> rangeByScore(String key, double min, double max) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.rangeByScore(key, min, max);
    }

    /**
     * 按分数范围获取元素（降序）
     * @param key 有序集合键
     * @param min 最小分数
     * @param max 最大分数
     * @return 元素集合（按分数降序排列）
     */
    public Set<Object> reverseRangeByScore(String key, double min, double max) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.reverseRangeByScore(key, min, max);
    }

    /**
     * 获取元素的排名（升序，从0开始）
     * @param key 有序集合键
     * @param value 元素值
     * @return 排名（0表示第一名），不存在返回null
     */
    public Long rank(String key, Object value) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.rank(key, value);
    }

    /**
     * 获取元素的排名（降序，从0开始）
     * @param key 有序集合键
     * @param value 元素值
     * @return 排名（0表示第一名），不存在返回null
     */
    public Long reverseRank(String key, Object value) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.reverseRank(key, value);
    }

    /**
     * 获取有序集合的元素数量
     * @param key 有序集合键
     * @return 元素数量
     */
    public Long size(String key) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.size(key);
    }

    /**
     * 增加元素的分数
     * @param key 有序集合键
     * @param value 元素值
     * @param delta 增加的分数（可以为负数，表示减少）
     * @return 增加后的分数
     */
    public Double incrementScore(String key, Object value, double delta) {
        ZSetOperations<String, Object> zSetOperations = redisTemplate.opsForZSet();
        return zSetOperations.incrementScore(key, value, delta);
    }
}
