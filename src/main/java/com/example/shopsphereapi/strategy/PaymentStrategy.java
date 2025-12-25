package com.example.shopsphereapi.strategy;

import com.example.shopsphereapi.dto.request.PaymentRequest;
import com.example.shopsphereapi.model.enums.PaymentType;

public interface PaymentStrategy {
    PaymentResult process(PaymentRequest request);
    PaymentType getType();
}