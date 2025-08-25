package com.webflux.reactiveProgramming.config;

import com.webflux.reactiveProgramming.dto.EmployeeDto;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.ReactiveRedisConnectionFactory;
import org.springframework.data.redis.core.ReactiveRedisOperations;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {
    @Bean
    ReactiveRedisOperations<String, EmployeeDto> redisOperations(ReactiveRedisConnectionFactory factory) {
        Jackson2JsonRedisSerializer<EmployeeDto> serializer = new Jackson2JsonRedisSerializer<>(EmployeeDto.class);

        RedisSerializationContext.RedisSerializationContextBuilder<String, EmployeeDto> builder =
                RedisSerializationContext.newSerializationContext(new StringRedisSerializer());

        RedisSerializationContext<String, EmployeeDto> context = builder.value(serializer).build();

        return new ReactiveRedisTemplate<>(factory, context);
    }

}