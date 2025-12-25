package com.example.shopsphereapi.dto.request;

import com.example.shopsphereapi.model.enums.PaymentType;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class PaymentRequest {
    @NotNull
    private PaymentType paymentType;

    @NotNull
    private BigDecimal amount;

    private String cardNumber;
    private String expiryDate;
    private String cvv;
    private String paypalEmail;
}