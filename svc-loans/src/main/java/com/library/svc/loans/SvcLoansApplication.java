package com.library.svc.loans;

import com.library.svc.loans.model.Loan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@SpringBootApplication
public class SvcLoansApplication {

    public static void main(String[] args) {
        SpringApplication.run(SvcLoansApplication.class, args);
    }

    @Bean
    public RedisTemplate<String, Loan> loanRedisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Loan> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        template.setKeySerializer(new StringRedisSerializer());
        return template;
    }

}
