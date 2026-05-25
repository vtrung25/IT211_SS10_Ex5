package com.rikkeistore.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

    public void decreaseStock(String orderCode) {
        log.info("InventoryService: Starting stock reduction process for order: {}", orderCode);
        log.warn("InventoryService: Simulating sudden stock allocation failure for order: {}", orderCode);
        throw new RuntimeException("Inventory Update Failed");
    }
}
