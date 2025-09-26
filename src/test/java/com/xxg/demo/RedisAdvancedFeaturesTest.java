package com.xxg.demo;

import com.xxg.demo.service.RedisDistributedLockService;
import com.xxg.demo.service.RedisMessagePublisher;
import com.xxg.demo.service.RedisTransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootTest
public class RedisAdvancedFeaturesTest {

    @Autowired
    private RedisTransactionService transactionService;

    @Autowired
    private RedisMessagePublisher publisher;

    @Autowired
    private RedisDistributedLockService lockService;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // 测试事务
    @Test
    public void testTransaction() {
        String userA = "user:balance:A";
        String userB = "user:balance:B";

        // 初始化余额
        redisTemplate.opsForValue().set(userA, 100.0);
        redisTemplate.opsForValue().set(userB, 200.0);

        // 转账（A向B转30）
        List<Object> result = transactionService.transfer(userA, userB, 30);
        System.out.println("事务执行结果：" + result);

        // 查看结果
        System.out.println("A的余额：" + redisTemplate.opsForValue().get(userA)); // 70
        System.out.println("B的余额：" + redisTemplate.opsForValue().get(userB)); // 230
    }

    // 测试发布/订阅
    @Test
    public void testPubSub() throws InterruptedException {
        // 发布消息
        publisher.publish("这是一条测试消息");
        publisher.publish("Hello, Redis Pub/Sub!");

        // 等待消息处理
        Thread.sleep(1000);
    }

    // 测试分布式锁
    @Test
    public void testDistributedLock() throws InterruptedException {
        String lockKey = "test:distributed:lock";
        ExecutorService executor = Executors.newFixedThreadPool(5);
        CountDownLatch latch = new CountDownLatch(5);

        // 5个线程竞争锁
        for (int i = 0; i < 5; i++) {
            final int threadNum = i;
            executor.submit(() -> {
                String lockValue = null; // 提升作用域
                try {
                    // 获取锁
                    lockValue = lockService.tryLock(lockKey);
                    if (lockValue != null) {
                        System.out.println("线程" + threadNum + "获取锁成功，执行任务...");
                        Thread.sleep(1000); // 模拟任务执行
                    } else {
                        System.out.println("线程" + threadNum + "获取锁失败");
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    // 释放锁
                    lockService.releaseLock(lockKey, lockValue);
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();
    }

}
