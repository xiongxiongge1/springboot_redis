package com.xxg.demo.service;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Service;

@Service
public class RedisMessagePublisher {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Resource
    private ChannelTopic topic;

    /**
     * 发布消息到频道
     * @param message 消息内容
     */
    public void publish(String message) {
        redisTemplate.convertAndSend(topic.getTopic(), message);
    }
}
