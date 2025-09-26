package com.xxg.demo;

import com.xxg.demo.service.RedisListService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class RedisListServiceTest {

    @Autowired
    private RedisListService redisListService;


    @Test
    public void testListOperations() {
        String listKey = "test:list:messages";

        // 1. 从右侧添加元素
        redisListService.rightPush(listKey, "消息1");
        redisListService.rightPush(listKey, "消息2");
        System.out.println("1. 右侧添加后长度：" + redisListService.size(listKey)); // 输出：2

        // 2. 从左侧添加元素
        redisListService.leftPush(listKey, "消息0");
        System.out.println("2. 左侧添加后长度：" + redisListService.size(listKey)); // 输出：3

        // 3. 批量添加元素
        List<Object> messages = Arrays.asList("消息3", "消息4");
        redisListService.rightPushAll(listKey, messages);
        System.out.println("3. 批量添加后长度：" + redisListService.size(listKey)); // 输出：5

        // 4. 获取所有元素（0到-1表示全部）
        List<Object> allElements = redisListService.range(listKey, 0, -1);
        System.out.println("4. 所有元素：" + allElements);
        // 输出：[消息0, 消息1, 消息2, 消息3, 消息4]

        // 5. 获取指定范围元素（索引1到3）
        List<Object> rangeElements = redisListService.range(listKey, 1, 3);
        System.out.println("5. 索引1-3的元素：" + rangeElements); // 输出：[消息1, 消息2, 消息3]

        // 6. 左侧弹出元素
        Object leftElement = redisListService.leftPop(listKey);
        System.out.println("6. 左侧弹出元素：" + leftElement); // 输出：消息0
        System.out.println("   弹出后长度：" + redisListService.size(listKey)); // 输出：4

        // 7. 右侧弹出元素
        Object rightElement = redisListService.rightPop(listKey);
        System.out.println("7. 右侧弹出元素：" + rightElement); // 输出：消息4
        System.out.println("   弹出后长度：" + redisListService.size(listKey)); // 输出：3

        // 8. 截取列表（只保留索引0到1的元素）
        redisListService.trim(listKey, 0, 1);
        List<Object> trimmedElements = redisListService.range(listKey, 0, -1);
        System.out.println("8. 截取后元素：" + trimmedElements); // 输出：[消息1, 消息2]
    }
}
