package com.example.practiceBoot.model;

import com.example.practiceBoot.enums.CurrencyCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PaymentRequest(
        @NotBlank
        @NotNull
        String externalReference,
        @Positive
        @Digits(integer = 6, fraction = 2)
        @Positive
        BigDecimal amount,
        CurrencyCode currency) {
}
