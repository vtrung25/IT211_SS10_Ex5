package com.rikkeistore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class RikkeiStoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(RikkeiStoreApplication.class, args);
    }
}
