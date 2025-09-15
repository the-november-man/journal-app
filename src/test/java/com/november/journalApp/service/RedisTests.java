package com.november.journalApp.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTests {

    @Autowired
    private RedisTemplate redisTemplate;

    @Disabled
    @Test
    public void testRedisConnection() {
        redisTemplate.opsForValue().set("id", "the-november-man");
        Object id = redisTemplate.opsForValue().get("id");
        Object name = redisTemplate.opsForValue().get("name");
        int i = 0;
    }
}
