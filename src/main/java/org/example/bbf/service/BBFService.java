package org.example.bbf.service;

import lombok.RequiredArgsConstructor;
import org.example.bbf.dto.BBF;
import org.example.bbf.dto.Clients;
import org.example.bbf.dto.Orders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class BBFService {
    private final RestTemplate restTemplate;

    private final String CLIENTS_SERVICE_URL = "http://localhost:8081/api/users/";
    private final String ORDERS_SERVICE_URL = "http://localhost:8082/api/orders/by-user/";

    public BBF getBBF(String clientId) {
        String clientsUrl = CLIENTS_SERVICE_URL + clientId;
        Clients client = restTemplate.getForObject(clientsUrl, Clients.class);

        String ordersUrl = ORDERS_SERVICE_URL + clientId;
        Orders order = restTemplate.getForObject(ordersUrl, Orders.class);

        return BBF.builder()
                .clientId(client.getClientId())
                .fullName(client.getSurname() + " " + client.getName() + " " + client.getPatronymic())
                .email(client.getEmail())
                .orderId(order.getOrderId())
                .totalSum(order.getSum() + " " + order.getCurrency())
                .items(order.getItems())
                .build();
    }
}
