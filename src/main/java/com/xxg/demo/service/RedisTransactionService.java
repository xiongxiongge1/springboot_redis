package com.xxg.demo.service;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.SessionCallback;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class RedisTransactionService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 执行事务操作
     * @param fromKey 源键（如：用户A的余额）
     * @param toKey 目标键（如：用户B的余额）
     * @param amount 转账金额
     * @return 事务执行结果
     */
    // TODO 此函数内部参数一直报错，暂未解决
    public List<Object> transfer(String fromKey, String toKey, double amount) {
//        // 明确指定SessionCallback的泛型为<String, Object>，与RedisTemplate保持一致
//        SessionCallback<List<Object>> sessionCallback = (SessionCallback<List<Object>>) operations -> {
//            // 1. 监视源键（现在watch方法可以正确识别String类型的键）
//            operations.watch(Long.);
//
//            // 2. 获取源键当前值（确保从Redis中获取的是数字类型）
//            Object fromObj = operations.opsForValue().get(fromKey);
//            Double fromValue = fromObj != null ? Double.parseDouble(fromObj.toString()) : 0.0;
//
//            if (fromValue < amount) {
//                // 余额不足，取消事务
//                operations.discard();
//                return null;
//            }
//
//            // 3. 开启事务
//            operations.multi();
//
//            // 4. 执行事务命令（现在increment方法可以正确识别参数类型）
//            operations.opsForValue().increment(fromKey, -amount);
//            operations.opsForValue().increment(toKey, amount);
//
//            // 5. 执行事务
//            return operations.exec();
//        };

        // 执行事务回调
//        return redisTemplate.execute(sessionCallback);
        return null;
    }
}
