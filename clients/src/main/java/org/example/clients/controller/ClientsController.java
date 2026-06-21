package org.example.clients.controller;

import lombok.RequiredArgsConstructor;
import org.example.clients.dto.Clients;
import org.example.clients.service.ClientsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class ClientsController {
    private final ClientsService clientsService;
    @GetMapping("/{clientId}")
    public ResponseEntity<Clients> getClients(@PathVariable String clientId) {
        Clients response = clientsService.getClient(clientId);
        return ResponseEntity.ok(response);
    }
}
