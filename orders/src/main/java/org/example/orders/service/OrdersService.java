package org.example.orders.service;

import org.example.orders.dto.Orders;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersService {
    public Orders getService(String userId) {
        return Orders.builder()
                .orderId("101")
                .clientId(userId)
                .sum("100")
                .currency("RUB")
                .items(List.of("Молоко", "Хлеб"))
                .build();
    }
}
