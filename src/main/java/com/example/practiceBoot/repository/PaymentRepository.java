package com.example.practiceBoot.repository;

import com.example.practiceBoot.model.Payment;


public interface PaymentRepository {
    void savePayment(Payment payment);

    Payment getPaymentById(String id);
}
