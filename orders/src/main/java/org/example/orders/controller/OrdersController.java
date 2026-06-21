package org.example.orders.controller;

import lombok.RequiredArgsConstructor;
import org.example.orders.dto.Orders;
import org.example.orders.service.OrdersService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders/by-user")
@RequiredArgsConstructor
public class OrdersController {
    private final OrdersService ordersService;

    @GetMapping("/{clientId}")
    public ResponseEntity<Orders> getOrders(@PathVariable String clientId) {
        Orders response = ordersService.getService(clientId);
        return ResponseEntity.ok(response);
    }
}
