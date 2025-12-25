package com.example.shopsphereapi.service.impl;

import com.example.shopsphereapi.dto.request.PaymentRequest;
import com.example.shopsphereapi.model.entity.*;
import com.example.shopsphereapi.model.enums.OrderStatus;
import com.example.shopsphereapi.observer.OrderPlacedEvent;
import com.example.shopsphereapi.repository.OrderRepository;
import com.example.shopsphereapi.service.CartService;
import com.example.shopsphereapi.service.OrderService;
import com.example.shopsphereapi.service.UserService;
import com.example.shopsphereapi.strategy.PaymentResult;
import com.example.shopsphereapi.strategy.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final UserService userService;
    private final PaymentService paymentService; // Strategy Pattern
    private final ApplicationEventPublisher eventPublisher; // Observer Pattern

    @Override
    @Transactional
    public Order checkout(PaymentRequest paymentRequest) {
        Customer customer = (Customer) userService.getAuthenticatedUser();
        ShoppingCart cart = cartService.getCart();

        if (cart.getCartItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // Calculate total amount
        java.math.BigDecimal totalAmount = cart.getCartItems().stream()
                .map(item -> item.getUnitPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity())))
                .reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add);

        paymentRequest.setAmount(totalAmount);

        // Process Payment (Strategy Pattern)
        PaymentResult paymentResult = paymentService.processPayment(paymentRequest);
        if (!paymentResult.isSuccess()) {
            throw new RuntimeException("Payment failed: " + paymentResult.getMessage());
        }

        // Create Order
        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus(OrderStatus.PROCESSING);
        order.setTotalAmount(totalAmount);
        order.setShippingAddress(customer.getShippingAddress());

        Order.PaymentDetails paymentDetails = new Order.PaymentDetails();
        paymentDetails.setPaymentType(paymentRequest.getPaymentType());
        paymentDetails.setTransactionId(paymentResult.getTransactionId());
        paymentDetails.setAmountPaid(totalAmount);
        paymentDetails.setPaymentDate(LocalDateTime.now());
        order.setPaymentDetails(paymentDetails);

        // Create OrderItems from CartItems
        List<OrderItem> orderItems = cart.getCartItems().stream().map(cartItem -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(cartItem.getUnitPrice());
            orderItem.setTotalPrice(
                    cartItem.getUnitPrice().multiply(java.math.BigDecimal.valueOf(cartItem.getQuantity())));

            // Reduce stock
            int newStock = cartItem.getProduct().getStockQuantity() - cartItem.getQuantity();
            if (newStock < 0) {
                throw new RuntimeException("Insufficient stock for product: " + cartItem.getProduct().getName());
            }
            cartItem.getProduct().setStockQuantity(newStock);

            return orderItem;
        }).collect(Collectors.toList());

        order.setOrderItems(orderItems);

        Order savedOrder = orderRepository.save(order);

        // Clear cart
        cartService.clearCart();

        // Publish Event (Observer Pattern)
        eventPublisher.publishEvent(new OrderPlacedEvent(this, savedOrder));

        return savedOrder;
    }

    @Override
    public List<com.example.shopsphereapi.dto.response.OrderResponse> getMyOrders() {
        Customer customer = (Customer) userService.getAuthenticatedUser();
        List<Order> orders = orderRepository.findByCustomerId(customer.getId());
        return orders.stream()
                .map(order -> com.example.shopsphereapi.dto.response.OrderResponse.builder()
                        .id(order.getId())
                        .status(order.getStatus().name())
                        .totalAmount(order.getTotalAmount())
                        .createdAt(order.getCreatedAt())
                        .transactionId(
                                order.getPaymentDetails() != null ? order.getPaymentDetails().getTransactionId() : null)
                        .build())
                .collect(Collectors.toList());
    }
}
