package com.library.svc.catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookRequest {
    @NotBlank (message = "El ISBN es obligatorio")
    private String isbn;

    @NotBlank (message = "El título es obligatorio")
    private String title;

    @NotBlank (message = "El autor es obligatorio")
    private String author;

    @NotBlank (message = "El género es obligatorio")
    private String genre;

    @NotNull (message = "El año de publicación es obligatorio")
    private Integer publicationYear;

    @NotNull (message = "La cantidad de copias es obligatoria")
    private Integer totalCopies;
}
