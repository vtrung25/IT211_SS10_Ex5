package com.rikkeistore.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public void processPayment(String orderCode, Double amount) {
        log.info("PaymentService: Processing payment transaction for order: {} with amount: {}", orderCode, amount);
        log.info("PaymentService: Account successfully charged for order: {}. Payment status: SUCCESS", orderCode);
    }
}
