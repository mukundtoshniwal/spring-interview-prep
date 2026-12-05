package com.example.practiceBoot.model;

import com.example.practiceBoot.enums.CurrencyCode;
import com.example.practiceBoot.enums.Status;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public class Payment {
        private final String id;
        private final String externalReference;
        private final BigDecimal amount;
        private final CurrencyCode currency;
        private Status status;
        private final LocalDateTime createdTime;

    public Payment(String externalReference, BigDecimal amount, CurrencyCode currency) {
        this.id = UUID.randomUUID().toString();
        this.externalReference = externalReference;
        this.amount = amount;
        this.currency = currency;
        this.status=Status.CREATED;
        createdTime = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getExternalReference() {
        return externalReference;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public CurrencyCode getCurrency() {
        return currency;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getCreatedTime() {
        return createdTime;
    }
}
