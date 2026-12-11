package com.library.svc.catalog.dto;

import com.library.svc.catalog.model.Book;

public record BookResponse(Book book, String source) {
}