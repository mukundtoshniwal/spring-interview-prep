package com.example.practiceBoot.repository;

import com.example.practiceBoot.model.Payment;

import java.util.Optional;


public interface PaymentRepository {
    void savePayment(Payment payment);

    Optional<Payment> getPaymentById(String id);
}
