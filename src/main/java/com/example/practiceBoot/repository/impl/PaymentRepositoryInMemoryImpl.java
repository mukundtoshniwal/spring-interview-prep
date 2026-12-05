package com.example.practiceBoot.repository.impl;

import com.example.practiceBoot.model.Payment;
import com.example.practiceBoot.repository.PaymentRepository;
import org.springframework.stereotype.Repository;

@Repository
public class PaymentRepositoryInMemoryImpl implements PaymentRepository {

    @Override
    public void savePayment(Payment payment) {

    }
}
