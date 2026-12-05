package com.example.practiceBoot.model;

import com.example.practiceBoot.enums.CurrencyCode;
import com.example.practiceBoot.enums.Status;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentResponse(
        UUID id,
        String externalReference,
        BigDecimal amount,
        CurrencyCode currency,
        Status status
) {
    public static PaymentResponse from (Payment payment) {
        return new PaymentResponse(payment.getId(), payment.getExternalReference(),
                payment.getAmount(), payment.getCurrency(), payment.getStatus());
    }

}
