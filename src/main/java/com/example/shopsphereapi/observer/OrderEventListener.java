package com.example.shopsphereapi.observer;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    @EventListener
    public void handleOrderPlacedEvent(OrderPlacedEvent event) {
        System.out.println("OBSERVER PATTERN: Order placed with ID: " + event.getOrder().getId());
        System.out.println("Simulating sending email confirmation to user...");
    }
}
