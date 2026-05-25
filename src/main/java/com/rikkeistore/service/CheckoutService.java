package com.rikkeistore.service;

import com.rikkeistore.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {
    private static final Logger log = LoggerFactory.getLogger(CheckoutService.class);

    private final OrderService orderService;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    public CheckoutService(OrderService orderService, PaymentService paymentService, InventoryService inventoryService) {
        this.orderService = orderService;
        this.paymentService = paymentService;
        this.inventoryService = inventoryService;
    }

    public Order checkout(String orderCode, Double amount) {
        log.info("CheckoutService: Starting checkout pipeline for order code: {}", orderCode);

        Order order = orderService.createOrder(orderCode, amount);
        
        try {
            paymentService.processPayment(orderCode, amount);

            inventoryService.decreaseStock(orderCode);

            orderService.updateOrderStatus(orderCode, "SUCCESS");
            return orderService.getOrder(orderCode);
        } catch (Exception ex) {
            orderService.updateOrderStatus(orderCode, "FAILED");
            throw ex;
        }
    }
}
