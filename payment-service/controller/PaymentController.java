package com.example.paymentservice.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @PostMapping
    public Map<String, Object> pay(@RequestBody Map<String, Object> request) {

        return Map.of(
                "paymentId", "P-7001",
                "orderId", request.get("orderId"),
                "status", "PAID"
        );
    }
}