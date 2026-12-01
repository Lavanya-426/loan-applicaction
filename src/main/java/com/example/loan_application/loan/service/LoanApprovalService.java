package com.example.loan_application.loan.service;

import com.example.loan_application.loan.entity.LoanStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class LoanApprovalService {

    private static final BigDecimal MINIMUM_INCOME =
            new BigDecimal("30000");

    private static final int MINIMUM_CREDIT_SCORE = 700;

    private static final BigDecimal MAXIMUM_LOAN_MULTIPLIER =
            new BigDecimal("20");

    public LoanStatus determineStatus(
            BigDecimal monthlyIncome,
            Integer creditScore,
            BigDecimal loanAmount) {

        if (monthlyIncome.compareTo(MINIMUM_INCOME) < 0) {
            return LoanStatus.REJECTED;
        }

        if (creditScore < MINIMUM_CREDIT_SCORE) {
            return LoanStatus.REJECTED;
        }

        BigDecimal maximumLoanAmount =
                monthlyIncome.multiply(MAXIMUM_LOAN_MULTIPLIER);

        if (loanAmount.compareTo(maximumLoanAmount) > 0) {
            return LoanStatus.REJECTED;
        }

        return LoanStatus.APPROVED;
    }
}