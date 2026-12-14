package com.qk;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.*;

@SpringBootTest
public class SpringDataRedisTest {
    @Autowired
    private RedisTemplate<Object,Object> redisTemplate;
    @Test
    public void testString(){
        redisTemplate.delete("name");
        redisTemplate.delete("age");
        redisTemplate.delete("gender");
        //存储字符串
        redisTemplate.opsForValue().set("name","qk");
        //获取字符串
        String name = (String) redisTemplate.opsForValue().get("name");
        System.out.println(name);
        //mset
        Map<Object, Object> map = new HashMap<>();
        map.put("age","18");
        map.put("gender","男");
        redisTemplate.opsForValue().multiSet(map);
        //mget
        List<Object> objects = redisTemplate.opsForValue().multiGet(Arrays.asList("name", "age", "gender"));
        System.out.println(objects);
        //incr
        //redisTemplate.opsForValue().increment("age");暂时不能进行自增自减
        System.out.println(redisTemplate.opsForValue().get("age"));
        //decr
        //redisTemplate.opsForValue().decrement("age");
        System.out.println(redisTemplate.opsForValue().get("age"));

    }
    @Test
    public void testHash(){
        redisTemplate.opsForHash().put("user:1001","name","张三");
        redisTemplate.opsForHash().put("user:1001","age","23");
        redisTemplate.opsForHash().put("user:1001","gender","男");

        Object name = redisTemplate.opsForHash().get("user:1001", "name");
        System.out.println(name);

        Set<Object> keys = redisTemplate.opsForHash().keys("user:1001");
        System.out.println(keys);

        List<Object> values = redisTemplate.opsForHash().values("user:1001");
        System.out.println(values);

        Map<Object, Object> entries = redisTemplate.opsForHash().entries("user:1001");
        System.out.println(entries);
    }

    @Test
    public void testList(){
        redisTemplate.opsForList().leftPush("mylist","1");
        redisTemplate.opsForList().leftPush("mylist","2");
        redisTemplate.opsForList().leftPush("mylist","3");
        redisTemplate.opsForList().rightPush("mylist","4");


        Object first = redisTemplate.opsForList().getFirst("mylist");
        System.out.println(first);
        Object last = redisTemplate.opsForList().getLast("mylist");
        System.out.println(last);
        List<Object> range = redisTemplate.opsForList().range("mylist", 0, -1);
        System.out.println(range);
        Object leftPop = redisTemplate.opsForList().leftPop("mylist");
        System.out.println(leftPop);
        Object rightPop = redisTemplate.opsForList().rightPop("mylist");
        System.out.println(rightPop);
        List<Object> mylist = redisTemplate.opsForList().range("mylist", 0, -1);
        System.out.println(mylist);
        Long mylist1 = redisTemplate.opsForList().size("mylist");
        System.out.println(mylist1);

    }

    public void testSet(){
        redisTemplate.opsForSet().add("friends:zhangsan","小乔","大乔","孙尚香","夏侯惇");
        System.out.println(redisTemplate.opsForSet().size("friends:zhangsan"));
        System.out.println(redisTemplate.opsForSet().members("friends:zhangsan"));

        redisTemplate.opsForSet().add("friends:lisi","小乔","大乔","周瑜","奶妈");
        Set<Object> intersect = redisTemplate.opsForSet().intersect("friends:zhangsan", "friends:lisi");
        System.out.println(intersect);

        Set<Object> union = redisTemplate.opsForSet().union("friends:zhangsan", "friends:lisi");
        System.out.println(union);

        Set<Object> difference = redisTemplate.opsForSet().difference("friends:zhangsan", "friends:lisi");
        System.out.println(difference);

    }

    @Test
    public void testZSet(){
        redisTemplate.opsForZSet().add("news","小乔",888);
        redisTemplate.opsForZSet().add("news","大乔",980);
        redisTemplate.opsForZSet().add("news","关羽",990);
        redisTemplate.opsForZSet().add("news","刘备",999);
        Set<Object> news = redisTemplate.opsForZSet().range("zset", 0, -1);
        System.out.println(news);
        Set<Object> reverseRange = redisTemplate.opsForZSet().reverseRange("zset", 0, -1);
        System.out.println(reverseRange);
        Set<Object> rangeByScore = redisTemplate.opsForZSet().rangeByScore("zset", 0, 999);
        System.out.println(rangeByScore);

    }
    @Test
    public void test(){
        Set<Object> keys = redisTemplate.keys("*");
        System.out.println(keys);

        Boolean name = redisTemplate.hasKey("name");
        System.out.println(name);

    }

}
