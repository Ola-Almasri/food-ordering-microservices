package com.example.orderservice.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping
    public Map<String, Object> createOrder(@RequestBody Map<String, Object> request) {

        Map<String, Object> paymentRequest = Map.of(
                "orderId", "O-9001",
                "amount", request.get("amount"),
                "paymentMethod", request.get("paymentMethod")
        );

        Map paymentResponse = restTemplate.postForObject(
                "http://localhost:8082/api/payments",
                paymentRequest,
                Map.class
        );

        return Map.of(
                "orderId", "O-9001",
                "status", paymentResponse.get("status"),
                "paymentId", paymentResponse.get("paymentId"),
                "message", "Order created and payment completed successfully."
        );
    }
}