package com.xxg.demo;

import com.xxg.demo.service.RedisSetService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

@SpringBootTest
public class RedisSetServiceTest {

    @Autowired
    private RedisSetService redisSetService;

    @Test
    public void testSetOperations() {
        // 定义两个集合键（例如：两个用户的关注列表）
        String setKey1 = "user:100:follows";
        String setKey2 = "user:101:follows";

        // 1. 向集合添加元素
        // 用户100关注了ID为1、2、3、4的用户
        Long addCount1 = redisSetService.add(setKey1, 1, 2, 3, 4);
        System.out.println("1. 用户100添加的新关注数：" + addCount1); // 输出：4

        // 用户101关注了ID为3、4、5、6的用户
        Long addCount2 = redisSetService.add(setKey2, 3, 4, 5, 6);
        System.out.println("2. 用户101添加的新关注数：" + addCount2); // 输出：4

        // 测试重复添加（不会重复计数）
        Long addCount3 = redisSetService.add(setKey1, 2, 3);
        System.out.println("3. 重复添加的数量：" + addCount3); // 输出：0

        // 2. 获取集合所有元素
        Set<Object> follows1 = redisSetService.members(setKey1);
        System.out.println("4. 用户100的关注列表：" + follows1); // 输出：[1, 2, 3, 4]（顺序可能不同）

        // 3. 判断元素是否在集合中
        boolean isFollow = redisSetService.isMember(setKey1, 2);
        System.out.println("5. 用户100是否关注了2：" + isFollow); // 输出：true

        // 4. 获取集合大小
        Long size1 = redisSetService.size(setKey1);
        System.out.println("6. 用户100的关注总数：" + size1); // 输出：4

        // 5. 集合交集（共同关注）
        Set<Object> commonFollows = redisSetService.intersect(setKey1, setKey2);
        System.out.println("7. 两个用户的共同关注：" + commonFollows); // 输出：[3, 4]

        // 6. 集合并集（所有关注）
        Set<Object> allFollows = redisSetService.union(setKey1, setKey2);
        System.out.println("8. 两个用户的所有关注（去重）：" + allFollows); // 输出：[1, 2, 3, 4, 5, 6]

        // 7. 集合差集（用户100关注但用户101不关注的）
        Set<Object> diffFollows = redisSetService.difference(setKey1, setKey2);
        System.out.println("9. 用户100独有的关注：" + diffFollows); // 输出：[1, 2]

        // 8. 移除元素
        Long removeCount = redisSetService.remove(setKey1, 1, 2);
        System.out.println("10. 移除的关注数：" + removeCount); // 输出：2

        Set<Object> remainingFollows = redisSetService.members(setKey1);
        System.out.println("11. 剩余关注列表：" + remainingFollows); // 输出：[3, 4]
    }
}