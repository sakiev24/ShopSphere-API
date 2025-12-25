package com.example.shopsphereapi.strategy;

import com.example.shopsphereapi.dto.request.PaymentRequest;
import com.example.shopsphereapi.model.enums.PaymentType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final Map<PaymentType, PaymentStrategy> stategiesMap = new java.util.EnumMap<>(PaymentType.class);
    private final List<PaymentStrategy> strategies;

    @jakarta.annotation.PostConstruct
    public void init() {
        strategies.forEach(strategy -> stategiesMap.put(strategy.getType(), strategy));
    }

    public PaymentResult processPayment(PaymentRequest request) {
        PaymentStrategy strategy = stategiesMap.get(request.getPaymentType());
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment type: " + request.getPaymentType());
        }
        return strategy.process(request);
    }
}