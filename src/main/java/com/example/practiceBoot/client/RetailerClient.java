package com.example.practiceBoot.client;

import com.example.practiceBoot.model.PriceQuote;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class RetailerClient {

    public PriceQuote callA(String productId) {
        delay(300);
        return new PriceQuote("A", new BigDecimal("120.50"));
    }

    public PriceQuote callB(String productId) {
        delay(500);
        return new PriceQuote("B", new BigDecimal("110.00"));
    }

    public PriceQuote callC(String productId) {
        delay(5000);
        return new PriceQuote("C", new BigDecimal("95.00"));
    }

    private void delay(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Call interrupted", e);
        }
    }
}