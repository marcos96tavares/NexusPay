package org.example.nexuspay.serviceTest;

import org.example.nexuspay.dto.PaymentDto;
import org.example.nexuspay.repository.PaymentRepository;
import org.example.nexuspay.service.Impl.PaymentImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentImpl paymentService;

    private PaymentDto paymentDto;

    @BeforeEach
    public void createPayment(){

        paymentDto = PaymentDto.builder()
                .id(1L)
                .
                .build()
    }



    @Test
    public  void CreateaPayment_ReturnPaymnetDto(){

    }
}
