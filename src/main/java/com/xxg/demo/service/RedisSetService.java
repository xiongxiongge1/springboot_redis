package com.xxg.demo.service;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.SetOperations;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class RedisSetService {
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 向集合添加一个或多个元素
     * @param key 集合键
     * @param values 要添加的元素
     * @return 成功添加的元素数量（已存在的元素不会被重复添加）
     */
    public Long add(String key, Object... values) {
        SetOperations<String, Object> setOperations = redisTemplate.opsForSet();
        return setOperations.add(key, values);
    }

    /**
     * 获取集合中所有元素
     * @param key 集合键
     * @return 集合中的所有元素
     */
    public Set<Object> members(String key) {
        SetOperations<String, Object> setOperations = redisTemplate.opsForSet();
        return setOperations.members(key);
    }

    /**
     * 获取两个集合的交集
     * @param key1 第一个集合键
     * @param key2 第二个集合键
     * @return 两个集合的交集元素
     */
    public Set<Object> intersect(String key1, String key2) {
        SetOperations<String, Object> setOperations = redisTemplate.opsForSet();
        return setOperations.intersect(key1, key2);
    }

    /**
     * 获取两个集合的并集
     * @param key1 第一个集合键
     * @param key2 第二个集合键
     * @return 两个集合的并集元素（去重）
     */
    public Set<Object> union(String key1, String key2) {
        SetOperations<String, Object> setOperations = redisTemplate.opsForSet();
        return setOperations.union(key1, key2);
    }

    /**
     * 获取两个集合的差集（key1中有而key2中没有的元素）
     * @param key1 第一个集合键
     * @param key2 第二个集合键
     * @return 两个集合的差集元素
     */
    public Set<Object> difference(String key1, String key2) {
        SetOperations<String, Object> setOperations = redisTemplate.opsForSet();
        return setOperations.difference(key1, key2);
    }

    /**
     * 判断元素是否在集合中
     * @param key 集合键
     * @param value 要判断的元素
     * @return 存在返回true，否则返回false
     */
    public boolean isMember(String key, Object value) {
        SetOperations<String, Object> setOperations = redisTemplate.opsForSet();
        return setOperations.isMember(key, value);
    }

    /**
     * 获取集合的元素数量
     * @param key 集合键
     * @return 集合的大小
     */
    public Long size(String key) {
        SetOperations<String, Object> setOperations = redisTemplate.opsForSet();
        return setOperations.size(key);
    }

    /**
     * 从集合中移除一个或多个元素
     * @param key 集合键
     * @param values 要移除的元素
     * @return 成功移除的元素数量
     */
    public Long remove(String key, Object... values) {
        SetOperations<String, Object> setOperations = redisTemplate.opsForSet();
        return setOperations.remove(key, values);
    }
}
