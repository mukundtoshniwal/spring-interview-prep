package com.example.practiceBoot.controller;

import com.example.practiceBoot.model.PaymentRequest;
import com.example.practiceBoot.model.PaymentResponse;
import com.example.practiceBoot.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/payment-requests")
    public PaymentResponse processPayment(@Valid @RequestBody PaymentRequest paymentRequest){
        return paymentService.processPayment(paymentRequest);
    }

    @GetMapping("/payment-requests/{id}")
    public PaymentResponse getPaymentById(@PathVariable String id){
        return paymentService.getPayment(id);
    }
}
