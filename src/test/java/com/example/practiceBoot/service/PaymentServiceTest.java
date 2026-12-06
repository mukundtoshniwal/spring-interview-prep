package com.example.practiceBoot.service;

import com.example.practiceBoot.enums.CurrencyCode;
import com.example.practiceBoot.model.PaymentRequest;
import com.example.practiceBoot.model.PaymentResponse;
import com.example.practiceBoot.repository.PaymentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository repository;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void shouldCreatePayment() {
        PaymentRequest request = createValidRequest();

        PaymentResponse response =
                paymentService.createPayment(request);
        assertNotNull(response);
    }

    private PaymentRequest createValidRequest() {
        return new PaymentRequest("asd", BigDecimal.valueOf(134), CurrencyCode.GBP);
    }
}