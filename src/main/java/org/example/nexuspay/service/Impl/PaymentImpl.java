package org.example.nexuspay.service.Impl;

import lombok.RequiredArgsConstructor;
import org.example.nexuspay.dto.PaymentDto;
import org.example.nexuspay.entity.Payments;
import org.example.nexuspay.exception.PaymentNotFoundException;
import org.example.nexuspay.mapper.EntityMapper;
import org.example.nexuspay.repository.PaymentRepository;
import org.example.nexuspay.service.PaymentService;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PaymentImpl implements PaymentService {


   private final PaymentRepository paymentRepository;

    @Override
    public PaymentDto getPaymentById(Long id) {

        Payments payments = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException(String.format("The payment %d does exist", id)));
        return EntityMapper.paymentsToDto(payments);
    }

    @Override
    public PaymentDto createPayment(PaymentDto paymentDto) {

        Payments payments = EntityMapper.dtoToPayments(paymentDto);
        Payments payments1 = paymentRepository.save(payments);
        return EntityMapper.paymentsToDto(payments1);
    }
}
