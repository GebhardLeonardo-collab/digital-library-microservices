package com.library.svc.loans.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;

@Entity
@Table(name = "loans")
public class Loan implements Serializable {

    @Id
    private String id;
    private String isbn;
    private String memberId;
    private String loanDate;
    private String estimatedReturnDate;
    private String actualReturnDate;
    private String status;

    public Loan() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public String getLoanDate() { return loanDate; }
    public void setLoanDate(String loanDate) { this.loanDate = loanDate; }

    public String getEstimatedReturnDate() { return estimatedReturnDate; }
    public void setEstimatedReturnDate(String estimatedReturnDate) { this.estimatedReturnDate = estimatedReturnDate; }

    public String getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(String actualReturnDate) { this.actualReturnDate = actualReturnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}