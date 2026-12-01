package com.example.loan_application.user.dto;

import lombok.Getter;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private BigDecimal monthlyIncome;
    private Integer creditScore;
}