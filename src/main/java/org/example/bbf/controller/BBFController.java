package org.example.bbf.controller;

import lombok.RequiredArgsConstructor;
import org.example.bbf.dto.BBF;
import org.example.bbf.service.BBFService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/site-bff/client")
public class BBFController {
    private final BBFService bff;

    @GetMapping("/{clientId}")
    public ResponseEntity<BBF> getBFF(@PathVariable String clientId) {
        BBF bbf = bff.getBBF(clientId);
        return ResponseEntity.ok(bbf);
    }
}
