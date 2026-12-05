package com.example.practiceBoot.model;

import com.example.practiceBoot.enums.CurrencyCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PaymentRequest(
        @NotBlank
        @NotNull
        @NotEmpty
        String externalReference,
        @Positive
        @Digits(integer = 10, fraction = 2)
        @Positive
        @NotNull
        BigDecimal amount,
        CurrencyCode currency) {
}
