package com.library.svc.loans.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoanRequest {
    @NotBlank (message = "El ISBN es obligatorio")
    private String isbn;

    @NotBlank (message = "El miembro es obligatorio")
    private String memberId;
}
