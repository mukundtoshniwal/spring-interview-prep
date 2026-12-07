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
        throw new IllegalStateException("Retailer B unavailable");
    }

    public PriceQuote callC(String productId) {
        delay(700);
        return new PriceQuote("C", new BigDecimal("115.75"));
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