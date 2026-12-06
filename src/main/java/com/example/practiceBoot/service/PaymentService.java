package com.example.practiceBoot.service;

import com.example.practiceBoot.exceptions.PaymentNotFoundException;
import com.example.practiceBoot.model.Payment;
import com.example.practiceBoot.model.PaymentRequest;
import com.example.practiceBoot.model.PaymentResponse;
import com.example.practiceBoot.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public PaymentResponse createPayment(PaymentRequest paymentRequest) {
        Payment payment = new Payment(paymentRequest.externalReference(), paymentRequest.amount(), paymentRequest.currency());
        paymentRepository.savePayment(payment);
        return PaymentResponse.from(payment);
    }

    public PaymentResponse getPayment(UUID id) {
        Optional<Payment> paymentOptional = paymentRepository.getPaymentById(id.toString());
        if(paymentOptional.isEmpty()){
            throw new PaymentNotFoundException();
        }
        Payment payment = paymentOptional.get();
        return PaymentResponse.from(payment);
    }
}
