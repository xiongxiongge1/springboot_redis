package com.xxg.demo.service;


import jakarta.annotation.Resource;
import org.springframework.data.redis.core.ListOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RedisListService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 从列表左侧（头部）添加元素
     * @param key 列表键
     * @param value 要添加的元素
     * @return 添加后列表的长度
     */
    public Long leftPush(String key, Object value) {
        ListOperations<String, Object> listOperations = redisTemplate.opsForList();
        return  listOperations.leftPush(key, value);
    }

    /**
     * 从列表右侧（尾部）添加元素
     * @param key 列表键
     * @param value 要添加的元素
     * @return 添加后列表的长度
     */
    public Long rightPush(String key, Object value) {
        ListOperations<String, Object> listOperations = redisTemplate.opsForList();
        return listOperations.rightPush(key, value);
    }

    /**
     * 批量从右侧添加元素
     * @param key 列表键
     * @param values 元素集合
     * @return 添加后列表的长度
     */
    public Long rightPushAll(String key, List<Object> values) {
        ListOperations<String, Object> listOperations = redisTemplate.opsForList();
        return listOperations.rightPushAll(key, values);
    }

    /**
     * 获取列表指定范围的元素
     * @param key 列表键
     * @param start 开始索引（0表示第一个元素）
     * @param end 结束索引（-1表示最后一个元素）
     * @return 元素列表
     */
    public List<Object> range(String key, long start, long end) {
        ListOperations<String, Object> listOperations = redisTemplate.opsForList();
        return listOperations.range(key, start, end);
    }

    /**
     * 移除并返回列表左侧第一个元素
     * @param key 列表键
     * @return 被移除的元素
     */
    public Object leftPop(String key) {
        ListOperations<String, Object> listOperations = redisTemplate.opsForList();
        return listOperations.leftPop(key);
    }

    /**
     * 移除并返回列表右侧第一个元素
     * @param key 列表键
     * @return 被移除的元素
     */
    public Object rightPop(String key) {
        ListOperations<String, Object> listOperations = redisTemplate.opsForList();
        return listOperations.rightPop(key);
    }

    /**
     * 获取列表长度
     * @param key 列表键
     * @return 列表长度（不存在返回0）
     */
    public Long size(String key) {
        ListOperations<String, Object> listOperations = redisTemplate.opsForList();
        return listOperations.size(key);
    }

    /**
     * 截取列表，只保留指定范围的元素
     * @param key 列表键
     * @param start 开始索引
     * @param end 结束索引
     */
    public void trim(String key, long start, long end) {
        ListOperations<String, Object> listOperations = redisTemplate.opsForList();
        listOperations.trim(key, start, end);
    }
}
