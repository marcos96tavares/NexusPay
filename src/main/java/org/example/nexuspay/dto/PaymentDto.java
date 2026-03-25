package org.example.nexuspay.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.nexuspay.entity.PaymentStatus;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Currency;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentDto {


    private Long id;
    private Long merchant_id;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;
    private String provider;
    private String provider_reference;
    private LocalDateTime created_at;
    private LocalDateTime update_at;
}
