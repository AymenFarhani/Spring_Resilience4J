package com.payment.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @GetMapping
    public ResponseEntity<String>  getPaymentDetails() {
        return ResponseEntity.status(HttpStatus.OK).body("Payment Service is called from Order Service");
    }
}
