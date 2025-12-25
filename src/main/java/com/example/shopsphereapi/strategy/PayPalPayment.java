package com.example.shopsphereapi.strategy;

import com.example.shopsphereapi.dto.request.PaymentRequest;
import com.example.shopsphereapi.model.enums.PaymentType;
import org.springframework.stereotype.Component;

@Component
public class PayPalPayment implements PaymentStrategy {
    @Override
    public PaymentResult process(PaymentRequest request) {
        System.out.println("Processing PayPal payment for: " + request.getPaypalEmail());
        // Simulate payment processing
        return new PaymentResult(true, "Payment processed successfully with PayPal", "PP_" + System.currentTimeMillis());
    }

    @Override
    public PaymentType getType() {
        return PaymentType.PAYPAL;
    }
}