package com.webflux.reactiveProgramming.service;

import com.webflux.reactiveProgramming.dto.EmployeeDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import java.time.Duration;
import org.springframework.data.redis.core.ReactiveRedisOperations;

@Service
public class RedisService {

    private final ReactiveRedisOperations<String, EmployeeDto> redisOperations;

    @Autowired
    public RedisService(ReactiveRedisOperations<String, EmployeeDto> redisOperations) {
        this.redisOperations = redisOperations;
    }

    public Mono<Boolean> save(String key, EmployeeDto employee, long ttlSeconds) {
        return redisOperations.opsForValue()
                .set(key, employee, Duration.ofSeconds(ttlSeconds));
    }

    public Mono<EmployeeDto> get(String key) {
        return redisOperations.opsForValue().get(key);
    }

    public Mono<Boolean> delete(String key) {
        return redisOperations.opsForValue().delete(key);
    }
}