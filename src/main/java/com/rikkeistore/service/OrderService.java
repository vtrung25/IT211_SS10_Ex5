package com.rikkeistore.service;

import com.rikkeistore.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private final Map<String, Order> orderRepository = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Order createOrder(String orderCode, Double amount) {
        log.info("OrderService: Initiating order creation for code: {}, amount: {}", orderCode, amount);
        Order order = Order.builder()
                .id(idGenerator.getAndIncrement())
                .orderCode(orderCode)
                .totalAmount(amount)
                .status("PENDING")
                .build();
        orderRepository.put(orderCode, order);
        log.info("OrderService: Order created successfully with code: {} and status: PENDING", orderCode);
        return order;
    }

    public void updateOrderStatus(String orderCode, String status) {
        log.info("OrderService: Updating status for order: {} to {}", orderCode, status);
        Order order = orderRepository.get(orderCode);
        if (order != null) {
            order.setStatus(status);
            log.info("OrderService: Successfully updated status for order: {} to {}", orderCode, status);
        } else {
            log.warn("OrderService: Order with code {} not found to update status to {}", orderCode, status);
        }
    }

    public Order getOrder(String orderCode) {
        return orderRepository.get(orderCode);
    }
}
