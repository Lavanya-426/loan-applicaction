
package com.example.loan_application.loan.dto;

import com.example.loan_application.loan.entity.LoanStatus;
import lombok.Getter;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class LoanResponse {

    private Long id;
    private Long userId;
    private BigDecimal amount;
    private Integer tenureMonths;
    private BigDecimal interestRate;
    private LoanStatus status;
    private LocalDateTime createdAt;
}
