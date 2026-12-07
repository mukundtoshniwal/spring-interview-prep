package com.example.practiceBoot.controller;

import com.example.practiceBoot.model.PriceQuote;
import com.example.practiceBoot.service.PriceComparisonService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prices")
public class PriceController {

    private final PriceComparisonService service;

    public PriceController(PriceComparisonService service) {
        this.service = service;
    }

    @GetMapping("/{productId}")
    public PriceQuote getBestPrice(
            @PathVariable String productId) {

        return service.findBestPrice(productId);
    }
}
