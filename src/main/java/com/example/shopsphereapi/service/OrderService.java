package com.example.shopsphereapi.service;

import com.example.shopsphereapi.dto.request.PaymentRequest;
import com.example.shopsphereapi.model.entity.Order;

public interface OrderService {
    Order checkout(PaymentRequest paymentRequest);

    java.util.List<com.example.shopsphereapi.dto.response.OrderResponse> getMyOrders();
}
