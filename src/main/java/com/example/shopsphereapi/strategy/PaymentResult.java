package com.example.shopsphereapi.strategy;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PaymentResult {
    private boolean success;
    private String message;
    private String transactionId;
}