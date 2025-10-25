package com.order.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final RestTemplate restTemplate;
    private static final String PAYMENT_URL ="http://localhost:8081/api/v1/payments";
    private static final String ORDER_SERVICE ="OrderService";

    public OrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    int count = 1;
    @GetMapping
    //@CircuitBreaker(name = ORDER_SERVICE, fallbackMethod = "getFallback")
    //@Retry(name = ORDER_SERVICE)
    @RateLimiter(name = ORDER_SERVICE)
    public ResponseEntity<String> getOrderDetails() {
        System.out.println("Retry method called " + count++ + " times at " +  LocalDateTime.now());
        String response = restTemplate.getForObject(PAYMENT_URL, String.class);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    public ResponseEntity<String> getFallback(Exception exception) {
        return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body("This is a fallback method for Order Service");
    }
}
