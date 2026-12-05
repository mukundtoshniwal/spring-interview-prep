package com.example.practiceBoot.model;

import com.example.practiceBoot.enums.CurrencyCode;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Currency;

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
