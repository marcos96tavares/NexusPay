package org.example.nexuspay.mapper;

import org.example.nexuspay.dto.PaymentDto;
import org.example.nexuspay.entity.Payments;

public class EntityMapper {



    public static Payments dtoToPayments(PaymentDto paymentDto){

        return Payments.builder()
                .merchant_id(paymentDto.getMerchant_id())
                .amount(paymentDto.getAmount())
                .currency(paymentDto.getCurrency())
                .status(paymentDto.getStatus())
                .provider(paymentDto.getProvider())
                .provider_reference(paymentDto.getProvider_reference())
                .created_at(paymentDto.getCreated_at())
                .update_at(paymentDto.getUpdate_at())
                .build();

    }


    public static PaymentDto paymentsToDto (Payments payments){

        return PaymentDto.builder()
                .id(payments.getId())
                .amount(payments.getAmount())
                .currency(payments.getCurrency())
                .status(payments.getStatus())
                .provider(payments.getProvider())
                .provider_reference(payments.getProvider_reference())
                .created_at(payments.getCreated_at())
                .update_at(payments.getUpdate_at())
                .build();
    }
}
