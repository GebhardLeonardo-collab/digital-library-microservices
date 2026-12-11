package com.library.svc.catalog.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "books")
public class Book {
    @Id
    private String isbn;
    private String title;
    private String author;
    private String genre;
    private Integer publicationYear;
    private Boolean available;
    private Integer totalCopies;
    private Integer availableCopies;
}
