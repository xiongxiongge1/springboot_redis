package com.xxg.demo.service;

import org.springframework.stereotype.Service;

@Service
public class RedisMessageSubscriber {

    /**
     * 处理收到的消息
     * @param message 消息内容
     */
    public void onMessage(String message) {
        System.out.println("收到消息：" + message);
        // 这里可以添加消息处理逻辑（如更新缓存、发送通知等）
    }
}
