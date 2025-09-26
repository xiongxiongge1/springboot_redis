package com.xxg.demo;

import com.xxg.demo.service.RedisZSetService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.ZSetOperations;

import java.util.HashSet;
import java.util.Set;

@SpringBootTest
public class RedisZSetServiceTest {

    @Autowired
    private RedisZSetService redisZSetService;

    @Test
    public void testZSetOperations() {
        // 有序集合键（例如：游戏积分排行榜）
        String zSetKey = "game:ranking";

        // 1. 添加单个元素
        redisZSetService.add(zSetKey, "用户A", 80);
        redisZSetService.add(zSetKey, "用户B", 95);
        redisZSetService.add(zSetKey, "用户C", 70);
        System.out.println("1. 有序集合大小：" + redisZSetService.size(zSetKey)); // 输出：3

        // 2. 批量添加元素
        Set<ZSetOperations.TypedTuple<Object>> tuples = new HashSet<>();
        tuples.add(new DefaultTypedTuple<>("用户D", 85.0));
        tuples.add(new DefaultTypedTuple<>("用户E", 90.0));
        Long addCount = redisZSetService.addAll(zSetKey, tuples);
        System.out.println("2. 批量添加的元素数量：" + addCount); // 输出：2
        System.out.println("   当前集合大小：" + redisZSetService.size(zSetKey)); // 输出：5

        // 3. 增加元素分数（用户C获得10分）
        Double newScore = redisZSetService.incrementScore(zSetKey, "用户C", 10);
        System.out.println("3. 用户C的新分数：" + newScore); // 输出：80.0

        // 4. 按索引范围获取元素（升序，从0到2）
        Set<Object> rangeAsc = redisZSetService.range(zSetKey, 0, 2);
        System.out.println("4. 分数最低的3个用户：" + rangeAsc); // 输出：[用户C, 用户A, 用户D]

        // 5. 获取元素及分数（降序前3名）
        Set<ZSetOperations.TypedTuple<Object>> top3 = redisZSetService.rangeWithScores(zSetKey, 2, 4);
        System.out.println("5. 前三名用户及分数：");
        for (ZSetOperations.TypedTuple<Object> tuple : top3) {
            System.out.println("   " + tuple.getValue() + "：" + tuple.getScore());
        }
        // 输出：
        // 用户D：85.0
        // 用户E：90.0
        // 用户B：95.0

        // 6. 按分数范围获取元素（80-90分）
        Set<Object> scoreRange = redisZSetService.rangeByScore(zSetKey, 80, 90);
        System.out.println("6. 80-90分的用户：" + scoreRange); // 输出：[用户C, 用户A, 用户D, 用户E]

        // 7. 获取元素排名（升序）
        Long rankA = redisZSetService.rank(zSetKey, "用户A");
        System.out.println("7. 用户A的升序排名（第n+1名）：" + (rankA + 1)); // 输出：2

        // 8. 获取元素排名（降序）
        Long reverseRankB = redisZSetService.reverseRank(zSetKey, "用户B");
        System.out.println("8. 用户B的降序排名（第n+1名）：" + (reverseRankB + 1)); // 输出：1
    }

    // 辅助类：实现TypedTuple接口
    static class DefaultTypedTuple<T> implements ZSetOperations.TypedTuple<T> {
        private final T value;
        private final Double score;

        public DefaultTypedTuple(T value, Double score) {
            this.value = value;
            this.score = score;
        }

        @Override
        public Double getScore() {
            return score;
        }

        @Override
        public T getValue() {
            return value;
        }

        @Override
        public int compareTo(ZSetOperations.TypedTuple<T> o) {
            return Double.compare(this.score, o.getScore());
        }
    }
}
