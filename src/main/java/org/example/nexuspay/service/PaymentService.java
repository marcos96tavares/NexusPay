package org.example.nexuspay.service;

import org.example.nexuspay.dto.PaymentDto;

public interface PaymentService {

    PaymentDto getPaymentById(Long id);
    PaymentDto createPayment(PaymentDto paymentDto);
}
