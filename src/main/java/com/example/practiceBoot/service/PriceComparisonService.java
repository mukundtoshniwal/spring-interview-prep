package com.example.practiceBoot.service;

import com.example.practiceBoot.client.RetailerClient;
import com.example.practiceBoot.model.PriceQuote;
import org.springframework.stereotype.Service;

@Service
public class PriceComparisonService {

    private final RetailerClient client;

    public PriceComparisonService(RetailerClient client) {
        this.client = client;
    }

    public PriceQuote findBestPrice(String productId) {
        // TODO: Your implementation
        return null;
    }
}
