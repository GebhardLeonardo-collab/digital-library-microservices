package com.library.svc.members;

import com.library.svc.members.model.Member;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@SpringBootApplication
public class SvcMembersApplication {

    public static void main(String[] args) {
        SpringApplication.run(SvcMembersApplication.class, args);
    }

    @Bean
    public RedisTemplate<String, Member> memberRedisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Member> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        template.setKeySerializer(new StringRedisSerializer());
        return template;
    }

}
