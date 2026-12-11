package com.library.svc.loans.dto;

import com.library.svc.loans.model.Loan;

public record LoanResponse(Loan loan, String source) {
}