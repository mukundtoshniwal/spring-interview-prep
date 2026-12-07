package com.example.practiceBoot.service;

import com.example.practiceBoot.client.RetailerClient;
import com.example.practiceBoot.model.PriceQuote;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.stream.Stream;

@Service
public class PriceComparisonService {

    private Logger logger = Logger.getLogger(PriceComparisonService.class.getName());

    private final ExecutorService fxClientExecutor;
    private final RetailerClient client;

    public PriceComparisonService(RetailerClient client, ExecutorService fxClientExecutor) {
        this.client = client;
        this.fxClientExecutor = fxClientExecutor;
    }

    private static PriceQuote handleException(Throwable ex) {
        System.out.println("Error calling Retailer : " + ex.getMessage());
        return null; // Return null or a default PriceQuote in case of an error

    }

    public PriceQuote findBestPrice(String productId) {
        CompletableFuture<PriceQuote> futureA = CompletableFuture.supplyAsync(() -> client.callA(productId), fxClientExecutor).orTimeout(1, TimeUnit.SECONDS).exceptionally(PriceComparisonService::handleException);
        CompletableFuture<PriceQuote> futureB = CompletableFuture.supplyAsync(() -> client.callB(productId), fxClientExecutor).orTimeout(1, TimeUnit.SECONDS).exceptionally(PriceComparisonService::handleException);
        CompletableFuture<PriceQuote> futureC = CompletableFuture.supplyAsync(() -> client.callC(productId), fxClientExecutor).orTimeout(1, TimeUnit.SECONDS).exceptionally(PriceComparisonService::handleException);
        CompletableFuture.allOf(futureA, futureB, futureC).join();

        return Stream.of(futureA, futureB, futureC)

                .map(CompletableFuture::join)
                .filter(Objects::nonNull) // Filter out null values
                .min(Comparator.comparing(PriceQuote::price))
                .orElseThrow(() -> new RuntimeException("No price found for product: " + productId));
    }
}
