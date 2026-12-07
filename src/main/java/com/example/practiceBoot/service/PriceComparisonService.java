package com.example.practiceBoot.service;

import com.example.practiceBoot.client.RetailerClient;
import com.example.practiceBoot.model.PriceQuote;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

@Service
public class PriceComparisonService {

    private final Executor fxClientExecutor;
    private final RetailerClient client;

    public PriceComparisonService(RetailerClient client, Executor fxClientExecutor) {
        this.client = client;
        this.fxClientExecutor = fxClientExecutor;
    }

    public PriceQuote findBestPrice(String productId) {
        Future<PriceQuote> submitA = fxClientExecutor.execute(() -> client.callA(productId));
        Future<PriceQuote> submitB = fxClientExecutor.submit(() -> client.callB(productId));
        Future<PriceQuote> submitC = fxClientExecutor.submit(() -> client.callC(productId));

        return null;
    }
}
