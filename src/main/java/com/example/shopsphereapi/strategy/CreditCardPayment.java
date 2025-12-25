package com.example.shopsphereapi.strategy;

import com.example.shopsphereapi.dto.request.PaymentRequest;
import com.example.shopsphereapi.model.enums.PaymentType;
import org.springframework.stereotype.Component;

@Component
public class CreditCardPayment implements PaymentStrategy {
    @Override
    public PaymentResult process(PaymentRequest request) {
        System.out.println("Processing credit card payment: " + request.getCardNumber());
        // Simulate payment processing
        return new PaymentResult(true, "Payment processed successfully with Credit Card", "TXN_" + System.currentTimeMillis());
    }

    @Override
    public PaymentType getType() {
        return PaymentType.CREDIT_CARD;
    }
}