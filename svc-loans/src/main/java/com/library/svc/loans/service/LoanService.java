package com.library.svc.loans.service;

import com.library.svc.loans.model.Loan;
import com.library.svc.loans.dto.LoanResponse;
import com.library.svc.loans.repository.LoanRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.concurrent.TimeUnit;

@Service
public class LoanService {

    private static final String CACHE_PREFIX = "loan:";
    private static final long TTL_SECONDS = 60;
    private static final long DATABASE_DELAY_MS = 80;

    private final RedisTemplate<String, Loan> redisTemplate;
    private final LoanRepository repository;

    public LoanService(RedisTemplate<String, Loan> redisTemplate, LoanRepository repository) {
        this.redisTemplate = redisTemplate;
        this.repository = repository;
    }

    public Loan create(Loan loan) {
        loan.setId("PRE-" + System.currentTimeMillis());
        loan.setLoanDate(LocalDate.now().toString());
        loan.setEstimatedReturnDate(LocalDate.now().plusDays(14).toString());
        loan.setActualReturnDate(null);
        loan.setStatus("ACTIVE");
        return repository.save(loan);
    }

    public LoanResponse findById(String id) {
        String key = CACHE_PREFIX + id;

        Loan cachedLoan = redisTemplate.opsForValue().get(key);
        if (cachedLoan != null) {
            return new LoanResponse(cachedLoan, "CACHE Redis (~2ms)");
        }

        simulateDatabaseDelay();
        Loan loan = repository.findById(id).orElse(null);
        if (loan == null) {
            return null;
        }

        redisTemplate.opsForValue().set(key, loan, TTL_SECONDS, TimeUnit.SECONDS);
        return new LoanResponse(loan, "DATABASE (~80ms)");
    }

    public Loan returnLoan(String id) {
        Loan loan = repository.findById(id).orElse(null);
        if (loan == null) {
            return null;
        }
        loan.setActualReturnDate(LocalDate.now().toString());
        loan.setStatus("RETURNED");
        repository.save(loan);
        redisTemplate.delete(CACHE_PREFIX + id);
        return loan;
    }

    private void simulateDatabaseDelay() {
        try {
            Thread.sleep(DATABASE_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}