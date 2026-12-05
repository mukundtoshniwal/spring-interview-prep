package com.example.practiceBoot.repository.impl;

import com.example.practiceBoot.model.Payment;
import com.example.practiceBoot.repository.PaymentRepository;
import org.springframework.stereotype.Repository;

import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PaymentRepositoryInMemoryImpl implements PaymentRepository {
    private final ConcurrentHashMap<String, Payment> paymentMap = new ConcurrentHashMap<>();

    @Override
    public void savePayment(Payment payment) {
        paymentMap.putIfAbsent(payment.getId().toString(), payment);
    }

    @Override
    public Payment getPaymentById(String id){
        return paymentMap.get(id);
    }

}
