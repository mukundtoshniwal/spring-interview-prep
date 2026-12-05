package com.example.practiceBoot.service;

import com.example.practiceBoot.model.Payment;
import com.example.practiceBoot.model.PaymentRequest;
import com.example.practiceBoot.model.PaymentResponse;
import com.example.practiceBoot.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public PaymentResponse processPayment(PaymentRequest paymentRequest) {
        Payment payment = new Payment(paymentRequest.externalReference(), paymentRequest.amount(), paymentRequest.currency());
        paymentRepository.savePayment(payment);
        PaymentResponse paymentResponse = new PaymentResponse(payment);
        return paymentResponse;
    }

    public PaymentResponse getPayment(String id) {
        return null;
    }
}
