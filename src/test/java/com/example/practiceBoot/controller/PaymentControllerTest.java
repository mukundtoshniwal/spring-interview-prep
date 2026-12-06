package com.example.practiceBoot.controller;

import com.example.practiceBoot.controller.PaymentController;
import com.example.practiceBoot.enums.CurrencyCode;
import com.example.practiceBoot.enums.Status;
import com.example.practiceBoot.exceptions.PaymentNotFoundException;
import com.example.practiceBoot.model.PaymentRequest;
import com.example.practiceBoot.model.PaymentResponse;
import com.example.practiceBoot.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.UUID;

import static org.hamcrest.Matchers.endsWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PaymentController.class)
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PaymentService paymentService;

    @Test
    void shouldCreatePaymentSuccessfully() throws Exception {

        // Arrange
        UUID paymentId = UUID.randomUUID();

        PaymentResponse response = new PaymentResponse(
                paymentId,
                "asdsad",
                new BigDecimal("100.00"),
                CurrencyCode.GBP,
                Status.CREATED
        );

        when(paymentService.createPayment(any(PaymentRequest.class)))
                .thenReturn(response);

        // Act & Assert
        mockMvc.perform(post("/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "amount": 100.00,
                                    "currency": "GBP"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location",
                        endsWith("/payments/" + paymentId)))
                .andExpect(jsonPath("$.id").value(paymentId.toString()))
                .andExpect(jsonPath("$.amount").value(100.00))
                .andExpect(jsonPath("$.currency").value("GBP"))
                .andExpect(jsonPath("$.status").value("PENDING"));

        verify(paymentService).createPayment(any(PaymentRequest.class));
    }

    @Test
    void shouldRejectNegativeAmount() throws Exception {

        mockMvc.perform(post("/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "amount": -100.00,
                                    "currency": "GBP"
                                }
                                """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(paymentService);
    }

    @Test
    void shouldReturnNotFoundForUnknownPayment() throws Exception {

        UUID paymentId = UUID.randomUUID();

        when(paymentService.getPayment(paymentId))
                .thenThrow(new PaymentNotFoundException(paymentId));

        mockMvc.perform(get("/payments/{id}", paymentId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));

        verify(paymentService).getPayment(paymentId);
    }

    @Test
    void shouldReturnInternalServerError() throws Exception {

        UUID paymentId = UUID.randomUUID();

        when(paymentService.getPayment(paymentId))
                .thenThrow(new RuntimeException("Unexpected failure"));

        mockMvc.perform(get("/payments/{id}", paymentId))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500));
    }
}
