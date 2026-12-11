package com.library.svc.catalog.service;

import com.library.svc.catalog.model.Book;
import com.library.svc.catalog.dto.BookResponse;
import com.library.svc.catalog.repository.BookRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class BookService {

    private static final String CACHE_PREFIX = "book:";
    private static final long TTL_SECONDS = 60;
    private static final long DATABASE_DELAY_MS = 80;

    private final RedisTemplate<String, Book> redisTemplate;
    private final BookRepository repository;

    public BookService(RedisTemplate<String, Book> redisTemplate, BookRepository repository) {
        this.redisTemplate = redisTemplate;
        this.repository = repository;
    }

    public Book save(Book book) {
        return repository.save(book);
    }

    public BookResponse findByIsbn(String isbn) {
        String key = CACHE_PREFIX + isbn;

        Book cachedBook = redisTemplate.opsForValue().get(key);
        if (cachedBook != null) {
            return new BookResponse(cachedBook, "CACHE Redis (~2ms)");
        }

        simulateDatabaseDelay();
        Book book = repository.findById(isbn).orElse(null);
        if (book == null) {
            return null;
        }

        redisTemplate.opsForValue().set(key, book, TTL_SECONDS, TimeUnit.SECONDS);
        return new BookResponse(book, "DATABASE (~80ms)");
    }

    private void simulateDatabaseDelay() {
        try {
            Thread.sleep(DATABASE_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}