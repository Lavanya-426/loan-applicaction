package com.example.loan_application.user.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class UserRequest {

    @NotBlank
    private String name;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 7, max = 15)
    private String phone;

    @NotNull
    @Positive
    private BigDecimal monthlyIncome;

    @NotNull
    @Min(300)
    @Max(900)
    private Integer creditScore;
}