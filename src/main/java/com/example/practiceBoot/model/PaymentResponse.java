package com.example.practiceBoot.model;

import com.example.practiceBoot.enums.CurrencyCode;
import com.example.practiceBoot.enums.Status;

import java.math.BigDecimal;

record PaymentResponse(
        String id,
        String externalReference,
        BigDecimal amount,
        CurrencyCode currency,
        Status status
) {
}
