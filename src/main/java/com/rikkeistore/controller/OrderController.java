package com.rikkeistore.controller;

import com.rikkeistore.dto.CheckoutRequest;
import com.rikkeistore.model.Order;
import com.rikkeistore.service.CheckoutService;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final CheckoutService checkoutService;

    public OrderController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(@RequestBody CheckoutRequest request) {
        Order order = checkoutService.checkout(request.getOrderCode(), request.getAmount());
        return ResponseEntity.ok(order);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(Exception ex) {
        String requestId = MDC.get("requestId");
        Map<String, Object> errorDetails = new HashMap<>();
        errorDetails.put("status", "FAILED");
        errorDetails.put("requestId", requestId != null ? requestId : "N/A");
        errorDetails.put("error", ex.getMessage());
        errorDetails.put("message", "An error occurred during the checkout process.");
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorDetails);
    }
}
