package org.example.nexuspay.mapper;

import org.example.nexuspay.dto.PaymentDto;
import org.example.nexuspay.entity.Payments;

public class EntityMapper {



    public static Payments dtoToPayments(PaymentDto paymentDto){

        return Payments.builder()
                .merchantId(paymentDto.getMerchant_id())
                .amount(paymentDto.getAmount())
                .currency(paymentDto.getCurrency())
                .status(paymentDto.getStatus())
                .provider(paymentDto.getProvider())
                .providerReference(paymentDto.getProvider_reference())
                .createdAt(paymentDto.getCreated_at())
                .updateAt(paymentDto.getUpdate_at())
                .build();

    }


    public static PaymentDto paymentsToDto (Payments payments){

        return PaymentDto.builder()
                .id(payments.getId())
                .amount(payments.getAmount())
                .currency(payments.getCurrency())
                .status(payments.getStatus())
                .provider(payments.getProvider())
                .provider_reference(payments.getProviderReference())
                .created_at(payments.getCreatedAt())
                .update_at(payments.getUpdateAt())
                .build();
    }
}
