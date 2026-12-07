package com.example.practiceBoot.model;

import java.math.BigDecimal;

public record PriceQuote(
        String retailer,
        BigDecimal price
) {}
