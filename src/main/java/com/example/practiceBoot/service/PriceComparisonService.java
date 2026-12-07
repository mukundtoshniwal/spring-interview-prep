package com.example.practiceBoot.service;

import com.example.practiceBoot.client.RetailerClient;
import com.example.practiceBoot.model.PriceQuote;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.stream.Stream;

@Service
public class PriceComparisonService {

    private final ExecutorService fxClientExecutor;
    private final RetailerClient client;

    public PriceComparisonService(RetailerClient client, ExecutorService fxClientExecutor) {
        this.client = client;
        this.fxClientExecutor = fxClientExecutor;
    }

    public PriceQuote findBestPrice(String productId) {
        CompletableFuture<PriceQuote> futureA = CompletableFuture.supplyAsync(() -> client.callA(productId), fxClientExecutor);
        CompletableFuture<PriceQuote> futureB = CompletableFuture.supplyAsync(() -> client.callB(productId), fxClientExecutor);
        CompletableFuture<PriceQuote> futureC = CompletableFuture.supplyAsync(() -> client.callC(productId), fxClientExecutor);
        CompletableFuture.allOf(futureA, futureB, futureC).join();

        return Stream.of(futureA, futureB, futureC)
                .map(CompletableFuture::join)
                .min(Comparator.comparing(PriceQuote::price))
                .orElseThrow(() -> new RuntimeException("No price found for product: " + productId));
    }
}
