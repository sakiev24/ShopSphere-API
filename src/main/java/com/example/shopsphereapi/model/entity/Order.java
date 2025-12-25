package com.example.shopsphereapi.model.entity;

import com.example.shopsphereapi.model.enums.OrderStatus;
import com.example.shopsphereapi.model.enums.PaymentType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime; // Add this import
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class Order extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    private String shippingAddress;
    private String billingAddress;

    @Embedded
    private PaymentDetails paymentDetails;

    @Embeddable
    @Getter
    @Setter
    public static class PaymentDetails {
        @Enumerated(EnumType.STRING)
        private PaymentType paymentType;
        private String transactionId;
        private BigDecimal amountPaid;
        private LocalDateTime paymentDate;
    }
}