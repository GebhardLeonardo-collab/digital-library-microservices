package com.library.svc.loans.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "loans")
public class Loan {
    @Id
    private String id;
    private String isbn;
    private String memberId;
    private String loanDate;
    private String estimatedReturnDate;
    private String actualReturnDate;
    private String status;
}
