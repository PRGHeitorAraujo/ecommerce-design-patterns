package com.portfolio.ecommerce.controller;

import com.portfolio.ecommerce.dto.OrderRequest;
import com.portfolio.ecommerce.dto.OrderResponse;
import com.portfolio.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@Valid @RequestBody OrderRequest request) {
        return ResponseEntity.status(201)
                .body(OrderResponse.from(orderService.placeOrder(request)));
    }

    @GetMapping
    public List<OrderResponse> findAll() {
        return orderService.findAll().stream().map(OrderResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(OrderResponse.from(orderService.findById(id)));
    }

    @GetMapping("/customer/{customerId}")
    public List<OrderResponse> findByCustomer(@PathVariable Long customerId) {
        return orderService.findByCustomer(customerId).stream().map(OrderResponse::from).toList();
    }
}
