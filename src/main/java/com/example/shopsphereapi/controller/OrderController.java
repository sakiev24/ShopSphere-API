package com.example.shopsphereapi.controller;

import com.example.shopsphereapi.dto.request.PaymentRequest;
import com.example.shopsphereapi.dto.response.ApiResponse;
import com.example.shopsphereapi.model.entity.Order;
import com.example.shopsphereapi.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/checkout")
    public ResponseEntity<ApiResponse<Long>> checkout(@Valid @RequestBody PaymentRequest request) {
        Order order = orderService.checkout(request);
        return ResponseEntity.ok(ApiResponse.success("Order placed successfully", order.getId()));
    }

    @org.springframework.web.bind.annotation.GetMapping("/my-orders")
    public ResponseEntity<ApiResponse<java.util.List<com.example.shopsphereapi.dto.response.OrderResponse>>> getMyOrders() {
        return ResponseEntity.ok(ApiResponse.success("Orders retrieved", orderService.getMyOrders()));
    }
}
