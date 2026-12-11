package com.library.svc.members.service;

import com.library.svc.members.model.Member;
import com.library.svc.members.dto.MemberResponse;
import com.library.svc.members.repository.MemberRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.concurrent.TimeUnit;

@Service
public class MemberService {

    private static final String CACHE_PREFIX = "member:";
    private static final long TTL_SECONDS = 120;
    private static final long DATABASE_DELAY_MS = 80;

    private final RedisTemplate<String, Member> redisTemplate;
    private final MemberRepository repository;

    public MemberService(RedisTemplate<String, Member> redisTemplate, MemberRepository repository) {
        this.redisTemplate = redisTemplate;
        this.repository = repository;
    }

    public Member create(Member member) {
        member.setId(String.format("M%03d", repository.count() + 1));
        member.setRegistrationDate(LocalDate.now().toString());
        member.setActiveLoans(0);
        return repository.save(member);
    }

    public MemberResponse findById(String id) {
        String key = CACHE_PREFIX + id;

        Member cachedMember = redisTemplate.opsForValue().get(key);
        if (cachedMember != null) {
            return new MemberResponse(cachedMember, "CACHE Redis (~2ms)");
        }

        simulateDatabaseDelay();
        Member member = repository.findById(id).orElse(null);
        if (member == null) {
            return null;
        }

        redisTemplate.opsForValue().set(key, member, TTL_SECONDS, TimeUnit.SECONDS);
        return new MemberResponse(member, "DATABASE (~80ms)");
    }

    private void simulateDatabaseDelay() {
        try {
            Thread.sleep(DATABASE_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
