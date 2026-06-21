package org.example.clients.service;

import org.example.clients.dto.Clients;
import org.springframework.stereotype.Service;

@Service
public class ClientsService {
    public Clients getClient(String clientId) {
        return Clients.builder()
                .clientId(clientId)
                .name("Павел")
                .surname("Соколов")
                .patronymic("Леонидович")
                .address("Таганрок")
                .number("+79998885566")
                .email("sokolovpavel31@gmail.com")
                .build();
    }
}
